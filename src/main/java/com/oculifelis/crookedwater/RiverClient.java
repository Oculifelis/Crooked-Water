package com.oculifelis.crookedwater;

import com.mojang.blaze3d.vertex.PoseStack;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.animation.KeyframeAnimations;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.*;
import net.minecraft.client.renderer.entity.*;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemDisplayContext;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.*;
import org.joml.Vector3f;

@EventBusSubscriber(modid = CrookedWater.ID, value = Dist.CLIENT)
final class RiverClient {
    private enum Creature {
        PUNT(PuntRig::create, 1, 1F, new AnimationDefinition[] {PuntRig.IDLE, PuntRig.WALK, PuntRig.BOARD, PuntRig.FERRY, PuntRig.BARE},
            new float[] {6, 6, 4, 6, 6}),
        HEMSTITCH(HemstitchRig::create, 1, 1F, new AnimationDefinition[] {HemstitchRig.IDLE, HemstitchRig.WALK, HemstitchRig.WINDUP,
            HemstitchRig.STRIKE}, new float[] {6, 6, 3, 2}),
        BOBBIN(BobbinRig::create, 1, 1F, new AnimationDefinition[] {BobbinRig.IDLE, BobbinRig.SWIM, BobbinRig.STEAL, BobbinRig.REEL,
            BobbinRig.DIVE}, new float[] {6, 6, 6, 3, 3}),
        KILNMOUTH(KilnmouthRig::create, 2, 1F, new AnimationDefinition[] {KilnmouthRig.IDLE, KilnmouthRig.PAT, KilnmouthRig.WALK,
            KilnmouthRig.FIRE, KilnmouthRig.FIRE_FINAL, KilnmouthRig.TURN}, new float[] {6, 5, 6, 6, 4, 6}),
        LONGWAKE(LongwakeRig::create, 1, 1F, new AnimationDefinition[] {LongwakeRig.IDLE, LongwakeRig.SWIM, LongwakeRig.SNEEZE},
            new float[] {8, 8, 4});

        final String id = name().toLowerCase(java.util.Locale.ROOT);
        final ModelLayerLocation layer = new ModelLayerLocation(CrookedWater.id(id), "main");
        final ResourceLocation texture = CrookedWater.id("textures/entity/" + id + ".png");
        final Supplier<LayerDefinition> rig;
        final int locomotion;
        final float stride;
        final AnimationDefinition[] clips;
        final float[] blend;

        Creature(Supplier<LayerDefinition> rig, int locomotion, float stride, AnimationDefinition[] clips, float[] blend) {
            this.rig = rig;
            this.locomotion = locomotion;
            this.stride = stride;
            this.clips = clips;
            this.blend = blend;
        }

        /** Index into clips for the synced pose stage. */
        int key(RiverMob entity, int stage) {
            return switch (this) {
                case PUNT -> ((Punt) entity).shell() < 0 ? 4 : stage == 1 ? 2 : stage == 2 ? 3 : 0;
                case HEMSTITCH -> stage == 1 ? 2 : stage == 2 ? 3 : 0;
                case BOBBIN -> stage >= 1 && stage <= 3 ? stage + 1 : 0;
                case KILNMOUTH -> stage == 4 ? 3 : stage == 5 ? 4 : stage >= 6 ? 5
                    : stage > 0 && (entity.tickCount + entity.getId() * 37) % 200 < 32 ? 1 : 0;
                case LONGWAKE -> stage >= 2 ? 2 : 0;
            };
        }

        /** Whether the walk or swim clip mixes in with speed on this key. */
        boolean moving(int key) {
            return key == 0 || this == PUNT && key == 4;
        }
    }

    @SubscribeEvent
    static void layers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        for (Creature creature : Creature.values()) event.registerLayerDefinition(creature.layer, creature.rig);
    }

    @SubscribeEvent
    static void renderers(EntityRenderersEvent.RegisterRenderers event) {
        if (CrookedWater.PUNT != null) event.registerEntityRenderer(CrookedWater.PUNT.get(), ctx -> new RiverRenderer(ctx, Creature.PUNT, 0.55F));
        if (CrookedWater.HEMSTITCH != null) event.registerEntityRenderer(CrookedWater.HEMSTITCH.get(), ctx -> new RiverRenderer(ctx, Creature.HEMSTITCH, 0.3F));
        if (CrookedWater.BOBBIN != null) event.registerEntityRenderer(CrookedWater.BOBBIN.get(), ctx -> new RiverRenderer(ctx, Creature.BOBBIN, 0.12F));
        if (CrookedWater.KILNMOUTH != null) event.registerEntityRenderer(CrookedWater.KILNMOUTH.get(), ctx -> new RiverRenderer(ctx, Creature.KILNMOUTH, 0.32F));
        if (CrookedWater.LONGWAKE != null) event.registerEntityRenderer(CrookedWater.LONGWAKE.get(), ctx -> new RiverRenderer(ctx, Creature.LONGWAKE, 0.95F));
        if (CrookedWater.POT != null) event.registerBlockEntityRenderer(CrookedWater.POT.get(), PotDisplay::new);
        if (CrookedWater.POST != null) event.registerBlockEntityRenderer(CrookedWater.POST.get(), DockSilk::new);
    }

    @SubscribeEvent
    static void glazes(RegisterColorHandlersEvent.Block event) {
        if (CrookedWater.GULP_POT == null) return;
        event.register((state, level, pos, index) -> {
            if (level != null && pos != null && level.getBlockEntity(pos) instanceof GulpPotBlock.Pot pot && pot.glaze >= 0) {
                return DyeColor.byId(pot.glaze).getTextureDiffuseColor();
            }
            return 0xffce784d;
        }, CrookedWater.GULP_POT.get());
    }

    @SubscribeEvent
    static void itemGlaze(RegisterColorHandlersEvent.Item event) {
        if (CrookedWater.POT_ITEM == null) return;
        event.register((stack, index) -> 0xffce784d, CrookedWater.POT_ITEM.get());
    }

    private static final class PotDisplay implements BlockEntityRenderer<GulpPotBlock.Pot> {
        private final BlockEntityRendererProvider.Context context;

        private PotDisplay(BlockEntityRendererProvider.Context context) { this.context = context; }

        @Override
        public void render(GulpPotBlock.Pot pot, float partial, PoseStack pose, MultiBufferSource buffers, int light, int overlay) {
            if (pot.contents.isEmpty()) return;
            Direction dir = pot.getBlockState().getValue(GulpPotBlock.FACING);
            pose.pushPose();
            pose.translate(0.5 + dir.getStepX() * 0.32, 0.375, 0.5 + dir.getStepZ() * 0.32);
            pose.mulPose(com.mojang.math.Axis.YP.rotationDegrees(-dir.toYRot() + 180));
            pose.scale(0.36F, 0.36F, 0.36F);
            context.getItemRenderer().renderStatic(pot.contents, ItemDisplayContext.FIXED, light,
                OverlayTexture.NO_OVERLAY, pose, buffers, pot.getLevel(), (int) pot.getBlockPos().asLong());
            pose.popPose();
        }
    }

    /** Silk span between two linked slip posts: the same pale thread as the Hemstitch line, tied off at each cleat. */
    private static final class DockSilk implements BlockEntityRenderer<DockBlock.Post> {
        private DockSilk(BlockEntityRendererProvider.Context context) {}

        @Override
        public void render(DockBlock.Post post, float partial, PoseStack pose, MultiBufferSource buffers, int light, int overlay) {
            if (post.partner == null || post.getLevel() == null) return;
            net.minecraft.core.BlockPos here = post.getBlockPos();
            float dx = post.partner.getX() - here.getX(), dz = post.partner.getZ() - here.getZ();
            float len = Mth.sqrt(dx * dx + dz * dz);
            if (len < 0.5F) return;
            float ux = dx / len, uz = dz / len;
            float ax = 0.5F + ux * 0.19F, az = 0.5F + uz * 0.19F;
            float bx = 0.5F + dx - ux * 0.19F, bz = 0.5F + dz - uz * 0.19F;
            float y = 10.5F / 16F, sag = 0.05F + 0.025F * len, w = 0.03F;
            float bright = Math.max(LightTexture.block(light), LightTexture.sky(light) - post.getLevel().getSkyDarken()) / 15F;
            float shade = 0.3F + 0.7F * Mth.clamp(bright, 0, 1);
            int r = (int) (236 * shade), g = (int) (234 * shade), bl = (int) (222 * shade);
            com.mojang.blaze3d.vertex.VertexConsumer out = buffers.getBuffer(RenderType.debugQuads());
            org.joml.Matrix4f m = pose.last().pose();
            float px = -uz * w, pz = ux * w;
            int steps = 20;
            for (int i = 0; i < steps; i++) {
                float t0 = i / (float) steps, t1 = (i + 1) / (float) steps;
                float x0 = Mth.lerp(t0, ax, bx), z0 = Mth.lerp(t0, az, bz), x1 = Mth.lerp(t1, ax, bx), z1 = Mth.lerp(t1, az, bz);
                float y0 = y - sag * Mth.sin(Mth.PI * t0), y1 = y - sag * Mth.sin(Mth.PI * t1);
                RiverRenderer.quad(out, m, x0, y0 - w, z0, x1, y1 - w, z1, x1, y1 + w, z1, x0, y0 + w, z0, r, g, bl, 255);
                RiverRenderer.quad(out, m, x0 - px, y0, z0 - pz, x1 - px, y1, z1 - pz, x1 + px, y1, z1 + pz, x0 + px, y0, z0 + pz,
                    r, g, bl, 255);
            }
        }

        @Override public boolean shouldRenderOffScreen(DockBlock.Post post) { return post.partner != null; }

        @Override public int getViewDistance() { return 96; }
    }

    private static final class RiverRenderer extends MobRenderer<RiverMob, RiverModel> {
        private static final Map<Boat.Type, ResourceLocation> HULLS = hulls();
        private final Creature creature;

        RiverRenderer(EntityRendererProvider.Context context, Creature creature, float shadow) {
            super(context, new RiverModel(context.bakeLayer(creature.layer), creature), shadow);
            this.creature = creature;
        }

        private static Map<Boat.Type, ResourceLocation> hulls() {
            Map<Boat.Type, ResourceLocation> textures = new EnumMap<>(Boat.Type.class);
            for (Boat.Type wood : Boat.Type.values()) textures.put(wood, CrookedWater.id("textures/entity/punt_" + wood.getName() + ".png"));
            return textures;
        }

        @Override
        public void render(RiverMob entity, float yaw, float partial, PoseStack pose, MultiBufferSource buffers, int light) {
            super.render(entity, yaw, partial, pose, buffers, light);
            if (entity instanceof Hemstitch hunter) {
                net.minecraft.world.phys.Vec3[] line = hunter.silk();
                if (line != null) silk(entity, line, partial, pose, buffers, light);
            }
        }

        /** The tripline: a fine pale thread with a little sag, two crossed ribbons so it reads from any side. */
        private static void silk(RiverMob entity, net.minecraft.world.phys.Vec3[] line, float partial, PoseStack pose,
                                 MultiBufferSource buffers, int light) {
            net.minecraft.world.phys.Vec3 at = entity.getPosition(partial);
            net.minecraft.world.phys.Vec3 a = line[0].subtract(at), b = line[1].subtract(at);
            float bright = Math.max(LightTexture.block(light),
                LightTexture.sky(light) - entity.level().getSkyDarken()) / 15F;
            float shade = 0.3F + 0.7F * Mth.clamp(bright, 0, 1);
            int r = (int) (236 * shade), g = (int) (234 * shade), bl = (int) (222 * shade);
            int alpha = entity.poseStage() == 1 ? 255 : 210;
            com.mojang.blaze3d.vertex.VertexConsumer out = buffers.getBuffer(RenderType.debugQuads());
            org.joml.Matrix4f m = pose.last().pose();
            int steps = 16;
            float w = 0.035F;
            for (int i = 0; i < steps; i++) {
                float t0 = i / (float) steps, t1 = (i + 1) / (float) steps;
                float x0 = (float) Mth.lerp(t0, a.x, b.x), z0 = (float) Mth.lerp(t0, a.z, b.z);
                float x1 = (float) Mth.lerp(t1, a.x, b.x), z1 = (float) Mth.lerp(t1, a.z, b.z);
                float y0 = (float) (a.y - 0.06 * Math.sin(Math.PI * t0)), y1 = (float) (a.y - 0.06 * Math.sin(Math.PI * t1));
                float px = (float) -(b.z - a.z), pz = (float) (b.x - a.x);
                float len = Mth.sqrt(px * px + pz * pz);
                px *= w / len;
                pz *= w / len;
                // vertical ribbon, then flat ribbon, each drawn both ways round
                quad(out, m, x0, y0 - w, z0, x1, y1 - w, z1, x1, y1 + w, z1, x0, y0 + w, z0, r, g, bl, alpha);
                quad(out, m, x0 - px, y0, z0 - pz, x1 - px, y1, z1 - pz, x1 + px, y1, z1 + pz, x0 + px, y0, z0 + pz, r, g, bl, alpha);
            }
        }

        private static void quad(com.mojang.blaze3d.vertex.VertexConsumer out, org.joml.Matrix4f m, float ax, float ay, float az,
                                 float bx, float by, float bz, float cx, float cy, float cz, float dx, float dy, float dz,
                                 int r, int g, int b, int alpha) {
            out.addVertex(m, ax, ay, az).setColor(r, g, b, alpha);
            out.addVertex(m, bx, by, bz).setColor(r, g, b, alpha);
            out.addVertex(m, cx, cy, cz).setColor(r, g, b, alpha);
            out.addVertex(m, dx, dy, dz).setColor(r, g, b, alpha);
            out.addVertex(m, dx, dy, dz).setColor(r, g, b, alpha);
            out.addVertex(m, cx, cy, cz).setColor(r, g, b, alpha);
            out.addVertex(m, bx, by, bz).setColor(r, g, b, alpha);
            out.addVertex(m, ax, ay, az).setColor(r, g, b, alpha);
        }

        @Override public boolean shouldRender(RiverMob entity, net.minecraft.client.renderer.culling.Frustum frustum,
                                              double x, double y, double z) {
            if (super.shouldRender(entity, frustum, x, y, z)) return true;
            if (!(entity instanceof Hemstitch hunter) || hunter.silk() == null) return false;
            net.minecraft.world.phys.Vec3[] line = hunter.silk();
            return frustum.isVisible(new net.minecraft.world.phys.AABB(line[0], line[1]).inflate(0.2));
        }

        @Override public ResourceLocation getTextureLocation(RiverMob entity) {
            return entity instanceof Punt punt && punt.shell() >= 0 ? HULLS.get(Boat.Type.byId(punt.shell())) : creature.texture;
        }
    }

    private static final class RiverModel extends HierarchicalModel<RiverMob> {
        private static final float DEG = Mth.DEG_TO_RAD;
        private final ModelPart root;
        private final Creature creature;
        private final Map<String, ModelPart> parts = new HashMap<>();
        private final Vector3f cache = new Vector3f();

        RiverModel(ModelPart root, Creature creature) {
            this.root = root;
            this.creature = creature;
        }

        @Override public ModelPart root() { return root; }

        private ModelPart part(String name) {
            return parts.computeIfAbsent(name, n -> getAnyDescendantWithName(n).orElseThrow());
        }

        private void play(AnimationDefinition clip, float ticks, float weight) {
            if (weight > 0.001F) KeyframeAnimations.animate(this, clip, (long) (Math.max(ticks, 0) * 50F), weight, cache);
        }

        @Override
        public void setupAnim(RiverMob entity, float swing, float strength, float age, float yaw, float pitch) {
            root.getAllParts().forEach(ModelPart::resetPose);
            int stage = entity.poseStage();
            int key = creature.key(entity, stage);
            if (entity.animKey != key) {
                if (entity.animKey < 0) {
                    entity.animAt = age - 1000;
                } else {
                    if (creature == Creature.KILNMOUTH && entity.animKey == 5) entity.cupTurns = (entity.cupTurns + 1) & 3;
                    entity.animPrev = entity.animKey;
                    entity.animPrevAt = entity.animAt;
                    entity.animAt = age;
                }
                entity.animKey = key;
            }
            AnimationDefinition[] clips = creature.clips;
            float w = Mth.clamp((age - entity.animAt) / creature.blend[key], 0, 1);
            float move = creature.moving(key) ? Mth.clamp(strength * 2.5F, 0, 1) : 0;
            play(clips[key], age - entity.animAt, w * (1 - move));
            if (move > 0) play(clips[creature.locomotion], swing * creature.stride, w * move);
            if (w < 1 && entity.animPrev >= 0) play(clips[entity.animPrev], age - entity.animPrevAt, 1 - w);

            switch (creature) {
                case PUNT -> {
                    boolean hull = ((Punt) entity).shell() >= 0;
                    part("hull").visible = hull;
                    part("lily").visible = !hull;
                }
                case KILNMOUTH -> {
                    part("hot").visible = stage == 5;
                    part("throat").visible = stage != 5;
                    int cups = stage <= 3 ? stage : stage >= 6 ? stage - 5 : 0;
                    // cups keep every quarter turn: the turn clip only adds the turn in progress, so no other clip
                    // (or the blend back out of the turn) can wind them back
                    float base = -90F * entity.cupTurns * DEG;
                    for (int i = 0; i < 3; i++) {
                        ModelPart cup = part("cup" + i);
                        cup.visible = i < cups;
                        cup.yRot = key == 5 ? cup.yRot + base : base;
                    }
                }
                case LONGWAKE -> {
                    part("parcel").visible = ((Longwake) entity).hasParcel();
                    // the blind head swings toward the wake it is following
                    part("head").yRot += Mth.clamp(yaw, -40, 40) * 0.55F * DEG;
                    part("body").yRot += Mth.clamp(yaw, -40, 40) * 0.15F * DEG;
                }
                default -> { }
            }
        }
    }
}

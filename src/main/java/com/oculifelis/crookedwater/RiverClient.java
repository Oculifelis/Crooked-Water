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
import net.minecraft.client.renderer.MultiBufferSource;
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
        event.registerEntityRenderer(CrookedWater.PUNT.get(), ctx -> new RiverRenderer(ctx, Creature.PUNT, 0.55F));
        event.registerEntityRenderer(CrookedWater.HEMSTITCH.get(), ctx -> new RiverRenderer(ctx, Creature.HEMSTITCH, 0.3F));
        event.registerEntityRenderer(CrookedWater.BOBBIN.get(), ctx -> new RiverRenderer(ctx, Creature.BOBBIN, 0.12F));
        event.registerEntityRenderer(CrookedWater.KILNMOUTH.get(), ctx -> new RiverRenderer(ctx, Creature.KILNMOUTH, 0.32F));
        event.registerEntityRenderer(CrookedWater.LONGWAKE.get(), ctx -> new RiverRenderer(ctx, Creature.LONGWAKE, 0.95F));
        event.registerBlockEntityRenderer(CrookedWater.POT.get(), PotDisplay::new);
    }

    @SubscribeEvent
    static void glazes(RegisterColorHandlersEvent.Block event) {
        event.register((state, level, pos, index) -> {
            if (level != null && pos != null && level.getBlockEntity(pos) instanceof GulpPotBlock.Pot pot && pot.glaze >= 0) {
                return DyeColor.byId(pot.glaze).getTextureDiffuseColor();
            }
            return 0xffce784d;
        }, CrookedWater.GULP_POT.get());
    }

    @SubscribeEvent
    static void itemGlaze(RegisterColorHandlersEvent.Item event) {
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
            pose.translate(0.5 + dir.getStepX() * 0.38, 0.38, 0.5 + dir.getStepZ() * 0.38);
            pose.mulPose(com.mojang.math.Axis.YP.rotationDegrees(-dir.toYRot() + 180));
            pose.scale(0.43F, 0.43F, 0.43F);
            context.getItemRenderer().renderStatic(pot.contents, ItemDisplayContext.FIXED, light,
                OverlayTexture.NO_OVERLAY, pose, buffers, pot.getLevel(), (int) pot.getBlockPos().asLong());
            pose.popPose();
        }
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
                    for (int i = 0; i < 3; i++) part("cup" + i).visible = i < cups;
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

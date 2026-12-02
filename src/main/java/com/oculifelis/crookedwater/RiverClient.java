package com.oculifelis.crookedwater;

import com.mojang.blaze3d.vertex.PoseStack;
import java.util.EnumMap;
import java.util.Map;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.*;
import net.minecraft.client.model.geom.builders.*;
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

@EventBusSubscriber(modid = CrookedWater.ID, value = Dist.CLIENT)
final class RiverClient {
    private enum Creature {
        PUNT, HEMSTITCH, BOBBIN, KILNMOUTH, LONGWAKE;

        final String id = name().toLowerCase(java.util.Locale.ROOT);
        final ModelLayerLocation layer = new ModelLayerLocation(CrookedWater.id(id), "main");
        final ResourceLocation texture = CrookedWater.id("textures/entity/" + id + ".png");
    }

    @SubscribeEvent
    static void layers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        for (Creature creature : Creature.values()) event.registerLayerDefinition(creature.layer, () -> geometry(creature));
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

    private static void box(PartDefinition parent, String name, int color, float x, float y, float z,
        float minX, float minY, float minZ, float width, float height, float depth) {
        parent.addOrReplaceChild(name, CubeListBuilder.create().texOffs(0, color * 80)
            .addBox(minX, minY, minZ, width, height, depth), PartPose.offset(x, y, z));
    }

    private static LayerDefinition geometry(Creature type) {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition body = mesh.getRoot().addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0, 24, 0));
        switch (type) {
            case PUNT -> {
                box(body, "back", 0, 0, -6, 0, -7, -4, -8, 14, 7, 16);
                box(body, "face", 1, 0, -5, -8, -5, -3, -3, 10, 5, 5);
                box(body, "eye_left", 2, -3, -8, -10, -1, -2, -1, 2, 3, 2);
                box(body, "eye_right", 2, 3, -8, -10, -1, -2, -1, 2, 3, 2);
                PartDefinition hull = body.addOrReplaceChild("hull", CubeListBuilder.create(), PartPose.offset(0, -10, 1));
                box(hull, "keel", 3, 0, -2, 0, -8, -2, -10, 16, 3, 20);
                box(hull, "port", 4, -9, 1, 0, -1, -2, -10, 2, 5, 20);
                box(hull, "starboard", 4, 9, 1, 0, -1, -2, -10, 2, 5, 20);
                box(hull, "stern", 3, 0, 0, 10, -8, -2, -1, 16, 5, 2);
                box(hull, "bow", 4, 0, 0, -11, -7, -2, -1, 14, 5, 3);
                box(body, "hat", 5, 0, -12, 0, -6, -1, -5, 12, 1, 10);
                for (int i = 0; i < 6; i++) {
                    int side = i < 3 ? -1 : 1;
                    box(body, "leg" + i, 1, side * 6, -4, (i % 3 - 1) * 6, side < 0 ? -6 : 0, -1, -1, 6, 3, 2);
                }
                box(body, "claw_left", 0, -8, -5, -9, -4, -2, -5, 6, 4, 7);
                box(body, "claw_right", 0, 8, -5, -9, -2, -2, -5, 6, 4, 7);
            }
            case HEMSTITCH -> {
                box(body, "carapace", 0, 0, -1, 1, -8, -4, -10, 16, 6, 21);
                box(body, "belly", 1, 0, -3, 1, -7, 3, -8, 14, 2, 17);
                box(body, "head", 2, 0, -3, -9, -6, -2, -3, 12, 4, 4);
                for (int i = 0; i < 2; i++) {
                    int side = i == 0 ? -1 : 1;
                    PartDefinition arm = body.addOrReplaceChild("arm" + i, CubeListBuilder.create(), PartPose.offset(side * 6, -2, -7));
                    box(arm, "needle", 1, side * 2, 0, 0, side < 0 ? -23 : 0, -1, -1, 23, 3, 3);
                    box(arm, "tip", 2, side * 23, 0, 0, -1, -6, -1, 2, 8, 2);
                    for (int j = 0; j < 3; j++) {
                        box(body, "skid" + i + j, 0, side * 7, 0, j * 5, side < 0 ? -5 : 0, -1, -1, 5, 2, 2);
                    }
                }
            }
            case BOBBIN -> {
                box(body, "flesh", 0, 0, -1, 0, -2, -4, -3, 4, 5, 7);
                box(body, "belly", 1, 0, 0, 0, -2, 1, -3, 4, 1, 5);
                box(body, "bladder", 2, 0, -5, 0, -2, -2, -2, 4, 4, 4);
                box(body, "glint", 1, -1.5F, -6.8F, -1, 0, 0, 0, 2, 1, 2);
                box(body, "tail", 3, 0, 0, 4, -1, -3, 0, 2, 5, 3);
                box(body, "eye_a", 3, -2.1F, -2, -2, 0, 0, 0, 1, 1, 1);
                box(body, "eye_b", 3, 1.2F, -2, -2, 0, 0, 0, 1, 1, 1);
            }
            case KILNMOUTH -> {
                box(body, "rump", 0, 0, -4, 2, -5, -4, -6, 10, 8, 11);
                box(body, "head", 1, 0, -7, -4, -5, -3, -4, 10, 6, 7);
                box(body, "throat", 2, 0, -4, -4, -4, -3, -4, 8, 5, 6);
                box(body, "hot", 4, 0, -4, -4.25F, -4, -3, -4, 8, 5, 6);
                box(body, "tooth_a", 3, -2, -6, -8.4F, -1, 0, -1, 2, 2, 2);
                box(body, "tooth_b", 3, 2, -6, -8.4F, -1, 0, -1, 2, 2, 2);
                box(body, "eye_a", 2, -3.5F, -10, -5, -1, -1, -1, 2, 2, 2);
                box(body, "eye_b", 2, 3.5F, -10, -5, -1, -1, -1, 2, 2, 2);
                for (int i = 0; i < 4; i++) box(body, "foot" + i, 0, i % 2 == 0 ? -5 : 5, -2, i < 2 ? -5 : 4, -2, 0, -2, 4, 2, 4);
                for (int i = 0; i < 3; i++) {
                    PartDefinition cup = body.addOrReplaceChild("cup" + i, CubeListBuilder.create(), PartPose.offset(-5 + i * 5, -1, -13));
                    box(cup, "clay", 5, 0, 0, 0, -1, -2 - i % 2, -1, 3, 3, 3);
                    box(cup, "rim", 3, 0, 0, 0, -1, -3 - i % 2, -1, 3, 1, 3);
                }
            }
            case LONGWAKE -> {
                box(body, "barrel", 0, 0, 0, 0, -14, -12, -16, 28, 19, 45);
                box(body, "head", 1, 0, 0, -18, -14, -10, -11, 28, 12, 19);
                box(body, "tail", 0, 0, -2, 28, -8, -8, 0, 16, 14, 22);
                box(body, "fluke", 1, 0, -4, 48, -14, -1, -2, 28, 3, 9);
                for (int i = 0; i < 5; i++) {
                    int h = 7 - i / 2;
                    box(body, "fin" + i, 2, 0, -11 + i / 2, -6 + i * 10, -2, -h, -1, 4, h, 7);
                }
                PartDefinition jaw = body.addOrReplaceChild("jaw", CubeListBuilder.create(), PartPose.offset(0, 0, -20));
                box(jaw, "shovel", 3, 0, 0, -1, -13, 0, -11, 26, 4, 11);
                for (int i = 0; i < 9; i++) box(jaw, "baleen" + i, 4, i * 2.7F - 11, -1, -11, 0, -3, 0, 1, 4, 2);
                box(jaw, "parcel", 5, 0, -1, -12, -4, -3, -2, 8, 4, 4);
            }
        }
        return LayerDefinition.create(mesh, 160, 480);
    }

    private static final class RiverModel extends HierarchicalModel<RiverMob> {
        private final ModelPart root;
        private final ModelPart body;
        private final Creature creature;

        RiverModel(ModelPart root, Creature creature) {
            this.root = root;
            this.body = root.getChild("body");
            this.creature = creature;
        }

        @Override public ModelPart root() { return root; }

        @Override
        public void setupAnim(RiverMob entity, float swing, float strength, float age, float yaw, float pitch) {
            root.getAllParts().forEach(ModelPart::resetPose);
            int stage = entity.poseStage();
            switch (creature) {
                case PUNT -> {
                    Punt punt = (Punt) entity;
                    ModelPart hull = body.getChild("hull");
                    hull.visible = punt.shell() >= 0;
                    body.getChild("hat").visible = !hull.visible;
                    hull.zRot = punt.ready() ? Mth.PI : Mth.sin(age * 0.09F) * 0.04F;
                    for (int i = 0; i < 6; i++) {
                        ModelPart leg = body.getChild("leg" + i);
                        leg.yRot = Mth.cos(age * 0.44F + i * 2.1F) * (strength * 0.62F + 0.11F);
                        leg.zRot = (i < 3 ? -1 : 1) * (0.31F + Mth.sin(age * 0.44F + i) * 0.24F * strength);
                    }
                    body.getChild("claw_left").yRot = 0.20F + Mth.sin(age * 0.13F) * 0.15F;
                    body.getChild("claw_right").yRot = -0.20F - Mth.sin(age * 0.13F) * 0.15F;
                }
                case HEMSTITCH -> {
                    body.zRot = stage == 2 ? Mth.PI : 0;
                    body.y -= stage == 2 ? 3 : 0;
                    for (int i = 0; i < 2; i++) {
                        ModelPart arm = body.getChild("arm" + i);
                        arm.yRot = (i == 0 ? -1 : 1) * (stage == 1 ? 0.19F : stage == 2 ? 1.25F : 0.48F);
                        arm.zRot = (i == 0 ? 1 : -1) * (stage == 1 ? 0.8F : 0.13F + Mth.sin(age * 0.19F + i) * 0.08F);
                    }
                }
                case BOBBIN -> {
                    body.xRot = stage == 3 ? -0.18F : 0.26F;
                    body.zRot = stage == 2 ? Mth.PI : Mth.sin(age * 0.20F) * 0.16F;
                    body.y -= stage == 2 ? 4 : 0;
                    body.getChild("tail").yRot = Mth.sin(age * 0.65F) * 0.53F;
                }
                case KILNMOUTH -> {
                    body.getChild("hot").visible = stage == 5;
                    body.getChild("throat").visible = stage != 5;
                    ModelPart throat = body.getChild(stage == 5 ? "hot" : "throat");
                    if (stage == 4 || stage == 5) throat.xScale = throat.yScale = 1.13F + Mth.sin(age * 0.25F) * 0.09F;
                    int cups = stage >= 6 ? stage - 5 : stage <= 3 ? stage : 0;
                    for (int i = 0; i < 3; i++) {
                        ModelPart cup = body.getChild("cup" + i);
                        cup.visible = i < cups;
                        if (stage >= 6) cup.yRot = age * 0.05F;
                    }
                    for (int i = 0; i < 4; i++) body.getChild("foot" + i).xRot = Mth.cos(swing * 0.6F + i * Mth.PI) * strength;
                }
                case LONGWAKE -> {
                    body.getChild("tail").yRot = Mth.sin(age * 0.11F) * 0.22F;
                    body.getChild("fluke").yRot = Mth.sin(age * 0.11F - 0.7F) * 0.34F;
                    ModelPart jaw = body.getChild("jaw");
                    jaw.xRot = stage >= 2 ? 0.38F : 0.08F + Mth.sin(age * 0.16F) * 0.05F;
                    jaw.getChild("parcel").visible = ((Longwake) entity).hasParcel();
                    for (int i = 0; i < 5; i++) body.getChild("fin" + i).zRot = Mth.sin(age * 0.1F + i * 0.55F) * 0.16F;
                }
            }
        }
    }
}

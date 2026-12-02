package com.oculifelis.crookedwater;

import net.minecraft.client.animation.AnimationChannel;
import net.minecraft.client.animation.AnimationDefinition;
import net.minecraft.client.animation.Keyframe;
import net.minecraft.client.animation.KeyframeAnimations;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

/** Box layer and keyframe clips for the mob. Written by art/models/longwake.bbmodel (art/tools/longwake.py) from the same spec that paints the texture. Edit the spec, not this file. */
final class LongwakeRig {
    static LayerDefinition create() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot().addOrReplaceChild("root", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition p_root = root.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0F, 24F, 0F));
        PartDefinition p_body = p_root.addOrReplaceChild("body", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-9F, -7F, -14F, 18F, 14F, 22F, new CubeDeformation(0F))
            .texOffs(0, 37).addBox(-7F, 7F, -12F, 14F, 1F, 18F, new CubeDeformation(0F)), PartPose.offset(0F, 5F, -6F));
        PartDefinition p_head = p_body.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(153, 0).addBox(-8F, -6F, -10F, 16F, 10F, 10F, new CubeDeformation(0F)), PartPose.offset(0F, 0F, -14F));
        PartDefinition p_brow = p_head.addOrReplaceChild("brow", CubeListBuilder.create()
            .texOffs(7, 72).addBox(-7F, 0F, -3F, 14F, 4F, 5F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, -5.5F, -7F, 0.32F, 0F, 0F));
        PartDefinition p_baleen = p_head.addOrReplaceChild("baleen", CubeListBuilder.create()
            .texOffs(18, 83).addBox(-7.5F, 0F, -5F, 15F, 3F, 0F, new CubeDeformation(0F))
            .texOffs(47, 57).addBox(-7.5F, 0F, -5F, 0F, 3F, 10F, new CubeDeformation(0F))
            .texOffs(68, 57).addBox(7.5F, 0F, -5F, 0F, 3F, 10F, new CubeDeformation(0F)), PartPose.offset(0F, 3.5F, -5F));
        PartDefinition p_jaw = p_head.addOrReplaceChild("jaw", CubeListBuilder.create()
            .texOffs(65, 37).addBox(-10F, 0F, -15F, 20F, 3F, 15F, new CubeDeformation(0F))
            .texOffs(89, 57).addBox(-8F, 3F, -12F, 16F, 1F, 11F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, 6.5F, 1F, 0.05F, 0F, 0F));
        PartDefinition p_parcel = p_jaw.addOrReplaceChild("parcel", CubeListBuilder.create()
            .texOffs(196, 72).addBox(-3F, -3F, -2F, 6F, 3F, 4F, new CubeDeformation(0F))
            .texOffs(49, 83).addBox(-3.5F, -3.5F, -0.5F, 7F, 1F, 1F, new CubeDeformation(0F)), PartPose.offset(0F, -0.3998F, -7.99F));
        PartDefinition p_gill_l = p_head.addOrReplaceChild("gill_l", CubeListBuilder.create()
            .texOffs(212, 57).addBox(0F, -4F, 0F, 0F, 8F, 3F, new CubeDeformation(0F))
            .texOffs(249, 57).addBox(-0.6F, -3.5F, 2F, 0F, 7F, 3F, new CubeDeformation(0F)), PartPose.offsetAndRotation(-8F, -1F, -1F, 0F, -0.32F, 0F));
        PartDefinition p_pec_l = p_body.addOrReplaceChild("pec_l", CubeListBuilder.create()
            .texOffs(130, 72).addBox(-9F, 0F, 0F, 9F, 0F, 7F, new CubeDeformation(0F)), PartPose.offsetAndRotation(-9F, 4F, -9F, 0.1F, -0.3F, -0.45F));
        PartDefinition p_gill_r = p_head.addOrReplaceChild("gill_r", CubeListBuilder.create()
            .texOffs(219, 57).addBox(0F, -4F, 0F, 0F, 8F, 3F, new CubeDeformation(0F))
            .texOffs(0, 72).addBox(0.6F, -3.5F, 2F, 0F, 7F, 3F, new CubeDeformation(0F)), PartPose.offsetAndRotation(8F, -1F, -1F, 0F, 0.32F, 0F));
        PartDefinition p_pec_r = p_body.addOrReplaceChild("pec_r", CubeListBuilder.create()
            .texOffs(163, 72).addBox(0F, 0F, 0F, 9F, 0F, 7F, new CubeDeformation(0F)), PartPose.offsetAndRotation(9F, 4F, -9F, 0.1F, 0.3F, 0.45F));
        PartDefinition p_tail1 = p_body.addOrReplaceChild("tail1", CubeListBuilder.create()
            .texOffs(102, 0).addBox(-7.5F, -5.5F, 0F, 15F, 11F, 10F, new CubeDeformation(0F)), PartPose.offset(0F, -1.5F, 8F));
        PartDefinition p_belly1 = p_tail1.addOrReplaceChild("belly1", CubeListBuilder.create()
            .texOffs(0, 57).addBox(-6.5F, -1F, 0F, 13F, 4F, 10F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, 5.5F, 0F, -0.3F, 0F, 0F));
        PartDefinition p_tail2 = p_tail1.addOrReplaceChild("tail2", CubeListBuilder.create()
            .texOffs(136, 37).addBox(-6F, -4.5F, 0F, 12F, 9F, 9F, new CubeDeformation(0F)), PartPose.offset(0F, -0.5F, 10F));
        PartDefinition p_belly2 = p_tail2.addOrReplaceChild("belly2", CubeListBuilder.create()
            .texOffs(144, 57).addBox(-5F, -1F, 0F, 10F, 3F, 9F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, 4.5F, 0F, -0.1667F, 0F, 0F));
        PartDefinition p_tail3 = p_tail2.addOrReplaceChild("tail3", CubeListBuilder.create()
            .texOffs(179, 37).addBox(-4F, -3.5F, 0F, 8F, 7F, 8F, new CubeDeformation(0F)), PartPose.offset(0F, -0.5F, 9F));
        PartDefinition p_belly3 = p_tail3.addOrReplaceChild("belly3", CubeListBuilder.create()
            .texOffs(183, 57).addBox(-3F, -1F, 0F, 6F, 3F, 8F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, 3.5F, 0F, -0.1875F, 0F, 0F));
        PartDefinition p_tail4 = p_tail3.addOrReplaceChild("tail4", CubeListBuilder.create()
            .texOffs(226, 57).addBox(-2.5F, -2F, 0F, 5F, 4F, 6F, new CubeDeformation(0F)), PartPose.offset(0F, -1F, 8F));
        PartDefinition p_belly4 = p_tail4.addOrReplaceChild("belly4", CubeListBuilder.create()
            .texOffs(46, 72).addBox(-1.5F, -1F, 0F, 3F, 3F, 6F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, 2F, 0F, -0.4167F, 0F, 0F));
        PartDefinition p_fluke = p_tail4.addOrReplaceChild("fluke", CubeListBuilder.create()
            .texOffs(81, 0).addBox(0F, -9F, -1F, 0F, 18F, 10F, new CubeDeformation(0F))
            .texOffs(217, 72).addBox(-1F, -2F, -1F, 2F, 4F, 3F, new CubeDeformation(0F)), PartPose.offset(0F, 0F, 6F));
        PartDefinition p_dorsal0 = p_body.addOrReplaceChild("dorsal0", CubeListBuilder.create()
            .texOffs(65, 72).addBox(-1F, -2F, -1F, 2F, 4F, 4F, new CubeDeformation(0F))
            .texOffs(228, 72).addBox(-1F, -4F, -1F, 2F, 2F, 2F, new CubeDeformation(0F)), PartPose.offset(0F, -7F, -7F));
        PartDefinition p_dorsal1 = p_body.addOrReplaceChild("dorsal1", CubeListBuilder.create()
            .texOffs(78, 72).addBox(-1F, -2F, -1F, 2F, 4F, 4F, new CubeDeformation(0F))
            .texOffs(237, 72).addBox(-1F, -4F, -1F, 2F, 2F, 2F, new CubeDeformation(0F)), PartPose.offset(0F, -7F, 3F));
        PartDefinition p_dorsal2 = p_tail1.addOrReplaceChild("dorsal2", CubeListBuilder.create()
            .texOffs(91, 72).addBox(-1F, -2F, -1F, 2F, 4F, 4F, new CubeDeformation(0F))
            .texOffs(246, 72).addBox(-1F, -4F, -1F, 2F, 2F, 2F, new CubeDeformation(0F)), PartPose.offset(0F, -5.5F, 4F));
        PartDefinition p_dorsal3 = p_tail2.addOrReplaceChild("dorsal3", CubeListBuilder.create()
            .texOffs(104, 72).addBox(-1F, -2F, -1F, 2F, 4F, 4F, new CubeDeformation(0F))
            .texOffs(0, 83).addBox(-1F, -4F, -1F, 2F, 2F, 2F, new CubeDeformation(0F)), PartPose.offset(0F, -5F, 3F));
        PartDefinition p_dorsal4 = p_tail3.addOrReplaceChild("dorsal4", CubeListBuilder.create()
            .texOffs(117, 72).addBox(-1F, -2F, -1F, 2F, 4F, 4F, new CubeDeformation(0F))
            .texOffs(9, 83).addBox(-1F, -4F, -1F, 2F, 2F, 2F, new CubeDeformation(0F)), PartPose.offset(0F, -4.5F, 2F));
        return LayerDefinition.create(mesh, 256, 128);
    }

    static final AnimationDefinition IDLE = idle();
    static final AnimationDefinition SWIM = swim();
    static final AnimationDefinition SNEEZE = sneeze();

    private static AnimationDefinition idle() {
        return AnimationDefinition.Builder.withLength(3F).looping()
            .addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 1.14F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 0.8061F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(0F, -0.8061F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, -1.14F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(0F, -0.8061F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.degreeVec(0F, 0.8061F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 1.14F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 1.2451F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 1.4969F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0.8718F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(0F, -0.2639F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, -1.2451F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(0F, -1.4969F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(0F, -0.8718F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.degreeVec(0F, 0.2639F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 1.2451F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("body", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0F, KeyframeAnimations.scaleVec(1.02F, 1F, 1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.scaleVec(1.0141F, 1F, 1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.scaleVec(1F, 1F, 1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.scaleVec(0.9859F, 1F, 1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.scaleVec(0.98F, 1F, 1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.scaleVec(0.9859F, 1F, 1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.scaleVec(1F, 1F, 1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.scaleVec(1.0141F, 1F, 1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.scaleVec(1.02F, 1F, 1F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("tail1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0.9098F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 2.4108F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 2.4996F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(0F, 1.1242F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, -0.9098F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(0F, -2.4108F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(0F, -2.4996F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.degreeVec(0F, -1.1242F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 0.9098F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("tail2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, -1.0819F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 2.09F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 4.0376F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(0F, 3.62F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 1.0819F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(0F, -2.09F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(0F, -4.0376F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.degreeVec(0F, -3.62F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, -1.0819F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("tail3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, -4.6576F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, -0.5299F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 3.9081F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(0F, 6.0569F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 4.6576F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(0F, 0.5299F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(0F, -3.9081F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.degreeVec(0F, -6.0569F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, -4.6576F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("tail4", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, -9.2746F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, -5.9844F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0.8114F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(0F, 7.1319F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 9.2746F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(0F, 5.9844F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(0F, -0.8114F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.degreeVec(0F, -7.1319F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, -9.2746F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("fluke", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, -8.8854F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, -9.9104F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, -5.13F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(0F, 2.6555F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 8.8854F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(0F, 9.9104F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(0F, 5.13F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.degreeVec(0F, -2.6555F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, -8.8854F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("dorsal0", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0F, KeyframeAnimations.posVec(0F, -0.6F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.posVec(0F, -0.4243F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.posVec(0F, 0.4243F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.posVec(0F, 0.6F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.posVec(0F, 0.4243F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.posVec(0F, -0.4243F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.posVec(0F, -0.6F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("dorsal0", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(6F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(4.2426F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(-4.2426F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(-6F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(-4.2426F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.degreeVec(4.2426F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(6F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("dorsal1", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0F, KeyframeAnimations.posVec(0F, 0.317F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1875F, KeyframeAnimations.posVec(0F, 0.7048F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.posVec(0F, 0.6797F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5625F, KeyframeAnimations.posVec(0F, 0.2565F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.posVec(0F, -0.317F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9375F, KeyframeAnimations.posVec(0F, -0.7048F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.posVec(0F, -0.6797F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.3125F, KeyframeAnimations.posVec(0F, -0.2565F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.posVec(0F, 0.317F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6875F, KeyframeAnimations.posVec(0F, 0.7048F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.posVec(0F, 0.6797F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0625F, KeyframeAnimations.posVec(0F, 0.2565F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.posVec(0F, -0.317F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.4375F, KeyframeAnimations.posVec(0F, -0.7048F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.posVec(0F, -0.6797F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.8125F, KeyframeAnimations.posVec(0F, -0.2565F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.posVec(0F, 0.317F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("dorsal1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(-1.5529F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(-5.1962F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(-5.7956F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(-3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(1.5529F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(5.1962F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.degreeVec(5.7956F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("dorsal2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0F, KeyframeAnimations.posVec(0F, 0.3857F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.posVec(0F, -0.0523F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.posVec(0F, -0.4596F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.posVec(0F, -0.5977F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.posVec(0F, -0.3857F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.posVec(0F, 0.0523F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.posVec(0F, 0.4596F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.posVec(0F, 0.5977F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.posVec(0F, 0.3857F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("dorsal2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(-3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(-5.7956F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(-5.1962F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(-1.5529F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(5.7956F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(5.1962F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.degreeVec(1.5529F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(-3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("dorsal3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0F, KeyframeAnimations.posVec(0F, 0.5303F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1875F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.posVec(0F, -0.5303F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5625F, KeyframeAnimations.posVec(0F, -0.75F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.posVec(0F, -0.5303F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9375F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.posVec(0F, 0.5303F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.3125F, KeyframeAnimations.posVec(0F, 0.75F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.posVec(0F, 0.5303F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6875F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.posVec(0F, -0.5303F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0625F, KeyframeAnimations.posVec(0F, -0.75F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.posVec(0F, -0.5303F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.4375F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.posVec(0F, 0.5303F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.8125F, KeyframeAnimations.posVec(0F, 0.75F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.posVec(0F, 0.5303F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("dorsal3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(-6F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(-4.2426F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(4.2426F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(6F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(4.2426F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.degreeVec(-4.2426F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(-6F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("dorsal4", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0F, KeyframeAnimations.posVec(0F, -0.5638F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.posVec(0F, -0.5438F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.posVec(0F, -0.2052F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.posVec(0F, 0.2536F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.posVec(0F, 0.5638F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.posVec(0F, 0.5438F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.posVec(0F, 0.2052F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.posVec(0F, -0.2536F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.posVec(0F, -0.5638F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("dorsal4", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(-3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(1.5529F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(5.1962F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(5.7956F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(-1.5529F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(-5.1962F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.degreeVec(-5.7956F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(-3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("jaw", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(4F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(3.4142F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(2F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(0.5858F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(0.5858F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(2F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.degreeVec(3.4142F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(4F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("gill_l", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, -5F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1875F, KeyframeAnimations.degreeVec(0F, -3.5355F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5625F, KeyframeAnimations.degreeVec(0F, 3.5355F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 5F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9375F, KeyframeAnimations.degreeVec(0F, 3.5355F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.3125F, KeyframeAnimations.degreeVec(0F, -3.5355F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, -5F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6875F, KeyframeAnimations.degreeVec(0F, -3.5355F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0625F, KeyframeAnimations.degreeVec(0F, 3.5355F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(0F, 5F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.4375F, KeyframeAnimations.degreeVec(0F, 3.5355F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.8125F, KeyframeAnimations.degreeVec(0F, -3.5355F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, -5F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("gill_r", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 5F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1875F, KeyframeAnimations.degreeVec(0F, 3.5355F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5625F, KeyframeAnimations.degreeVec(0F, -3.5355F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, -5F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9375F, KeyframeAnimations.degreeVec(0F, -3.5355F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.3125F, KeyframeAnimations.degreeVec(0F, 3.5355F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 5F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6875F, KeyframeAnimations.degreeVec(0F, 3.5355F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0625F, KeyframeAnimations.degreeVec(0F, -3.5355F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(0F, -5F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.4375F, KeyframeAnimations.degreeVec(0F, -3.5355F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.8125F, KeyframeAnimations.degreeVec(0F, 3.5355F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 5F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("pec_l", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 6F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 0F, 4.2426F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(0F, 0F, -4.2426F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 0F, -6F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(0F, 0F, -4.2426F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.degreeVec(0F, 0F, 4.2426F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 0F, 6F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("pec_r", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, -6F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 0F, -4.2426F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(0F, 0F, 4.2426F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 0F, 6F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(0F, 0F, 4.2426F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.degreeVec(0F, 0F, -4.2426F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 0F, -6F), AnimationChannel.Interpolations.CATMULLROM)))
            .build();
    }

    private static AnimationDefinition swim() {
        return AnimationDefinition.Builder.withLength(2F).looping()
            .addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 3.5F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 2.4749F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, -2.4749F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, -3.5F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.degreeVec(0F, -2.4749F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(0F, 2.4749F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, 3.5F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 4.2898F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 5.5787F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 3.5996F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, -0.4881F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, -4.2898F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.degreeVec(0F, -5.5787F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, -3.5996F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(0F, 0.4881F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, 4.2898F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0F, KeyframeAnimations.posVec(0F, -0.43F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.posVec(0F, -0.3041F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.posVec(0F, 0.3041F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.posVec(0F, 0.43F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.posVec(0F, 0.3041F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.posVec(0F, -0.3041F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.posVec(0F, -0.43F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("tail1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 1.2155F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 5.7341F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 6.8937F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 4.015F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, -1.2155F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.degreeVec(0F, -5.7341F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, -6.8937F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(0F, -4.015F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, 1.2155F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("tail2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, -3.5F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 1.8117F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 6.0622F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 6.7615F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 3.5F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.degreeVec(0F, -1.8117F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, -6.0622F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(0F, -6.7615F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, -3.5F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("tail3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, -6.5778F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, -2.9583F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 2.3941F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 6.3442F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 6.5778F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.degreeVec(0F, 2.9583F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, -2.3941F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(0F, -6.3442F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, -6.5778F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("tail4", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, -6.9067F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, -6.6614F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, -2.5138F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 3.1062F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 6.9067F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.degreeVec(0F, 6.6614F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 2.5138F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(0F, -3.1062F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, -6.9067F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("fluke", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, -9.1F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, -17.5799F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, -15.7617F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, -4.7105F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 9.1F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.degreeVec(0F, 17.5799F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 15.7617F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(0F, 4.7105F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, -9.1F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("dorsal0", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0F, KeyframeAnimations.posVec(0F, -0.6F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.posVec(0F, -0.4243F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.posVec(0F, 0.4243F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.posVec(0F, 0.6F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.posVec(0F, 0.4243F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.posVec(0F, -0.4243F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.posVec(0F, -0.6F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("dorsal0", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(6F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(4.2426F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(-4.2426F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(-6F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.degreeVec(-4.2426F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(4.2426F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(6F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("dorsal1", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0F, KeyframeAnimations.posVec(0F, 0.317F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.posVec(0F, 0.7048F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.posVec(0F, 0.6797F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.posVec(0F, 0.2565F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0F, -0.317F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.posVec(0F, -0.7048F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.posVec(0F, -0.6797F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.posVec(0F, -0.2565F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.posVec(0F, 0.317F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.posVec(0F, 0.7048F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.posVec(0F, 0.6797F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.375F, KeyframeAnimations.posVec(0F, 0.2565F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.posVec(0F, -0.317F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625F, KeyframeAnimations.posVec(0F, -0.7048F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.posVec(0F, -0.6797F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.posVec(0F, -0.2565F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.posVec(0F, 0.317F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("dorsal1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(-1.5529F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-5.1962F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(-5.7956F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(-3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.degreeVec(1.5529F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(5.1962F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(5.7956F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("dorsal2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0F, KeyframeAnimations.posVec(0F, 0.3857F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.posVec(0F, -0.0523F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0F, -0.4596F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.posVec(0F, -0.5977F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.posVec(0F, -0.3857F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.posVec(0F, 0.0523F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.posVec(0F, 0.4596F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.posVec(0F, 0.5977F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.posVec(0F, 0.3857F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("dorsal2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(-3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(-5.7956F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-5.1962F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(-1.5529F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.degreeVec(5.7956F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(5.1962F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(1.5529F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(-3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("dorsal3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0F, KeyframeAnimations.posVec(0F, 0.5303F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.posVec(0F, -0.5303F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.posVec(0F, -0.75F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0F, -0.5303F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.posVec(0F, 0.5303F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.posVec(0F, 0.75F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.posVec(0F, 0.5303F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.posVec(0F, -0.5303F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.375F, KeyframeAnimations.posVec(0F, -0.75F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.posVec(0F, -0.5303F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.posVec(0F, 0.5303F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.posVec(0F, 0.75F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.posVec(0F, 0.5303F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("dorsal3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(-6F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(-4.2426F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(4.2426F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(6F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.degreeVec(4.2426F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(-4.2426F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(-6F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("dorsal4", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0F, KeyframeAnimations.posVec(0F, -0.5638F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.posVec(0F, -0.5438F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0F, -0.2052F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.posVec(0F, 0.2536F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.posVec(0F, 0.5638F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.posVec(0F, 0.5438F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.posVec(0F, 0.2052F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.posVec(0F, -0.2536F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.posVec(0F, -0.5638F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("dorsal4", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(-3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(1.5529F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(5.1962F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(5.7956F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.degreeVec(-1.5529F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(-5.1962F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(-5.7956F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(-3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("pec_l", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 12F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, 8.4853F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, -8.4853F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 0F, -12F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.degreeVec(0F, 0F, -8.4853F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(0F, 0F, 8.4853F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, 0F, 12F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("pec_r", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, -12F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, -8.4853F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 8.4853F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 0F, 12F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.degreeVec(0F, 0F, 8.4853F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(0F, 0F, -8.4853F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, 0F, -12F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("gill_l", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, -5.1962F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, -1.5529F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 3F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 5.7956F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 5.1962F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.degreeVec(0F, 1.5529F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, -3F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(0F, -5.7956F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, -5.1962F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("gill_r", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 5.1962F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 1.5529F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, -3F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, -5.7956F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, -5.1962F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.degreeVec(0F, -1.5529F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 3F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(0F, 5.7956F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, 5.1962F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .build();
    }

    private static AnimationDefinition sneeze() {
        return AnimationDefinition.Builder.withLength(1.2F)
            .addAnimation("jaw", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3F, KeyframeAnimations.degreeVec(26F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(30F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.72F, KeyframeAnimations.degreeVec(34F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.95F, KeyframeAnimations.degreeVec(22F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(20F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3F, KeyframeAnimations.degreeVec(-8F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(-14F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(10F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.85F, KeyframeAnimations.degreeVec(4F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(-3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.72F, KeyframeAnimations.degreeVec(3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("gill_l", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.55F, KeyframeAnimations.degreeVec(0F, -14F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(0F, -30F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9F, KeyframeAnimations.degreeVec(0F, -4F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("gill_r", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.55F, KeyframeAnimations.degreeVec(0F, 14F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(0F, 30F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9F, KeyframeAnimations.degreeVec(0F, 4F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("parcel", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.68F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.85F, KeyframeAnimations.posVec(0F, 6F, -9F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.2F, KeyframeAnimations.posVec(0F, 8F, -14F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("parcel", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.68F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(-40F, 25F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("dorsal0", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6F, KeyframeAnimations.posVec(0F, 0.8F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.posVec(0F, -0.6F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.2F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("dorsal1", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6F, KeyframeAnimations.posVec(0F, 0.8F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.posVec(0F, -0.6F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.2F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("dorsal2", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6F, KeyframeAnimations.posVec(0F, 0.8F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.posVec(0F, -0.6F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.2F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("dorsal3", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6F, KeyframeAnimations.posVec(0F, 0.8F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.posVec(0F, -0.6F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.2F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("dorsal4", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6F, KeyframeAnimations.posVec(0F, 0.8F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.posVec(0F, -0.6F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.2F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .build();
    }

    private LongwakeRig() {
    }
}

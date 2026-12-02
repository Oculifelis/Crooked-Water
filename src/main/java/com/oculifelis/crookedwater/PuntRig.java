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

/** Box layer and keyframe clips for the mob. Written by art/models/punt.bbmodel (art/tools/punt.py) from the same spec that paints the texture. Edit the spec, not this file. */
final class PuntRig {
    static LayerDefinition create() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot().addOrReplaceChild("root", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition p_root = root.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0F, 24F, 0F));
        PartDefinition p_body = p_root.addOrReplaceChild("body", CubeListBuilder.create()
            .texOffs(0, 110).addBox(-6F, -3.5F, -6F, 12F, 5F, 11F, new CubeDeformation(0F))
            .texOffs(22, 157).addBox(-5F, -2.5F, -7F, 10F, 3F, 1F, new CubeDeformation(0F))
            .texOffs(0, 127).addBox(-4.5F, 1.5F, -5F, 9F, 1F, 9F, new CubeDeformation(0F)), PartPose.offset(0F, -8F, 0F));
        PartDefinition p_head = p_body.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(35, 163).addBox(-2.5F, 0F, -1.5F, 5F, 2F, 1F, new CubeDeformation(0F))
            .texOffs(99, 163).addBox(-1.5F, 2F, -1.2F, 3F, 1F, 1F, new CubeDeformation(0F)), PartPose.offset(0F, 0F, -6.5F));
        PartDefinition p_abdomen = p_body.addOrReplaceChild("abdomen", CubeListBuilder.create()
            .texOffs(99, 127).addBox(-3.5F, 0F, -2.5F, 7F, 5F, 5F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, -2.5F, 3.5F, 2.5536F, 0F, 0F));
        PartDefinition p_abdomen_tip = p_abdomen.addOrReplaceChild("abdomen_tip", CubeListBuilder.create()
            .texOffs(83, 138).addBox(-2.5F, 0F, -2F, 5F, 4F, 4F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, 5.4083F, 0F, 2.0344F, 0F, 0F));
        PartDefinition p_eye_l1 = p_body.addOrReplaceChild("eye_l1", CubeListBuilder.create()
            .texOffs(115, 138).addBox(-0.5F, 0F, -0.5F, 1F, 7F, 1F, new CubeDeformation(0F)), PartPose.offsetAndRotation(-2F, -0.5F, -6.5F, -1.492F, 0.2255F, 0.0176F));
        PartDefinition p_eye_l2 = p_eye_l1.addOrReplaceChild("eye_l2", CubeListBuilder.create()
            .texOffs(78, 138).addBox(-0.5F, 0F, -0.5F, 1F, 8F, 1F, new CubeDeformation(0F))
            .texOffs(45, 157).addBox(-1F, 7F, -1F, 2F, 2F, 2F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, 6.6895F, 0F, -1.2906F, 0.3126F, -0.1379F));
        PartDefinition p_eye_r1 = p_body.addOrReplaceChild("eye_r1", CubeListBuilder.create()
            .texOffs(120, 138).addBox(-0.5F, 0F, -0.5F, 1F, 7F, 1F, new CubeDeformation(0F)), PartPose.offsetAndRotation(2F, -1F, -6.5F, -1.4979F, -0.21F, -0.0152F));
        PartDefinition p_eye_r2 = p_eye_r1.addOrReplaceChild("eye_r2", CubeListBuilder.create()
            .texOffs(73, 138).addBox(-0.5F, 0F, -0.5F, 1F, 9F, 1F, new CubeDeformation(0F))
            .texOffs(54, 157).addBox(-1F, 8F, -1F, 2F, 2F, 2F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, 7.1764F, 0F, -1.4614F, -0.3327F, 0.1747F));
        PartDefinition p_claw_big_arm = p_body.addOrReplaceChild("claw_big_arm", CubeListBuilder.create()
            .texOffs(102, 138).addBox(-1.5F, 0F, -1.5F, 3F, 5F, 3F, new CubeDeformation(0F)), PartPose.offsetAndRotation(-4.5F, 0.5F, -5.5F, -1.1934F, 0.7294F, 0.2582F));
        PartDefinition p_claw_big = p_claw_big_arm.addOrReplaceChild("claw_big", CubeListBuilder.create()
            .texOffs(0, 138).addBox(-2F, 0F, -2.5F, 4F, 5F, 5F, new CubeDeformation(0F))
            .texOffs(0, 157).addBox(-1.5F, 5F, 0F, 3F, 3F, 2F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, 5.0498F, 0F, -1.857F, -0.2006F, 2.4344F));
        PartDefinition p_claw_big_finger = p_claw_big.addOrReplaceChild("claw_big_finger", CubeListBuilder.create()
            .texOffs(11, 157).addBox(-1.5F, 0F, -2.5F, 3F, 3F, 2F, new CubeDeformation(0F)), PartPose.offset(0F, 5F, 0F));
        PartDefinition p_claw_small_arm = p_body.addOrReplaceChild("claw_small_arm", CubeListBuilder.create()
            .texOffs(76, 149).addBox(-1F, 0F, -1F, 2F, 4F, 2F, new CubeDeformation(0F)), PartPose.offsetAndRotation(4.5F, 0.5F, -5.5F, -1.3583F, -0.6769F, -0.1343F));
        PartDefinition p_claw_small = p_claw_small_arm.addOrReplaceChild("claw_small", CubeListBuilder.create()
            .texOffs(0, 149).addBox(-1.5F, 0F, -1.5F, 3F, 4F, 3F, new CubeDeformation(0F))
            .texOffs(48, 163).addBox(-1F, 4F, 0F, 2F, 2F, 1F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, 3.937F, 0F, -1.0273F, -0.2158F, 0.5594F));
        PartDefinition p_claw_small_finger = p_claw_small.addOrReplaceChild("claw_small_finger", CubeListBuilder.create()
            .texOffs(55, 163).addBox(-1F, 0F, -1.5F, 2F, 2F, 1F, new CubeDeformation(0F)), PartPose.offset(0F, 4F, 0F));
        PartDefinition p_leg_l1 = p_body.addOrReplaceChild("leg_l1", CubeListBuilder.create()
            .texOffs(13, 149).addBox(-1F, 0F, -1F, 2F, 5F, 2F, new CubeDeformation(0F)), PartPose.offsetAndRotation(-6F, 0.8F, -3F, -1.5708F, -1.1695F, -2.84F));
        PartDefinition p_leg_l1_lower = p_leg_l1.addOrReplaceChild("leg_l1_lower", CubeListBuilder.create()
            .texOffs(19, 138).addBox(-1F, 0F, -1F, 2F, 8F, 2F, new CubeDeformation(0F))
            .texOffs(69, 163).addBox(-0.5F, 8F, -0.5F, 1F, 2F, 1F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, 5.1196F, 0F, -1.484F, 0.2114F, -0.3831F));
        PartDefinition p_leg_l2 = p_body.addOrReplaceChild("leg_l2", CubeListBuilder.create()
            .texOffs(22, 149).addBox(-1F, 0F, -1F, 2F, 5F, 2F, new CubeDeformation(0F)), PartPose.offsetAndRotation(-6F, 0.8F, 0F, 1.8724F, -1.5708F, 0F));
        PartDefinition p_leg_l2_lower = p_leg_l2.addOrReplaceChild("leg_l2_lower", CubeListBuilder.create()
            .texOffs(28, 138).addBox(-1F, 0F, -1F, 2F, 8F, 2F, new CubeDeformation(0F))
            .texOffs(74, 163).addBox(-0.5F, 8F, -0.5F, 1F, 2F, 1F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, 4.7127F, 0F, -1.4858F, -0.0536F, -0.0046F));
        PartDefinition p_leg_l3 = p_body.addOrReplaceChild("leg_l3", CubeListBuilder.create()
            .texOffs(31, 149).addBox(-1F, 0F, -1F, 2F, 5F, 2F, new CubeDeformation(0F)), PartPose.offsetAndRotation(-6F, 0.8F, 3F, 1.5708F, -1.2627F, 0.3016F));
        PartDefinition p_leg_l3_lower = p_leg_l3.addOrReplaceChild("leg_l3_lower", CubeListBuilder.create()
            .texOffs(37, 138).addBox(-1F, 0F, -1F, 2F, 8F, 2F, new CubeDeformation(0F))
            .texOffs(79, 163).addBox(-0.5F, 8F, -0.5F, 1F, 2F, 1F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, 4.9457F, 0F, -1.484F, -0.2114F, 0.2899F));
        PartDefinition p_leg_r1 = p_body.addOrReplaceChild("leg_r1", CubeListBuilder.create()
            .texOffs(40, 149).addBox(-1F, 0F, -1F, 2F, 5F, 2F, new CubeDeformation(0F)), PartPose.offsetAndRotation(6F, 0.8F, -3F, -1.5708F, -1.1695F, -0.3016F));
        PartDefinition p_leg_r1_lower = p_leg_r1.addOrReplaceChild("leg_r1_lower", CubeListBuilder.create()
            .texOffs(46, 138).addBox(-1F, 0F, -1F, 2F, 8F, 2F, new CubeDeformation(0F))
            .texOffs(84, 163).addBox(-0.5F, 8F, -0.5F, 1F, 2F, 1F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, 5.1196F, 0F, 1.484F, -0.2114F, -0.3831F));
        PartDefinition p_leg_r2 = p_body.addOrReplaceChild("leg_r2", CubeListBuilder.create()
            .texOffs(49, 149).addBox(-1F, 0F, -1F, 2F, 5F, 2F, new CubeDeformation(0F)), PartPose.offsetAndRotation(6F, 0.8F, 0F, -1.8724F, -1.5708F, 0F));
        PartDefinition p_leg_r2_lower = p_leg_r2.addOrReplaceChild("leg_r2_lower", CubeListBuilder.create()
            .texOffs(55, 138).addBox(-1F, 0F, -1F, 2F, 8F, 2F, new CubeDeformation(0F))
            .texOffs(89, 163).addBox(-0.5F, 8F, -0.5F, 1F, 2F, 1F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, 4.7127F, 0F, 1.4858F, 0.0536F, -0.0046F));
        PartDefinition p_leg_r3 = p_body.addOrReplaceChild("leg_r3", CubeListBuilder.create()
            .texOffs(58, 149).addBox(-1F, 0F, -1F, 2F, 5F, 2F, new CubeDeformation(0F)), PartPose.offsetAndRotation(6F, 0.8F, 3F, 1.5708F, -1.2627F, 2.84F));
        PartDefinition p_leg_r3_lower = p_leg_r3.addOrReplaceChild("leg_r3_lower", CubeListBuilder.create()
            .texOffs(64, 138).addBox(-1F, 0F, -1F, 2F, 8F, 2F, new CubeDeformation(0F))
            .texOffs(94, 163).addBox(-0.5F, 8F, -0.5F, 1F, 2F, 1F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, 4.9457F, 0F, 1.484F, 0.2114F, 0.2899F));
        PartDefinition p_lily = p_body.addOrReplaceChild("lily", CubeListBuilder.create()
            .texOffs(47, 110).addBox(-7F, 0F, -7F, 14F, 0F, 14F, new CubeDeformation(0F))
            .texOffs(63, 157).addBox(1.5F, -2F, -3.5F, 2F, 2F, 2F, new CubeDeformation(0F)), PartPose.offset(0F, -7.4F, 1.5F));
        PartDefinition p_hull = p_root.addOrReplaceChild("hull", CubeListBuilder.create()
            .texOffs(0, 88).addBox(-6F, 3.5F, -10F, 12F, 1F, 20F, new CubeDeformation(0F))
            .texOffs(65, 88).addBox(-1F, 4.5F, -9F, 2F, 1F, 18F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, -13.5F, 1F, 0F, 0F, 3.1416F));
        PartDefinition p_side_l = p_hull.addOrReplaceChild("side_l", CubeListBuilder.create()
            .texOffs(0, 61).addBox(-1F, -4F, -11F, 1F, 4F, 22F, new CubeDeformation(0F))
            .texOffs(0, 0).addBox(-1F, -8F, -13F, 1F, 4F, 26F, new CubeDeformation(0F))
            .texOffs(0, 31).addBox(-1.5F, -9F, -14F, 2F, 1F, 28F, new CubeDeformation(0F)), PartPose.offsetAndRotation(-6F, 4.5F, 0F, 0F, 0F, -0.23F));
        PartDefinition p_side_r = p_hull.addOrReplaceChild("side_r", CubeListBuilder.create()
            .texOffs(47, 61).addBox(0F, -4F, -11F, 1F, 4F, 22F, new CubeDeformation(0F))
            .texOffs(55, 0).addBox(0F, -8F, -13F, 1F, 4F, 26F, new CubeDeformation(0F))
            .texOffs(61, 31).addBox(-0.5F, -9F, -14F, 2F, 1F, 28F, new CubeDeformation(0F)), PartPose.offsetAndRotation(6F, 4.5F, 0F, 0F, 0F, 0.23F));
        PartDefinition p_bow = p_hull.addOrReplaceChild("bow", CubeListBuilder.create()
            .texOffs(37, 127).addBox(-7F, -9F, -1F, 14F, 9F, 1F, new CubeDeformation(0F))
            .texOffs(72, 157).addBox(-7.5F, -10F, -1.5F, 15F, 1F, 2F, new CubeDeformation(0F))
            .texOffs(62, 163).addBox(-1F, -7.5F, -2F, 2F, 2F, 1F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, 4F, -10F, 0.44F, 0F, 0F));
        PartDefinition p_stern = p_hull.addOrReplaceChild("stern", CubeListBuilder.create()
            .texOffs(68, 127).addBox(-7F, -9F, 0F, 14F, 9F, 1F, new CubeDeformation(0F))
            .texOffs(0, 163).addBox(-7.5F, -10F, -0.5F, 15F, 1F, 2F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, 4F, 10F, -0.44F, 0F, 0F));
        PartDefinition p_seat = p_hull.addOrReplaceChild("seat", CubeListBuilder.create()
            .texOffs(85, 149).addBox(-7F, 0F, -2F, 14F, 1F, 4F, new CubeDeformation(0F))
            .texOffs(67, 149).addBox(-1F, 1F, -1F, 2F, 5F, 2F, new CubeDeformation(0F)), PartPose.offset(0F, -2.5F, 1F));
        return LayerDefinition.create(mesh, 128, 192);
    }

    static final AnimationDefinition IDLE = idle();
    static final AnimationDefinition WALK = walk();
    static final AnimationDefinition BOARD = board();
    static final AnimationDefinition FERRY = ferry();
    static final AnimationDefinition BARE = bare();

    private static AnimationDefinition idle() {
        return AnimationDefinition.Builder.withLength(4F).looping()
            .addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0F, KeyframeAnimations.posVec(0F, -0.5F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0F, -0.3536F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.posVec(0F, 0.3536F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.posVec(0F, 0.5F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.posVec(0F, 0.3536F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.posVec(0F, -0.3536F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.posVec(0F, -0.5F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 0F, -0.8485F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 0F, -1.2F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 0F, -0.8485F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0F, 0F, 0.8485F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 0F, 1.2F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.degreeVec(0F, 0F, 0.8485F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("hull", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, -0.8F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 0F, 0.4141F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 0F, 1.3856F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 0F, 1.5455F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, 0F, 0.8F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0F, 0F, -0.4141F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 0F, -1.3856F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.degreeVec(0F, 0F, -1.5455F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(0F, 0F, -0.8F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("hull", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0F, KeyframeAnimations.posVec(0F, -0.2598F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0F, -0.0776F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.posVec(0F, 0.15F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.posVec(0F, 0.2898F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.posVec(0F, 0.2598F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.posVec(0F, 0.0776F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.posVec(0F, -0.15F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.posVec(0F, -0.2898F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.posVec(0F, -0.2598F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("abdomen", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0F, KeyframeAnimations.scaleVec(1.05F, 1F, 1.05F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.scaleVec(1.0354F, 1F, 1.0354F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.scaleVec(1F, 1F, 1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.scaleVec(0.9646F, 1F, 0.9646F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.scaleVec(0.95F, 1F, 0.95F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.scaleVec(0.9646F, 1F, 0.9646F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.scaleVec(1F, 1F, 1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.scaleVec(1.0354F, 1F, 1.0354F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.scaleVec(1.05F, 1F, 1.05F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.scaleVec(1.0354F, 1F, 1.0354F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.scaleVec(1F, 1F, 1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.75F, KeyframeAnimations.scaleVec(0.9646F, 1F, 0.9646F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.scaleVec(0.95F, 1F, 0.95F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.25F, KeyframeAnimations.scaleVec(0.9646F, 1F, 0.9646F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.scaleVec(1F, 1F, 1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.75F, KeyframeAnimations.scaleVec(1.0354F, 1F, 1.0354F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.scaleVec(1.05F, 1F, 1.05F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("eye_l1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9F, KeyframeAnimations.degreeVec(0F, 14F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6F, KeyframeAnimations.degreeVec(0F, 14F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.2F, KeyframeAnimations.degreeVec(0F, -8F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.3F, KeyframeAnimations.degreeVec(0F, -8F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("eye_l2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(10F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.4F, KeyframeAnimations.degreeVec(-6F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("eye_r1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, -10F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.8F, KeyframeAnimations.degreeVec(0F, -10F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.6F, KeyframeAnimations.degreeVec(0F, 16F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.degreeVec(0F, 6F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("eye_r2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.4F, KeyframeAnimations.degreeVec(-8F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(8F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("claw_small_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.15F, KeyframeAnimations.degreeVec(-28F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.3F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.45F, KeyframeAnimations.degreeVec(-28F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.6F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.75F, KeyframeAnimations.degreeVec(-28F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.9F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("claw_small", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.2F, KeyframeAnimations.degreeVec(6F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.9F, KeyframeAnimations.degreeVec(6F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.2F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("claw_big_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(-12F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-10.2426F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(-6F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(-1.7574F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(-1.7574F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(-6F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.degreeVec(-10.2426F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(-12F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_l1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 2F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 0F, 1.4142F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 0F, -1.4142F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, 0F, -2F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0F, 0F, -1.4142F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.degreeVec(0F, 0F, 1.4142F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(0F, 0F, 2F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_l2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 1.5321F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 0F, 0.1743F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 0F, -1.2856F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 0F, -1.9924F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, 0F, -1.5321F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0F, 0F, -0.1743F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 0F, 1.2856F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.degreeVec(0F, 0F, 1.9924F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(0F, 0F, 1.5321F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_l3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0.3473F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 0F, -1.1472F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 0F, -1.9696F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 0F, -1.6383F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, 0F, -0.3473F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0F, 0F, 1.1472F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 0F, 1.9696F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.degreeVec(0F, 0F, 1.6383F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(0F, 0F, 0.3473F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_r1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 0F, 1.9319F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 0F, 1.7321F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 0F, 0.5176F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, 0F, -1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0F, 0F, -1.9319F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 0F, -1.7321F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.degreeVec(0F, 0F, -0.5176F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(0F, 0F, 1F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_r2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 1.8794F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 0F, 1.8126F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 0F, 0.684F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 0F, -0.8452F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, 0F, -1.8794F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0F, 0F, -1.8126F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 0F, -0.684F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.degreeVec(0F, 0F, 0.8452F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(0F, 0F, 1.8794F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_r3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 1.8794F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 0F, 0.8452F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 0F, -0.684F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 0F, -1.8126F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, 0F, -1.8794F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0F, 0F, -0.8452F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 0F, 0.684F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.degreeVec(0F, 0F, 1.8126F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(0F, 0F, 1.8794F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(4F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(2.8284F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(-2.8284F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(-4F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.degreeVec(-2.8284F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(2.8284F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(4F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(2.8284F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.75F, KeyframeAnimations.degreeVec(-2.8284F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(-4F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.25F, KeyframeAnimations.degreeVec(-2.8284F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.75F, KeyframeAnimations.degreeVec(2.8284F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(4F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .build();
    }

    private static AnimationDefinition walk() {
        return AnimationDefinition.Builder.withLength(1F).looping()
            .addAnimation("leg_l1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, -14F, 3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(0F, -9.8995F, 7.2426F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, 9F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 9.8995F, 7.2426F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 14F, 3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(0F, 9.8995F, -1.2426F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, -3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(0F, -9.8995F, -1.2426F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, -14F, 3F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_l1_lower", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(0F, 0F, -3.5355F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, -5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 0F, -3.5355F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(0F, 0F, 3.5355F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(0F, 0F, 3.5355F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_l2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 14F, 3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(0F, 9.8995F, -1.2426F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, -3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, -9.8995F, -1.2426F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, -14F, 3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(0F, -9.8995F, 7.2426F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 9F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(0F, 9.8995F, 7.2426F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 14F, 3F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_l2_lower", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(0F, 0F, 3.5355F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, 5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 0F, 3.5355F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(0F, 0F, -3.5355F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, -5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(0F, 0F, -3.5355F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_l3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, -14F, 3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(0F, -9.8995F, 7.2426F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, 9F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 9.8995F, 7.2426F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 14F, 3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(0F, 9.8995F, -1.2426F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, -3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(0F, -9.8995F, -1.2426F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, -14F, 3F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_l3_lower", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(0F, 0F, -3.5355F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, -5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 0F, -3.5355F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(0F, 0F, 3.5355F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(0F, 0F, 3.5355F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_r1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, -14F, -3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(0F, -9.8995F, 1.2426F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, 3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 9.8995F, 1.2426F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 14F, -3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(0F, 9.8995F, -7.2426F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, -9F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(0F, -9.8995F, -7.2426F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, -14F, -3F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_r1_lower", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(0F, 0F, -3.5355F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, -5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 0F, -3.5355F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(0F, 0F, 3.5355F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(0F, 0F, 3.5355F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_r2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 14F, -3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(0F, 9.8995F, -7.2426F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, -9F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, -9.8995F, -7.2426F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, -14F, -3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(0F, -9.8995F, 1.2426F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(0F, 9.8995F, 1.2426F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 14F, -3F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_r2_lower", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(0F, 0F, 3.5355F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, 5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 0F, 3.5355F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(0F, 0F, -3.5355F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, -5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(0F, 0F, -3.5355F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_r3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, -14F, -3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(0F, -9.8995F, 1.2426F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, 3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 9.8995F, 1.2426F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 14F, -3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(0F, 9.8995F, -7.2426F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, -9F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(0F, -9.8995F, -7.2426F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, -14F, -3F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_r3_lower", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(0F, 0F, -3.5355F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, -5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 0F, -3.5355F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(0F, 0F, 3.5355F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(0F, 0F, 3.5355F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 2.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0625F, KeyframeAnimations.degreeVec(0F, 0F, 1.7678F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1875F, KeyframeAnimations.degreeVec(0F, 0F, -1.7678F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, -2.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3125F, KeyframeAnimations.degreeVec(0F, 0F, -1.7678F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4375F, KeyframeAnimations.degreeVec(0F, 0F, 1.7678F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 0F, 2.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5625F, KeyframeAnimations.degreeVec(0F, 0F, 1.7678F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6875F, KeyframeAnimations.degreeVec(0F, 0F, -1.7678F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, -2.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.8125F, KeyframeAnimations.degreeVec(0F, 0F, -1.7678F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9375F, KeyframeAnimations.degreeVec(0F, 0F, 1.7678F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 0F, 2.5F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0F, KeyframeAnimations.posVec(0F, -0.5F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0625F, KeyframeAnimations.posVec(0F, -0.3536F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1875F, KeyframeAnimations.posVec(0F, 0.3536F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.posVec(0F, 0.5F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3125F, KeyframeAnimations.posVec(0F, 0.3536F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4375F, KeyframeAnimations.posVec(0F, -0.3536F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0F, -0.5F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5625F, KeyframeAnimations.posVec(0F, -0.3536F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6875F, KeyframeAnimations.posVec(0F, 0.3536F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.posVec(0F, 0.5F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.8125F, KeyframeAnimations.posVec(0F, 0.3536F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9375F, KeyframeAnimations.posVec(0F, -0.3536F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.posVec(0F, -0.5F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("hull", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(1.2F, 0F, -1.2856F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0625F, KeyframeAnimations.degreeVec(1.1087F, 0F, 0.1743F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(0.8485F, 0F, 1.5321F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1875F, KeyframeAnimations.degreeVec(0.4592F, 0F, 1.9924F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, 1.2856F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3125F, KeyframeAnimations.degreeVec(-0.4592F, 0F, -0.1743F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(-0.8485F, 0F, -1.5321F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4375F, KeyframeAnimations.degreeVec(-1.1087F, 0F, -1.9924F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-1.2F, 0F, -1.2856F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5625F, KeyframeAnimations.degreeVec(-1.1087F, 0F, 0.1743F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(-0.8485F, 0F, 1.5321F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6875F, KeyframeAnimations.degreeVec(-0.4592F, 0F, 1.9924F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 1.2856F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.8125F, KeyframeAnimations.degreeVec(0.4592F, 0F, -0.1743F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(0.8485F, 0F, -1.5321F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9375F, KeyframeAnimations.degreeVec(1.1087F, 0F, -1.9924F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(1.2F, 0F, -1.2856F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("eye_l1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 3.4641F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(0F, 1.0353F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, -2F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, -3.8637F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, -3.4641F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(0F, -1.0353F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 2F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(0F, 3.8637F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 3.4641F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("eye_r1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, -1.3681F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(0F, 1.6905F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 3.7588F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 3.6252F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 1.3681F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(0F, -1.6905F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, -3.7588F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(0F, -3.6252F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, -1.3681F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .build();
    }

    private static AnimationDefinition board() {
        return AnimationDefinition.Builder.withLength(1.2F)
            .addAnimation("hull", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(6F, 0F, 8F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.55F, KeyframeAnimations.degreeVec(0F, 0F, -70F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.85F, KeyframeAnimations.degreeVec(-3F, 0F, -165F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 0F, -186F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(0F, 0F, -180F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("hull", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.posVec(0F, 3F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.55F, KeyframeAnimations.posVec(-4F, 8F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.85F, KeyframeAnimations.posVec(-2F, 3F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.posVec(0F, -3.8F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.2F, KeyframeAnimations.posVec(0F, -3F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.posVec(0F, -1F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.55F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9F, KeyframeAnimations.posVec(0F, -6.6F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.2F, KeyframeAnimations.posVec(0F, -6F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(-8F, 0F, 4F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.55F, KeyframeAnimations.degreeVec(-4F, 0F, -10F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("claw_big_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3F, KeyframeAnimations.degreeVec(-30F, 0F, -25F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(-55F, 0F, -30F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.95F, KeyframeAnimations.degreeVec(-10F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(-12F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("claw_small_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3F, KeyframeAnimations.degreeVec(-25F, 0F, 20F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(-15F, 0F, 10F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(-12F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("claw_big_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-30F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.95F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("eye_l1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(30F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("eye_r1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.65F, KeyframeAnimations.degreeVec(30F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.05F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_l1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, -8F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(0F, 0F, 6F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(0F, 0F, 14F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_l1_lower", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(0F, 0F, 22F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_l2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, -8F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(0F, 0F, 6F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(0F, 0F, 14F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_l2_lower", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(0F, 0F, 22F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_l3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, -8F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(0F, 0F, 6F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(0F, 0F, 14F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_l3_lower", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(0F, 0F, 22F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_r1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, 8F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(0F, 0F, -6F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(0F, 0F, -14F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_r1_lower", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(0F, 0F, -22F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_r2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, 8F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(0F, 0F, -6F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(0F, 0F, -14F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_r2_lower", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(0F, 0F, -22F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_r3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, 8F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(0F, 0F, -6F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(0F, 0F, -14F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_r3_lower", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(0F, 0F, -22F), AnimationChannel.Interpolations.CATMULLROM)))
            .build();
    }

    private static AnimationDefinition ferry() {
        return AnimationDefinition.Builder.withLength(3F).looping()
            .addAnimation("hull", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, -178F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(-0.7071F, 0F, -178.5858F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(-1F, 0F, -180F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(-0.7071F, 0F, -181.4142F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 0F, -182F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(0.7071F, 0F, -181.4142F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(1F, 0F, -180F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.degreeVec(0.7071F, 0F, -178.5858F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 0F, -178F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("hull", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0F, KeyframeAnimations.posVec(0F, -3.4F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1875F, KeyframeAnimations.posVec(0F, -3.2828F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.posVec(0F, -3F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5625F, KeyframeAnimations.posVec(0F, -2.7172F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.posVec(0F, -2.6F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9375F, KeyframeAnimations.posVec(0F, -2.7172F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.posVec(0F, -3F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.3125F, KeyframeAnimations.posVec(0F, -3.2828F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.posVec(0F, -3.4F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6875F, KeyframeAnimations.posVec(0F, -3.2828F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.posVec(0F, -3F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0625F, KeyframeAnimations.posVec(0F, -2.7172F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.posVec(0F, -2.6F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.4375F, KeyframeAnimations.posVec(0F, -2.7172F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.posVec(0F, -3F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.8125F, KeyframeAnimations.posVec(0F, -3.2828F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.posVec(0F, -3.4F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0F, KeyframeAnimations.posVec(0F, -6.433F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1875F, KeyframeAnimations.posVec(0F, -6.1294F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.posVec(0F, -5.75F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5625F, KeyframeAnimations.posVec(0F, -5.517F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.posVec(0F, -5.567F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9375F, KeyframeAnimations.posVec(0F, -5.8706F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.posVec(0F, -6.25F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.3125F, KeyframeAnimations.posVec(0F, -6.483F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.posVec(0F, -6.433F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6875F, KeyframeAnimations.posVec(0F, -6.1294F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.posVec(0F, -5.75F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0625F, KeyframeAnimations.posVec(0F, -5.517F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.posVec(0F, -5.567F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.4375F, KeyframeAnimations.posVec(0F, -5.8706F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.posVec(0F, -6.25F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.8125F, KeyframeAnimations.posVec(0F, -6.483F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.posVec(0F, -6.433F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("claw_big_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(-12F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(-12F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("claw_small_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(-12F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(-12F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_l1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 11F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1875F, KeyframeAnimations.degreeVec(0F, -5.694F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, -19.0526F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5625F, KeyframeAnimations.degreeVec(0F, -21.2504F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, -11F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9375F, KeyframeAnimations.degreeVec(0F, 5.694F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(0F, 19.0526F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.3125F, KeyframeAnimations.degreeVec(0F, 21.2504F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 11F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6875F, KeyframeAnimations.degreeVec(0F, -5.694F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(0F, -19.0526F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0625F, KeyframeAnimations.degreeVec(0F, -21.2504F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(0F, -11F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.4375F, KeyframeAnimations.degreeVec(0F, 5.694F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.degreeVec(0F, 19.0526F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.8125F, KeyframeAnimations.degreeVec(0F, 21.2504F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 11F, 14F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_l1_lower", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 11.6077F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1875F, KeyframeAnimations.degreeVec(0F, 0F, 10.4089F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 0F, 16F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5625F, KeyframeAnimations.degreeVec(0F, 0F, 25.1058F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 32.3923F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9375F, KeyframeAnimations.degreeVec(0F, 0F, 33.5911F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(0F, 0F, 28F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.3125F, KeyframeAnimations.degreeVec(0F, 0F, 18.8942F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 0F, 11.6077F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6875F, KeyframeAnimations.degreeVec(0F, 0F, 10.4089F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(0F, 0F, 16F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0625F, KeyframeAnimations.degreeVec(0F, 0F, 25.1058F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(0F, 0F, 32.3923F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.4375F, KeyframeAnimations.degreeVec(0F, 0F, 33.5911F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.degreeVec(0F, 0F, 28F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.8125F, KeyframeAnimations.degreeVec(0F, 0F, 18.8942F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 0F, 11.6077F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_l2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, -11F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1875F, KeyframeAnimations.degreeVec(0F, -21.2504F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, -19.0526F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5625F, KeyframeAnimations.degreeVec(0F, -5.694F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 11F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9375F, KeyframeAnimations.degreeVec(0F, 21.2504F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(0F, 19.0526F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.3125F, KeyframeAnimations.degreeVec(0F, 5.694F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, -11F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6875F, KeyframeAnimations.degreeVec(0F, -21.2504F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(0F, -19.0526F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0625F, KeyframeAnimations.degreeVec(0F, -5.694F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(0F, 11F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.4375F, KeyframeAnimations.degreeVec(0F, 21.2504F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.degreeVec(0F, 19.0526F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.8125F, KeyframeAnimations.degreeVec(0F, 5.694F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, -11F, 14F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_l2_lower", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 11.6077F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1875F, KeyframeAnimations.degreeVec(0F, 0F, 18.8942F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 0F, 28F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5625F, KeyframeAnimations.degreeVec(0F, 0F, 33.5911F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 32.3923F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9375F, KeyframeAnimations.degreeVec(0F, 0F, 25.1058F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(0F, 0F, 16F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.3125F, KeyframeAnimations.degreeVec(0F, 0F, 10.4089F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 0F, 11.6077F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6875F, KeyframeAnimations.degreeVec(0F, 0F, 18.8942F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(0F, 0F, 28F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0625F, KeyframeAnimations.degreeVec(0F, 0F, 33.5911F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(0F, 0F, 32.3923F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.4375F, KeyframeAnimations.degreeVec(0F, 0F, 25.1058F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.degreeVec(0F, 0F, 16F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.8125F, KeyframeAnimations.degreeVec(0F, 0F, 10.4089F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 0F, 11.6077F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_l3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, -22F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1875F, KeyframeAnimations.degreeVec(0F, -15.5563F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 0F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5625F, KeyframeAnimations.degreeVec(0F, 15.5563F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 22F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9375F, KeyframeAnimations.degreeVec(0F, 15.5563F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(0F, 0F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.3125F, KeyframeAnimations.degreeVec(0F, -15.5563F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, -22F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6875F, KeyframeAnimations.degreeVec(0F, -15.5563F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(0F, 0F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0625F, KeyframeAnimations.degreeVec(0F, 15.5563F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(0F, 22F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.4375F, KeyframeAnimations.degreeVec(0F, 15.5563F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.degreeVec(0F, 0F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.8125F, KeyframeAnimations.degreeVec(0F, -15.5563F, 14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, -22F, 14F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_l3_lower", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 22F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1875F, KeyframeAnimations.degreeVec(0F, 0F, 30.4853F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 0F, 34F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5625F, KeyframeAnimations.degreeVec(0F, 0F, 30.4853F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 22F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9375F, KeyframeAnimations.degreeVec(0F, 0F, 13.5147F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(0F, 0F, 10F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.3125F, KeyframeAnimations.degreeVec(0F, 0F, 13.5147F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 0F, 22F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6875F, KeyframeAnimations.degreeVec(0F, 0F, 30.4853F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(0F, 0F, 34F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0625F, KeyframeAnimations.degreeVec(0F, 0F, 30.4853F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(0F, 0F, 22F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.4375F, KeyframeAnimations.degreeVec(0F, 0F, 13.5147F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.degreeVec(0F, 0F, 10F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.8125F, KeyframeAnimations.degreeVec(0F, 0F, 13.5147F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 0F, 22F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_r1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, -11F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1875F, KeyframeAnimations.degreeVec(0F, 5.694F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 19.0526F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5625F, KeyframeAnimations.degreeVec(0F, 21.2504F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 11F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9375F, KeyframeAnimations.degreeVec(0F, -5.694F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(0F, -19.0526F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.3125F, KeyframeAnimations.degreeVec(0F, -21.2504F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, -11F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6875F, KeyframeAnimations.degreeVec(0F, 5.694F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(0F, 19.0526F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0625F, KeyframeAnimations.degreeVec(0F, 21.2504F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(0F, 11F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.4375F, KeyframeAnimations.degreeVec(0F, -5.694F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.degreeVec(0F, -19.0526F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.8125F, KeyframeAnimations.degreeVec(0F, -21.2504F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, -11F, -14F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_r1_lower", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, -11.6077F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1875F, KeyframeAnimations.degreeVec(0F, 0F, -10.4089F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 0F, -16F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5625F, KeyframeAnimations.degreeVec(0F, 0F, -25.1058F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, -32.3923F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9375F, KeyframeAnimations.degreeVec(0F, 0F, -33.5911F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(0F, 0F, -28F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.3125F, KeyframeAnimations.degreeVec(0F, 0F, -18.8942F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 0F, -11.6077F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6875F, KeyframeAnimations.degreeVec(0F, 0F, -10.4089F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(0F, 0F, -16F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0625F, KeyframeAnimations.degreeVec(0F, 0F, -25.1058F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(0F, 0F, -32.3923F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.4375F, KeyframeAnimations.degreeVec(0F, 0F, -33.5911F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.degreeVec(0F, 0F, -28F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.8125F, KeyframeAnimations.degreeVec(0F, 0F, -18.8942F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 0F, -11.6077F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_r2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 11F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1875F, KeyframeAnimations.degreeVec(0F, 21.2504F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 19.0526F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5625F, KeyframeAnimations.degreeVec(0F, 5.694F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, -11F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9375F, KeyframeAnimations.degreeVec(0F, -21.2504F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(0F, -19.0526F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.3125F, KeyframeAnimations.degreeVec(0F, -5.694F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 11F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6875F, KeyframeAnimations.degreeVec(0F, 21.2504F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(0F, 19.0526F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0625F, KeyframeAnimations.degreeVec(0F, 5.694F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(0F, -11F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.4375F, KeyframeAnimations.degreeVec(0F, -21.2504F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.degreeVec(0F, -19.0526F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.8125F, KeyframeAnimations.degreeVec(0F, -5.694F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 11F, -14F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_r2_lower", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, -11.6077F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1875F, KeyframeAnimations.degreeVec(0F, 0F, -18.8942F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 0F, -28F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5625F, KeyframeAnimations.degreeVec(0F, 0F, -33.5911F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, -32.3923F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9375F, KeyframeAnimations.degreeVec(0F, 0F, -25.1058F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(0F, 0F, -16F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.3125F, KeyframeAnimations.degreeVec(0F, 0F, -10.4089F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 0F, -11.6077F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6875F, KeyframeAnimations.degreeVec(0F, 0F, -18.8942F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(0F, 0F, -28F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0625F, KeyframeAnimations.degreeVec(0F, 0F, -33.5911F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(0F, 0F, -32.3923F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.4375F, KeyframeAnimations.degreeVec(0F, 0F, -25.1058F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.degreeVec(0F, 0F, -16F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.8125F, KeyframeAnimations.degreeVec(0F, 0F, -10.4089F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 0F, -11.6077F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_r3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 22F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1875F, KeyframeAnimations.degreeVec(0F, 15.5563F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 0F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5625F, KeyframeAnimations.degreeVec(0F, -15.5563F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, -22F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9375F, KeyframeAnimations.degreeVec(0F, -15.5563F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(0F, 0F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.3125F, KeyframeAnimations.degreeVec(0F, 15.5563F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 22F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6875F, KeyframeAnimations.degreeVec(0F, 15.5563F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(0F, 0F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0625F, KeyframeAnimations.degreeVec(0F, -15.5563F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(0F, -22F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.4375F, KeyframeAnimations.degreeVec(0F, -15.5563F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.degreeVec(0F, 0F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.8125F, KeyframeAnimations.degreeVec(0F, 15.5563F, -14F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 22F, -14F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_r3_lower", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, -22F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1875F, KeyframeAnimations.degreeVec(0F, 0F, -30.4853F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 0F, -34F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5625F, KeyframeAnimations.degreeVec(0F, 0F, -30.4853F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, -22F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9375F, KeyframeAnimations.degreeVec(0F, 0F, -13.5147F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(0F, 0F, -10F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.3125F, KeyframeAnimations.degreeVec(0F, 0F, -13.5147F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 0F, -22F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6875F, KeyframeAnimations.degreeVec(0F, 0F, -30.4853F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(0F, 0F, -34F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0625F, KeyframeAnimations.degreeVec(0F, 0F, -30.4853F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(0F, 0F, -22F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.4375F, KeyframeAnimations.degreeVec(0F, 0F, -13.5147F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.degreeVec(0F, 0F, -10F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.8125F, KeyframeAnimations.degreeVec(0F, 0F, -13.5147F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 0F, -22F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("eye_l1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 8F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 5.6569F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(0F, -5.6569F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, -8F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(0F, -5.6569F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.degreeVec(0F, 5.6569F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 8F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("eye_r1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 5F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 9.6593F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 8.6603F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(0F, 2.5882F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, -5F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(0F, -9.6593F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(0F, -8.6603F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.degreeVec(0F, -2.5882F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 5F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .build();
    }

    private static AnimationDefinition bare() {
        return AnimationDefinition.Builder.withLength(4F).looping()
            .addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0F, KeyframeAnimations.posVec(0F, -1.8F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0F, -1.7121F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.posVec(0F, -1.5F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.posVec(0F, -1.2879F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.posVec(0F, -1.2F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.posVec(0F, -1.2879F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.posVec(0F, -1.5F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.posVec(0F, -1.7121F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.posVec(0F, -1.8F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("claw_big_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(-35F, 0F, 10F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(-35F, 0F, 10F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("claw_small_arm", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(-30F, 0F, -10F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(-30F, 0F, -10F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("claw_big_finger", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(-20F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-17.0711F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(-10F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(-2.9289F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(-2.9289F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(-10F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.degreeVec(-17.0711F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(-20F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("abdomen", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(6F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(4.2426F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(-4.2426F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(-6F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(-4.2426F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.degreeVec(4.2426F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(6F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("abdomen_tip", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(-7.6604F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-0.8716F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(6.4279F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(9.9619F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(7.6604F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0.8716F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(-6.4279F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.degreeVec(-9.9619F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(-7.6604F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("lily", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 0F, -2.1213F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 0F, -3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 0F, -2.1213F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0F, 0F, 2.1213F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 0F, 3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.degreeVec(0F, 0F, 2.1213F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("eye_l1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(0F, 22F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, 22F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.8F, KeyframeAnimations.degreeVec(0F, -6F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("eye_r1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.8F, KeyframeAnimations.degreeVec(0F, -18F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.4F, KeyframeAnimations.degreeVec(0F, -18F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.2F, KeyframeAnimations.degreeVec(0F, 10F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_l1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, -2.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 0F, -3.2322F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 0F, -5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 0F, -6.7678F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, 0F, -7.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0F, 0F, -6.7678F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 0F, -5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.degreeVec(0F, 0F, -3.2322F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(0F, 0F, -2.5F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_l2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, -3.393F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 0F, -5.2179F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 0F, -6.9151F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 0F, -7.4905F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, 0F, -6.607F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0F, 0F, -4.7821F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 0F, -3.0849F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.degreeVec(0F, 0F, -2.5095F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(0F, 0F, -3.393F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_l3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, -5.4341F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 0F, -7.0479F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 0F, -7.462F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 0F, -6.4339F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, 0F, -4.5659F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0F, 0F, -2.9521F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 0F, -2.538F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.degreeVec(0F, 0F, -3.5661F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(0F, 0F, -5.4341F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_r1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 7.1651F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 0F, 7.4148F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 0F, 6.25F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 0F, 4.353F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, 0F, 2.8349F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0F, 0F, 2.5852F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 0F, 3.75F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.degreeVec(0F, 0F, 5.647F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(0F, 0F, 7.1651F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_r2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 7.3492F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 0F, 6.0565F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 0F, 4.1449F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 0F, 2.7342F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, 0F, 2.6508F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0F, 0F, 3.9435F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 0F, 5.8551F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.degreeVec(0F, 0F, 7.2658F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(0F, 0F, 7.3492F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_r3", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 5.8551F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 0F, 3.9435F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 0F, 2.6508F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 0F, 2.7342F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, 0F, 4.1449F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0F, 0F, 6.0565F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 0F, 7.3492F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.degreeVec(0F, 0F, 7.2658F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(0F, 0F, 5.8551F), AnimationChannel.Interpolations.CATMULLROM)))
            .build();
    }

    private PuntRig() {
    }
}

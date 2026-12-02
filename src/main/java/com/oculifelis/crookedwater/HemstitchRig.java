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

/** Box layer and keyframe clips for the mob. Written by art/models/hemstitch.bbmodel (art/tools/hemstitch.py) from the same spec that paints the texture. Edit the spec, not this file. */
final class HemstitchRig {
    static LayerDefinition create() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot().addOrReplaceChild("root", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition p_root = root.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0F, 24F, 0F));
        PartDefinition p_body = p_root.addOrReplaceChild("body", CubeListBuilder.create()
            .texOffs(0, 14).addBox(-4F, -1.5F, -4.5F, 8F, 3F, 8F, new CubeDeformation(0F))
            .texOffs(61, 14).addBox(-5F, -2.5F, -5.5F, 10F, 1F, 8F, new CubeDeformation(0F))
            .texOffs(98, 14).addBox(-3F, 1.5F, -3.5F, 6F, 1F, 6F, new CubeDeformation(0F)), PartPose.offset(0F, -2.5F, 0F));
        PartDefinition p_head = p_body.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(0, 26).addBox(-2.5F, -1.5F, -3F, 5F, 3F, 3F, new CubeDeformation(0F))
            .texOffs(102, 26).addBox(-3.5F, -2F, -2.5F, 7F, 2F, 2F, new CubeDeformation(0F))
            .texOffs(58, 33).addBox(-0.5F, 0F, -5F, 1F, 1F, 2F, new CubeDeformation(0F)), PartPose.offset(0F, 0F, -5F));
        PartDefinition p_abdomen = p_body.addOrReplaceChild("abdomen", CubeListBuilder.create()
            .texOffs(92, 0).addBox(-4.5F, -1F, 0F, 9F, 3F, 9F, new CubeDeformation(0F))
            .texOffs(73, 26).addBox(-3F, -0.5F, 9F, 6F, 2F, 3F, new CubeDeformation(0F)), PartPose.offset(0F, 0F, 3.5F));
        PartDefinition p_leaf_l = p_body.addOrReplaceChild("leaf_l", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-6F, 0F, 0F, 6F, 1F, 12F, new CubeDeformation(0F))
            .texOffs(0, 33).addBox(-5F, 0.2F, 12F, 4F, 1F, 3F, new CubeDeformation(0F))
            .texOffs(40, 33).addBox(-4F, 0.4F, 15F, 2F, 1F, 2F, new CubeDeformation(0F)), PartPose.offsetAndRotation(-0.5F, -2.2F, -2F, 0.05F, 0.08F, -0.12F));
        PartDefinition p_leaf_r = p_body.addOrReplaceChild("leaf_r", CubeListBuilder.create()
            .texOffs(37, 0).addBox(0F, 0F, 0F, 6F, 1F, 12F, new CubeDeformation(0F))
            .texOffs(15, 33).addBox(1F, 0.2F, 12F, 4F, 1F, 3F, new CubeDeformation(0F))
            .texOffs(49, 33).addBox(2F, 0.4F, 15F, 2F, 1F, 2F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0.5F, -2.2F, -2F, 0.05F, -0.08F, 0.12F));
        PartDefinition p_fore_l = p_body.addOrReplaceChild("fore_l", CubeListBuilder.create()
            .texOffs(43, 14).addBox(-1F, 0F, -1F, 2F, 8F, 2F, new CubeDeformation(0F))
            .texOffs(17, 26).addBox(-1.5F, 6.5F, -1.5F, 3F, 3F, 3F, new CubeDeformation(0F)), PartPose.offsetAndRotation(-3.5F, -0.5F, -3.5F, -3.0212F, -0.0555F, -1.1409F));
        PartDefinition p_fore_l_tibia = p_fore_l.addOrReplaceChild("fore_l_tibia", CubeListBuilder.create()
            .texOffs(74, 0).addBox(-1F, 0F, -1F, 2F, 11F, 2F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, 8.3367F, 0F, 0.059F, -0.1493F, -0.9133F));
        PartDefinition p_fore_l_needle = p_fore_l_tibia.addOrReplaceChild("fore_l_needle", CubeListBuilder.create()
            .texOffs(33, 14).addBox(-0.5F, 0F, -0.5F, 1F, 10F, 1F, new CubeDeformation(0F))
            .texOffs(30, 33).addBox(0F, 0F, -0.5F, 1F, 3F, 1F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, 11.3248F, 0F, -0.0405F, 0.004F, -0.1231F));
        PartDefinition p_fore_r = p_body.addOrReplaceChild("fore_r", CubeListBuilder.create()
            .texOffs(52, 14).addBox(-1F, 0F, -1F, 2F, 8F, 2F, new CubeDeformation(0F))
            .texOffs(30, 26).addBox(-1.5F, 6.5F, -1.5F, 3F, 3F, 3F, new CubeDeformation(0F)), PartPose.offsetAndRotation(3.5F, -0.5F, -3.5F, -3.0212F, 0.0555F, 1.1409F));
        PartDefinition p_fore_r_tibia = p_fore_r.addOrReplaceChild("fore_r_tibia", CubeListBuilder.create()
            .texOffs(83, 0).addBox(-1F, 0F, -1F, 2F, 11F, 2F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, 8.3367F, 0F, 0.059F, 0.1493F, 0.9133F));
        PartDefinition p_fore_r_needle = p_fore_r_tibia.addOrReplaceChild("fore_r_needle", CubeListBuilder.create()
            .texOffs(38, 14).addBox(-0.5F, 0F, -0.5F, 1F, 10F, 1F, new CubeDeformation(0F))
            .texOffs(35, 33).addBox(-1F, 0F, -0.5F, 1F, 3F, 1F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, 11.3248F, 0F, -0.0405F, -0.004F, 0.1231F));
        PartDefinition p_leg_l1 = p_body.addOrReplaceChild("leg_l1", CubeListBuilder.create()
            .texOffs(43, 26).addBox(-0.5F, 0F, -0.5F, 1F, 5F, 1F, new CubeDeformation(0F)), PartPose.offsetAndRotation(-4F, 0.5F, 0.5F, -2.9309F, -0.0589F, -1.3022F));
        PartDefinition p_leg_l1_lower = p_leg_l1.addOrReplaceChild("leg_l1_lower", CubeListBuilder.create()
            .texOffs(92, 26).addBox(-0.5F, 0F, -0.5F, 1F, 4F, 1F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, 4.7896F, 0F, 0.1028F, -0.1252F, 1.1548F));
        PartDefinition p_leg_l2 = p_body.addOrReplaceChild("leg_l2", CubeListBuilder.create()
            .texOffs(48, 26).addBox(-0.5F, 0F, -0.5F, 1F, 5F, 1F, new CubeDeformation(0F)), PartPose.offsetAndRotation(-4F, 0.5F, 3.5F, 2.6907F, 0.1121F, -1.3437F));
        PartDefinition p_leg_l2_lower = p_leg_l2.addOrReplaceChild("leg_l2_lower", CubeListBuilder.create()
            .texOffs(53, 26).addBox(-0.5F, 0F, -0.5F, 1F, 5F, 1F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, 5.1964F, 0F, -0.1944F, 0.1873F, 1.0104F));
        PartDefinition p_leg_r1 = p_body.addOrReplaceChild("leg_r1", CubeListBuilder.create()
            .texOffs(58, 26).addBox(-0.5F, 0F, -0.5F, 1F, 5F, 1F, new CubeDeformation(0F)), PartPose.offsetAndRotation(4F, 0.5F, 0.5F, -2.9309F, 0.0589F, 1.3022F));
        PartDefinition p_leg_r1_lower = p_leg_r1.addOrReplaceChild("leg_r1_lower", CubeListBuilder.create()
            .texOffs(97, 26).addBox(-0.5F, 0F, -0.5F, 1F, 4F, 1F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, 4.7896F, 0F, 0.1028F, 0.1252F, -1.1548F));
        PartDefinition p_leg_r2 = p_body.addOrReplaceChild("leg_r2", CubeListBuilder.create()
            .texOffs(63, 26).addBox(-0.5F, 0F, -0.5F, 1F, 5F, 1F, new CubeDeformation(0F)), PartPose.offsetAndRotation(4F, 0.5F, 3.5F, 2.6907F, -0.1121F, 1.3437F));
        PartDefinition p_leg_r2_lower = p_leg_r2.addOrReplaceChild("leg_r2_lower", CubeListBuilder.create()
            .texOffs(68, 26).addBox(-0.5F, 0F, -0.5F, 1F, 5F, 1F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, 5.1964F, 0F, -0.1944F, -0.1873F, -1.0104F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    static final AnimationDefinition IDLE = idle();
    static final AnimationDefinition WALK = walk();
    static final AnimationDefinition WINDUP = windup();
    static final AnimationDefinition STRIKE = strike();

    private static AnimationDefinition idle() {
        return AnimationDefinition.Builder.withLength(4F).looping()
            .addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0F, KeyframeAnimations.posVec(0F, -0.52F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0F, -0.3677F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.posVec(0F, 0.3677F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.posVec(0F, 0.52F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.posVec(0F, 0.3677F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.posVec(0F, -0.3677F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.posVec(0F, -0.52F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("abdomen", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(1.5321F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0.1743F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(-1.2856F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(-1.9924F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(-1.5321F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(-0.1743F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(1.2856F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.degreeVec(1.9924F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(1.5321F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leaf_l", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, -1.1491F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 0F, -0.1307F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 0F, 0.9642F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 0F, 1.4943F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, 0F, 1.1491F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0F, 0F, 0.1307F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 0F, -0.9642F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.degreeVec(0F, 0F, -1.4943F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(0F, 0F, -1.1491F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leaf_r", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 1.1491F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 0F, 0.1307F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 0F, -0.9642F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 0F, -1.4943F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, 0F, -1.1491F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0F, 0F, -0.1307F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 0F, 0.9642F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.degreeVec(0F, 0F, 1.4943F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(0F, 0F, 1.1491F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("fore_l_tibia", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-10F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9F, KeyframeAnimations.degreeVec(-12F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.3F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("fore_l_needle", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(18F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(22F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.4F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("fore_r_tibia", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.1F, KeyframeAnimations.degreeVec(-10F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(-12F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.9F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("fore_r_needle", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.7F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.2F, KeyframeAnimations.degreeVec(18F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.6F, KeyframeAnimations.degreeVec(22F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("fore_l", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(2.5F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(1.7678F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(-1.7678F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(-2.5F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(-1.7678F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.degreeVec(1.7678F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(2.5F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("fore_r", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(-1.9151F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-2.4905F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(-1.607F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0.2179F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(1.9151F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(2.4905F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(1.607F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.degreeVec(-0.2179F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(-1.9151F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, -2.1213F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, -3F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, -2.1213F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0F, 2.1213F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 3F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.degreeVec(0F, 2.1213F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .build();
    }

    private static AnimationDefinition walk() {
        return AnimationDefinition.Builder.withLength(1F).looping()
            .addAnimation("leg_l1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 21F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(0F, 14.8492F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, -14.8492F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, -21F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(0F, -14.8492F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(0F, 14.8492F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 21F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_l1_lower", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(0F, 0F, -1.6971F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, -2.4F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 0F, -1.6971F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(0F, 0F, 1.6971F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 2.4F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(0F, 0F, 1.6971F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_l2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, -21F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(0F, -14.8492F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 14.8492F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 21F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(0F, 14.8492F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(0F, -14.8492F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, -21F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_l2_lower", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(0F, 0F, 1.6971F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, 2.4F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 0F, 1.6971F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(0F, 0F, -1.6971F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, -2.4F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(0F, 0F, -1.6971F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_r1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 21F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(0F, 14.8492F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, -14.8492F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, -21F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(0F, -14.8492F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(0F, 14.8492F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 21F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_r1_lower", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(0F, 0F, -1.6971F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, -2.4F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 0F, -1.6971F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(0F, 0F, 1.6971F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 2.4F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(0F, 0F, 1.6971F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_r2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, -21F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(0F, -14.8492F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 14.8492F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 21F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(0F, 14.8492F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(0F, -14.8492F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, -21F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_r2_lower", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(0F, 0F, 1.6971F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, 2.4F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 0F, 1.6971F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(0F, 0F, -1.6971F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, -2.4F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(0F, 0F, -1.6971F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 2.3F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(0F, 1.6263F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, -1.6263F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, -2.3F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(0F, -1.6263F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(0F, 1.6263F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 2.3F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0F, KeyframeAnimations.posVec(0F, -0.4F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0625F, KeyframeAnimations.posVec(0F, -0.2828F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1875F, KeyframeAnimations.posVec(0F, 0.2828F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.posVec(0F, 0.4F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3125F, KeyframeAnimations.posVec(0F, 0.2828F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4375F, KeyframeAnimations.posVec(0F, -0.2828F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0F, -0.4F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5625F, KeyframeAnimations.posVec(0F, -0.2828F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6875F, KeyframeAnimations.posVec(0F, 0.2828F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.posVec(0F, 0.4F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.8125F, KeyframeAnimations.posVec(0F, 0.2828F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9375F, KeyframeAnimations.posVec(0F, -0.2828F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.posVec(0F, -0.4F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("fore_l", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(2.2F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(1.5556F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(-1.5556F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-2.2F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(-1.5556F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(1.5556F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(2.2F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("fore_r", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(-2.2F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(-1.5556F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(1.5556F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(2.2F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(1.5556F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(-1.5556F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(-2.2F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .build();
    }

    private static AnimationDefinition windup() {
        return AnimationDefinition.Builder.withLength(1F)
            .addAnimation("fore_l", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(4.2F, 0F, 4.9F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(6F, 0F, 7F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("fore_l_tibia", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(0.7F, 0F, -1.4F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(1F, 0F, -2F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("fore_l_needle", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(38.5F, 0F, -11.9F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(55F, 0F, -17F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("fore_r", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(4.2F, 0F, -4.9F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(6F, 0F, -7F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("fore_r_tibia", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(0.7F, 0F, 1.4F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(1F, 0F, 2F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("fore_r_needle", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(38.5F, 0F, 11.9F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(55F, 0F, 17F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.posVec(0F, -0.8F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(4F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .build();
    }

    private static AnimationDefinition strike() {
        return AnimationDefinition.Builder.withLength(3F)
            .addAnimation("fore_l", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(6F, 0F, 7F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1F, KeyframeAnimations.degreeVec(-19F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3F, KeyframeAnimations.degreeVec(-38F, 0F, -3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.8F, KeyframeAnimations.degreeVec(-130F, 0F, 51F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(-130F, 0F, 51F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("fore_l_tibia", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(1F, 0F, -2F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1F, KeyframeAnimations.degreeVec(-5F, 0F, -100F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3F, KeyframeAnimations.degreeVec(19F, 0F, -78F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.8F, KeyframeAnimations.degreeVec(-64F, 0F, -16F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(-64F, 0F, -16F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("fore_l_needle", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(55F, 0F, -17F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1F, KeyframeAnimations.degreeVec(55F, 0F, -55F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3F, KeyframeAnimations.degreeVec(55F, 0F, -55F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.8F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("fore_r", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(6F, 0F, -7F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1F, KeyframeAnimations.degreeVec(-19F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3F, KeyframeAnimations.degreeVec(-38F, 0F, 3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.8F, KeyframeAnimations.degreeVec(-130F, 0F, -51F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(-130F, 0F, -51F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("fore_r_tibia", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(1F, 0F, 2F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1F, KeyframeAnimations.degreeVec(-5F, 0F, 100F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3F, KeyframeAnimations.degreeVec(19F, 0F, 78F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.8F, KeyframeAnimations.degreeVec(-64F, 0F, 16F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(-64F, 0F, 16F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("fore_r_needle", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(55F, 0F, 17F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1F, KeyframeAnimations.degreeVec(55F, 0F, 55F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3F, KeyframeAnimations.degreeVec(55F, 0F, 55F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.8F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(4F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45F, KeyframeAnimations.degreeVec(0F, 0F, 70F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.65F, KeyframeAnimations.degreeVec(0F, 0F, 190F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.8F, KeyframeAnimations.degreeVec(0F, 0F, 180F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 0F, 180F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0F, KeyframeAnimations.posVec(0F, -0.8F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3F, KeyframeAnimations.posVec(0F, 1F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.55F, KeyframeAnimations.posVec(0F, 2.5F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.8F, KeyframeAnimations.posVec(0F, 1.5F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.posVec(0F, 1.5F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("abdomen", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(4F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(2.8284F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(-2.8284F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-4F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(-2.8284F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(2.8284F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(4F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(2.8284F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.375F, KeyframeAnimations.degreeVec(-2.8284F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(-4F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625F, KeyframeAnimations.degreeVec(-2.8284F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(2.8284F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(4F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.125F, KeyframeAnimations.degreeVec(2.8284F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.375F, KeyframeAnimations.degreeVec(-2.8284F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(-4F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.degreeVec(-2.8284F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.75F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.875F, KeyframeAnimations.degreeVec(2.8284F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(4F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_l1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(11.5702F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0625F, KeyframeAnimations.degreeVec(-1.5688F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(-13.7888F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1875F, KeyframeAnimations.degreeVec(-17.9315F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(-11.5702F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3125F, KeyframeAnimations.degreeVec(1.5688F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(13.7888F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4375F, KeyframeAnimations.degreeVec(17.9315F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(11.5702F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5625F, KeyframeAnimations.degreeVec(-1.5688F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(-13.7888F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6875F, KeyframeAnimations.degreeVec(-17.9315F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(-11.5702F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.8125F, KeyframeAnimations.degreeVec(1.5688F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(13.7888F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9375F, KeyframeAnimations.degreeVec(17.9315F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(11.5702F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0625F, KeyframeAnimations.degreeVec(-1.5688F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(-13.7888F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.1875F, KeyframeAnimations.degreeVec(-17.9315F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.degreeVec(-11.5702F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.3125F, KeyframeAnimations.degreeVec(1.5688F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.375F, KeyframeAnimations.degreeVec(13.7888F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.4375F, KeyframeAnimations.degreeVec(17.9315F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(11.5702F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5625F, KeyframeAnimations.degreeVec(-1.5688F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625F, KeyframeAnimations.degreeVec(-13.7888F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6875F, KeyframeAnimations.degreeVec(-17.9315F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(-11.5702F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.8125F, KeyframeAnimations.degreeVec(1.5688F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(13.7888F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.9375F, KeyframeAnimations.degreeVec(17.9315F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(11.5702F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0625F, KeyframeAnimations.degreeVec(-1.5688F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.125F, KeyframeAnimations.degreeVec(-13.7888F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.1875F, KeyframeAnimations.degreeVec(-17.9315F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(-11.5702F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.3125F, KeyframeAnimations.degreeVec(1.5688F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.375F, KeyframeAnimations.degreeVec(13.7888F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.4375F, KeyframeAnimations.degreeVec(17.9315F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(11.5702F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5625F, KeyframeAnimations.degreeVec(-1.5688F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.degreeVec(-13.7888F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.6875F, KeyframeAnimations.degreeVec(-17.9315F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.75F, KeyframeAnimations.degreeVec(-11.5702F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.8125F, KeyframeAnimations.degreeVec(1.5688F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.875F, KeyframeAnimations.degreeVec(13.7888F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.9375F, KeyframeAnimations.degreeVec(17.9315F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(11.5702F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_l2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(-3.1257F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0625F, KeyframeAnimations.degreeVec(-14.7447F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(-17.7265F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1875F, KeyframeAnimations.degreeVec(-10.3244F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(3.1257F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3125F, KeyframeAnimations.degreeVec(14.7447F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(17.7265F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4375F, KeyframeAnimations.degreeVec(10.3244F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-3.1257F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5625F, KeyframeAnimations.degreeVec(-14.7447F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(-17.7265F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6875F, KeyframeAnimations.degreeVec(-10.3244F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(3.1257F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.8125F, KeyframeAnimations.degreeVec(14.7447F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(17.7265F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9375F, KeyframeAnimations.degreeVec(10.3244F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(-3.1257F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0625F, KeyframeAnimations.degreeVec(-14.7447F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(-17.7265F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.1875F, KeyframeAnimations.degreeVec(-10.3244F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.degreeVec(3.1257F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.3125F, KeyframeAnimations.degreeVec(14.7447F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.375F, KeyframeAnimations.degreeVec(17.7265F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.4375F, KeyframeAnimations.degreeVec(10.3244F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(-3.1257F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5625F, KeyframeAnimations.degreeVec(-14.7447F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625F, KeyframeAnimations.degreeVec(-17.7265F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6875F, KeyframeAnimations.degreeVec(-10.3244F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(3.1257F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.8125F, KeyframeAnimations.degreeVec(14.7447F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(17.7265F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.9375F, KeyframeAnimations.degreeVec(10.3244F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(-3.1257F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0625F, KeyframeAnimations.degreeVec(-14.7447F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.125F, KeyframeAnimations.degreeVec(-17.7265F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.1875F, KeyframeAnimations.degreeVec(-10.3244F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(3.1257F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.3125F, KeyframeAnimations.degreeVec(14.7447F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.375F, KeyframeAnimations.degreeVec(17.7265F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.4375F, KeyframeAnimations.degreeVec(10.3244F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(-3.1257F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5625F, KeyframeAnimations.degreeVec(-14.7447F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.degreeVec(-17.7265F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.6875F, KeyframeAnimations.degreeVec(-10.3244F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.75F, KeyframeAnimations.degreeVec(3.1257F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.8125F, KeyframeAnimations.degreeVec(14.7447F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.875F, KeyframeAnimations.degreeVec(17.7265F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.9375F, KeyframeAnimations.degreeVec(10.3244F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(-3.1257F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_r1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(-13.7888F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0625F, KeyframeAnimations.degreeVec(-17.9315F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(-11.5702F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1875F, KeyframeAnimations.degreeVec(1.5688F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(13.7888F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3125F, KeyframeAnimations.degreeVec(17.9315F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(11.5702F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4375F, KeyframeAnimations.degreeVec(-1.5688F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-13.7888F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5625F, KeyframeAnimations.degreeVec(-17.9315F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(-11.5702F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6875F, KeyframeAnimations.degreeVec(1.5688F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(13.7888F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.8125F, KeyframeAnimations.degreeVec(17.9315F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(11.5702F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9375F, KeyframeAnimations.degreeVec(-1.5688F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(-13.7888F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0625F, KeyframeAnimations.degreeVec(-17.9315F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(-11.5702F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.1875F, KeyframeAnimations.degreeVec(1.5688F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.degreeVec(13.7888F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.3125F, KeyframeAnimations.degreeVec(17.9315F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.375F, KeyframeAnimations.degreeVec(11.5702F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.4375F, KeyframeAnimations.degreeVec(-1.5688F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(-13.7888F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5625F, KeyframeAnimations.degreeVec(-17.9315F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625F, KeyframeAnimations.degreeVec(-11.5702F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6875F, KeyframeAnimations.degreeVec(1.5688F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(13.7888F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.8125F, KeyframeAnimations.degreeVec(17.9315F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(11.5702F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.9375F, KeyframeAnimations.degreeVec(-1.5688F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(-13.7888F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0625F, KeyframeAnimations.degreeVec(-17.9315F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.125F, KeyframeAnimations.degreeVec(-11.5702F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.1875F, KeyframeAnimations.degreeVec(1.5688F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(13.7888F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.3125F, KeyframeAnimations.degreeVec(17.9315F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.375F, KeyframeAnimations.degreeVec(11.5702F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.4375F, KeyframeAnimations.degreeVec(-1.5688F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(-13.7888F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5625F, KeyframeAnimations.degreeVec(-17.9315F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.degreeVec(-11.5702F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.6875F, KeyframeAnimations.degreeVec(1.5688F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.75F, KeyframeAnimations.degreeVec(13.7888F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.8125F, KeyframeAnimations.degreeVec(17.9315F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.875F, KeyframeAnimations.degreeVec(11.5702F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.9375F, KeyframeAnimations.degreeVec(-1.5688F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(-13.7888F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("leg_r2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(-17.7265F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0625F, KeyframeAnimations.degreeVec(-10.3244F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(3.1257F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1875F, KeyframeAnimations.degreeVec(14.7447F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(17.7265F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3125F, KeyframeAnimations.degreeVec(10.3244F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(-3.1257F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4375F, KeyframeAnimations.degreeVec(-14.7447F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-17.7265F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5625F, KeyframeAnimations.degreeVec(-10.3244F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(3.1257F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6875F, KeyframeAnimations.degreeVec(14.7447F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(17.7265F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.8125F, KeyframeAnimations.degreeVec(10.3244F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(-3.1257F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9375F, KeyframeAnimations.degreeVec(-14.7447F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(-17.7265F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.0625F, KeyframeAnimations.degreeVec(-10.3244F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(3.1257F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.1875F, KeyframeAnimations.degreeVec(14.7447F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.degreeVec(17.7265F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.3125F, KeyframeAnimations.degreeVec(10.3244F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.375F, KeyframeAnimations.degreeVec(-3.1257F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.4375F, KeyframeAnimations.degreeVec(-14.7447F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(-17.7265F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5625F, KeyframeAnimations.degreeVec(-10.3244F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625F, KeyframeAnimations.degreeVec(3.1257F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6875F, KeyframeAnimations.degreeVec(14.7447F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(17.7265F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.8125F, KeyframeAnimations.degreeVec(10.3244F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(-3.1257F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.9375F, KeyframeAnimations.degreeVec(-14.7447F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(-17.7265F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.0625F, KeyframeAnimations.degreeVec(-10.3244F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.125F, KeyframeAnimations.degreeVec(3.1257F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.1875F, KeyframeAnimations.degreeVec(14.7447F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(17.7265F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.3125F, KeyframeAnimations.degreeVec(10.3244F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.375F, KeyframeAnimations.degreeVec(-3.1257F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.4375F, KeyframeAnimations.degreeVec(-14.7447F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(-17.7265F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5625F, KeyframeAnimations.degreeVec(-10.3244F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.625F, KeyframeAnimations.degreeVec(3.1257F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.6875F, KeyframeAnimations.degreeVec(14.7447F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.75F, KeyframeAnimations.degreeVec(17.7265F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.8125F, KeyframeAnimations.degreeVec(10.3244F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.875F, KeyframeAnimations.degreeVec(-3.1257F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.9375F, KeyframeAnimations.degreeVec(-14.7447F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(-17.7265F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .build();
    }

    private HemstitchRig() {
    }
}

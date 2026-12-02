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

/** Box layer and keyframe clips for the mob. Written by art/models/kilnmouth.bbmodel (art/tools/kilnmouth.py) from the same spec that paints the texture. Edit the spec, not this file. */
final class KilnmouthRig {
    static LayerDefinition create() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot().addOrReplaceChild("root", CubeListBuilder.create(), PartPose.ZERO);
        PartDefinition p_root = root.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0F, 24F, 0F));
        PartDefinition p_body = p_root.addOrReplaceChild("body", CubeListBuilder.create()
            .texOffs(0, 0).addBox(-5F, -3.5F, -3F, 10F, 7F, 9F, new CubeDeformation(0F))
            .texOffs(57, 17).addBox(-4F, -4.5F, -2F, 8F, 1F, 7F, new CubeDeformation(0F))
            .texOffs(88, 17).addBox(-4F, 3.5F, -2F, 8F, 1F, 7F, new CubeDeformation(0F)), PartPose.offset(0F, -5F, 2F));
        PartDefinition p_chest = p_body.addOrReplaceChild("chest", CubeListBuilder.create()
            .texOffs(0, 17).addBox(-4.5F, -3F, -4F, 9F, 7F, 4F, new CubeDeformation(0F))
            .texOffs(78, 45).addBox(-3.5F, 3.5F, -3.5F, 7F, 1F, 3F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, -0.5F, -3F, -0.28F, 0F, 0F));
        PartDefinition p_head = p_chest.addOrReplaceChild("head", CubeListBuilder.create()
            .texOffs(81, 0).addBox(-5F, -2.5F, -6F, 10F, 4F, 7F, new CubeDeformation(0F))
            .texOffs(0, 38).addBox(-4F, -3.5F, -5F, 8F, 1F, 5F, new CubeDeformation(0F))
            .texOffs(99, 45).addBox(-3F, -1.5F, -7F, 6F, 3F, 1F, new CubeDeformation(0F)), PartPose.offset(0F, -0.9549F, -3.9164F));
        PartDefinition p_cheek_l = p_head.addOrReplaceChild("cheek_l", CubeListBuilder.create()
            .texOffs(27, 17).addBox(-1F, -2F, 0F, 1F, 4F, 6F, new CubeDeformation(0F)), PartPose.offsetAndRotation(-5F, 0.7569F, -0.8229F, 0F, -0.42F, 0.18F));
        PartDefinition p_eye_l = p_head.addOrReplaceChild("eye_l", CubeListBuilder.create()
            .texOffs(13, 51).addBox(-1F, -1.5F, -1F, 2F, 2F, 2F, new CubeDeformation(0F)), PartPose.offset(-3F, -3.1595F, 0.132F));
        PartDefinition p_cheek_r = p_head.addOrReplaceChild("cheek_r", CubeListBuilder.create()
            .texOffs(42, 17).addBox(0F, -2F, 0F, 1F, 4F, 6F, new CubeDeformation(0F)), PartPose.offsetAndRotation(5F, 0.7569F, -0.8229F, 0F, 0.42F, -0.18F));
        PartDefinition p_eye_r = p_head.addOrReplaceChild("eye_r", CubeListBuilder.create()
            .texOffs(22, 51).addBox(-1F, -1.5F, -1F, 2F, 2F, 2F, new CubeDeformation(0F)), PartPose.offset(3F, -3.1595F, 0.132F));
        PartDefinition p_teeth = p_head.addOrReplaceChild("teeth", CubeListBuilder.create()
            .texOffs(40, 51).addBox(-2.1F, 0F, -0.5F, 2F, 3F, 1F, new CubeDeformation(0F))
            .texOffs(47, 51).addBox(0.1F, 0F, -0.5F, 2F, 3F, 1F, new CubeDeformation(0F)), PartPose.offset(0F, 1.9114F, -1.2193F));
        PartDefinition p_jaw = p_head.addOrReplaceChild("jaw", CubeListBuilder.create()
            .texOffs(0, 29).addBox(-4.5F, 0F, -6F, 9F, 2F, 6F, new CubeDeformation(0F)), PartPose.offset(0F, 0.3362F, 4.2588F));
        PartDefinition p_throat = p_head.addOrReplaceChild("throat", CubeListBuilder.create()
            .texOffs(31, 29).addBox(-3.5F, -0.5F, -3F, 7F, 3F, 5F, new CubeDeformation(0F)), PartPose.offset(0F, 2.4686F, 2.2707F));
        PartDefinition p_hot = p_head.addOrReplaceChild("hot", CubeListBuilder.create()
            .texOffs(56, 29).addBox(-3.5F, -0.5F, -3F, 7F, 3F, 5F, new CubeDeformation(0.15F)), PartPose.offset(0F, 2.4686F, 2.2707F));
        PartDefinition p_arm_l = p_chest.addOrReplaceChild("arm_l", CubeListBuilder.create()
            .texOffs(99, 38).addBox(-1F, 0F, -1F, 2F, 4F, 2F, new CubeDeformation(0F)), PartPose.offsetAndRotation(-4F, 1.0332F, -1.7839F, -0.3905F, 0.0594F, 0.1432F));
        PartDefinition p_fore_l = p_arm_l.addOrReplaceChild("fore_l", CubeListBuilder.create()
            .texOffs(60, 45).addBox(-1F, 0F, -1F, 2F, 3F, 2F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, 3.2404F, 0F, -0.2525F, 0F, -0.1549F));
        PartDefinition p_paw_l = p_fore_l.addOrReplaceChild("paw_l", CubeListBuilder.create()
            .texOffs(114, 45).addBox(-1.5F, 0F, -2.5F, 3F, 1F, 3F, new CubeDeformation(0F))
            .texOffs(84, 51).addBox(-1.5F, 0F, -3.5F, 3F, 1F, 1F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, 2.5F, 0F, 0.9273F, 0F, 0F));
        PartDefinition p_arm_r = p_chest.addOrReplaceChild("arm_r", CubeListBuilder.create()
            .texOffs(108, 38).addBox(-1F, 0F, -1F, 2F, 4F, 2F, new CubeDeformation(0F)), PartPose.offsetAndRotation(4F, 1.0332F, -1.7839F, -0.3905F, -0.0594F, -0.1432F));
        PartDefinition p_fore_r = p_arm_r.addOrReplaceChild("fore_r", CubeListBuilder.create()
            .texOffs(69, 45).addBox(-1F, 0F, -1F, 2F, 3F, 2F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, 3.2404F, 0F, -0.2525F, 0F, 0.1549F));
        PartDefinition p_paw_r = p_fore_r.addOrReplaceChild("paw_r", CubeListBuilder.create()
            .texOffs(0, 51).addBox(-1.5F, 0F, -2.5F, 3F, 1F, 3F, new CubeDeformation(0F))
            .texOffs(93, 51).addBox(-1.5F, 0F, -3.5F, 3F, 1F, 1F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, 2.5F, 0F, 0.9273F, 0F, 0F));
        PartDefinition p_haunch_l = p_body.addOrReplaceChild("haunch_l", CubeListBuilder.create()
            .texOffs(39, 0).addBox(-1.5F, -3F, -4F, 3F, 5F, 7F, new CubeDeformation(0F)), PartPose.offsetAndRotation(-5F, 0.5F, 2.5F, 0.35F, 0F, 0F));
        PartDefinition p_foot_l = p_haunch_l.addOrReplaceChild("foot_l", CubeListBuilder.create()
            .texOffs(48, 38).addBox(-2F, 0F, -4F, 4F, 1F, 5F, new CubeDeformation(0F))
            .texOffs(34, 45).addBox(-1.5F, -1.5F, -1F, 3F, 2F, 3F, new CubeDeformation(0F))
            .texOffs(54, 51).addBox(-2.5F, 0F, -5.5F, 5F, 1F, 2F, new CubeDeformation(0F)), PartPose.offsetAndRotation(-0.5F, 2.2591F, -4.0183F, -0.35F, 0F, 0F));
        PartDefinition p_haunch_r = p_body.addOrReplaceChild("haunch_r", CubeListBuilder.create()
            .texOffs(60, 0).addBox(-1.5F, -3F, -4F, 3F, 5F, 7F, new CubeDeformation(0F)), PartPose.offsetAndRotation(5F, 0.5F, 2.5F, 0.35F, 0F, 0F));
        PartDefinition p_foot_r = p_haunch_r.addOrReplaceChild("foot_r", CubeListBuilder.create()
            .texOffs(67, 38).addBox(-2F, 0F, -4F, 4F, 1F, 5F, new CubeDeformation(0F))
            .texOffs(47, 45).addBox(-1.5F, -1.5F, -1F, 3F, 2F, 3F, new CubeDeformation(0F))
            .texOffs(69, 51).addBox(-2.5F, 0F, -5.5F, 5F, 1F, 2F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0.5F, 2.2591F, -4.0183F, -0.35F, 0F, 0F));
        PartDefinition p_tail = p_body.addOrReplaceChild("tail", CubeListBuilder.create()
            .texOffs(98, 29).addBox(-2F, 0F, -1F, 4F, 5F, 2F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, 1.5F, 5.5F, 1.1526F, 0F, 0F));
        PartDefinition p_tail_tip = p_tail.addOrReplaceChild("tail_tip", CubeListBuilder.create()
            .texOffs(31, 51).addBox(-1.5F, 0F, -0.5F, 3F, 3F, 1F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, 4.9244F, 0F, 0.1576F, 0F, 0F));
        PartDefinition p_cup0 = p_root.addOrReplaceChild("cup0", CubeListBuilder.create()
            .texOffs(86, 38).addBox(-1.5F, -3F, -1.5F, 3F, 3F, 3F, new CubeDeformation(0F)), PartPose.offset(-5F, 0F, -13.5F));
        PartDefinition p_cup0_rim = p_cup0.addOrReplaceChild("cup0_rim", CubeListBuilder.create()
            .texOffs(0, 45).addBox(-2F, -1F, -2F, 4F, 1F, 4F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, -3F, 0F, 0.12F, 0F, -0.16F));
        PartDefinition p_cup1 = p_root.addOrReplaceChild("cup1", CubeListBuilder.create()
            .texOffs(111, 29).addBox(-1.5F, -4F, -1.5F, 3F, 4F, 3F, new CubeDeformation(0F)), PartPose.offset(0F, 0F, -13.5F));
        PartDefinition p_cup1_rim = p_cup1.addOrReplaceChild("cup1_rim", CubeListBuilder.create()
            .texOffs(17, 45).addBox(-2F, -1F, -2F, 4F, 1F, 4F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, -4F, 0F, 0F, 0F, 0.14F));
        PartDefinition p_cup2 = p_root.addOrReplaceChild("cup2", CubeListBuilder.create()
            .texOffs(81, 29).addBox(-2F, -3F, -2F, 4F, 3F, 4F, new CubeDeformation(0F)), PartPose.offset(5F, 0F, -13.5F));
        PartDefinition p_cup2_rim = p_cup2.addOrReplaceChild("cup2_rim", CubeListBuilder.create()
            .texOffs(27, 38).addBox(-2.5F, -1F, -2.5F, 5F, 1F, 5F, new CubeDeformation(0F)), PartPose.offsetAndRotation(0F, -3F, 0F, -0.12F, 0F, 0.16F));
        return LayerDefinition.create(mesh, 128, 64);
    }

    static final AnimationDefinition IDLE = idle();
    static final AnimationDefinition PAT = pat();
    static final AnimationDefinition WALK = walk();
    static final AnimationDefinition FIRE = fire();
    static final AnimationDefinition FIRE_FINAL = fire_final();
    static final AnimationDefinition TURN = turn();

    private static AnimationDefinition idle() {
        return AnimationDefinition.Builder.withLength(4F).looping()
            .addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0F, KeyframeAnimations.posVec(0F, -0.65F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0F, -0.4596F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.posVec(0F, 0.4596F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.posVec(0F, 0.65F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.posVec(0F, 0.4596F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.posVec(0F, -0.4596F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.posVec(0F, -0.65F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 3.0642F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(-1.0607F, 1.8889F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-1.5F, 0.3486F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(-1.0607F, -1.1926F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, -2.5712F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.degreeVec(1.0607F, -3.518F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(1.5F, -3.9848F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(1.0607F, -3.7826F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, -3.0642F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.degreeVec(-1.0607F, -1.8313F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(-1.5F, -0.3486F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.75F, KeyframeAnimations.degreeVec(-1.0607F, 1.1926F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 2.5712F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.25F, KeyframeAnimations.degreeVec(1.0607F, 3.518F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.degreeVec(1.5F, 3.9848F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.75F, KeyframeAnimations.degreeVec(1.0607F, 3.6128F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(0F, 3.0642F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("throat", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0F, KeyframeAnimations.scaleVec(1.05F, 1.15F, 1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.scaleVec(1.0354F, 1.1061F, 1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.scaleVec(1F, 1F, 1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.scaleVec(0.9646F, 0.8939F, 1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.scaleVec(0.95F, 0.85F, 1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.scaleVec(0.9646F, 0.8939F, 1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.scaleVec(1F, 1F, 1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.scaleVec(1.0354F, 1.1061F, 1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.scaleVec(1.05F, 1.15F, 1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.25F, KeyframeAnimations.scaleVec(1.0354F, 1.1061F, 1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.scaleVec(1F, 1F, 1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.75F, KeyframeAnimations.scaleVec(0.9646F, 0.8939F, 1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.scaleVec(0.95F, 0.85F, 1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.25F, KeyframeAnimations.scaleVec(0.9646F, 0.8939F, 1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.scaleVec(1F, 1F, 1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.75F, KeyframeAnimations.scaleVec(1.0354F, 1.1061F, 1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.scaleVec(1.05F, 1.15F, 1F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("eye_l", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0F, KeyframeAnimations.scaleVec(1F, 1F, 1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.4F, KeyframeAnimations.scaleVec(1F, 1F, 1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.scaleVec(1F, 0.3F, 1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.6F, KeyframeAnimations.scaleVec(1F, 1F, 1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.scaleVec(1F, 1F, 1F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("eye_r", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0F, KeyframeAnimations.scaleVec(1F, 1F, 1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.4F, KeyframeAnimations.scaleVec(1F, 1F, 1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.scaleVec(1F, 0.3F, 1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.6F, KeyframeAnimations.scaleVec(1F, 1F, 1F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.scaleVec(1F, 1F, 1F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("tail", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 4F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 2.8284F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, -2.8284F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, -4F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(0F, -2.8284F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.degreeVec(0F, 2.8284F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(0F, 4F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("arm_l", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(2.1F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(1.4849F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(-1.4849F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(-2.1F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(-1.4849F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.degreeVec(1.4849F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(2.1F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("arm_r", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(-2.1F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-1.4849F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(1.4849F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(2.1F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2.5F, KeyframeAnimations.degreeVec(1.4849F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(3.5F, KeyframeAnimations.degreeVec(-1.4849F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(4F, KeyframeAnimations.degreeVec(-2.1F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .build();
    }

    private static AnimationDefinition pat() {
        return AnimationDefinition.Builder.withLength(1.6F)
            .addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3F, KeyframeAnimations.posVec(0F, -0.3F, -2.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.2F, KeyframeAnimations.posVec(0F, -0.3F, -2.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3F, KeyframeAnimations.degreeVec(10F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(10F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3F, KeyframeAnimations.degreeVec(-12F, -6F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.2F, KeyframeAnimations.degreeVec(-12F, -6F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("arm_r", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3F, KeyframeAnimations.degreeVec(-68F, 0F, -26F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45F, KeyframeAnimations.degreeVec(-54F, 0F, -30F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.65F, KeyframeAnimations.degreeVec(-68F, 0F, -26F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.8F, KeyframeAnimations.degreeVec(-54F, 0F, -30F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(-68F, 0F, -26F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("fore_r", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3F, KeyframeAnimations.degreeVec(14F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45F, KeyframeAnimations.degreeVec(12F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.65F, KeyframeAnimations.degreeVec(14F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.8F, KeyframeAnimations.degreeVec(12F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(14F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("paw_r", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3F, KeyframeAnimations.degreeVec(56F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.45F, KeyframeAnimations.degreeVec(60F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.65F, KeyframeAnimations.degreeVec(56F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.8F, KeyframeAnimations.degreeVec(60F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(56F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.6F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .build();
    }

    private static AnimationDefinition walk() {
        return AnimationDefinition.Builder.withLength(1F).looping()
            .addAnimation("arm_l", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(14F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(9.8995F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(-9.8995F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-14F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(-9.8995F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(9.8995F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(14F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("fore_l", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(-2.5F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(1.2941F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(4.3301F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(4.8296F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(2.5F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(-1.2941F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(-4.3301F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(-4.8296F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(-2.5F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("paw_l", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(3.5355F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(5F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(3.5355F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(-3.5355F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(-5F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(-3.5355F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("haunch_l", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(-13F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(-9.1924F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(9.1924F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(13F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(9.1924F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(-9.1924F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(-13F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("foot_l", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(-1.5529F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(-5.1962F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(-5.7956F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(1.5529F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(5.1962F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(5.7956F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("arm_r", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(-14F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(-9.8995F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(9.8995F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(14F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(9.8995F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(-9.8995F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(-14F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("fore_r", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(2.5F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(-1.2941F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(-4.3301F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(-4.8296F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-2.5F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(1.2941F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(4.3301F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(4.8296F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(2.5F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("paw_r", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(-3.5355F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(-5F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(-3.5355F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(3.5355F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(5F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(3.5355F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("haunch_r", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(13F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(9.1924F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(-9.1924F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(-13F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(-9.1924F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(9.1924F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(13F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("foot_r", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(-3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(1.5529F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(5.1962F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(5.7956F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(-1.5529F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(-5.1962F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(-5.7956F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(-3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("body", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 2F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(0F, 1.4142F, -1.7678F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, -2.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, -1.4142F, -1.7678F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, -2F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(0F, -1.4142F, 1.7678F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 2.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(0F, 1.4142F, 1.7678F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 2F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0F, KeyframeAnimations.posVec(0F, -0.6F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.0625F, KeyframeAnimations.posVec(0F, -0.4243F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.1875F, KeyframeAnimations.posVec(0F, 0.4243F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.posVec(0F, 0.6F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.3125F, KeyframeAnimations.posVec(0F, 0.4243F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.4375F, KeyframeAnimations.posVec(0F, -0.4243F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0F, -0.6F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5625F, KeyframeAnimations.posVec(0F, -0.4243F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6875F, KeyframeAnimations.posVec(0F, 0.4243F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.posVec(0F, 0.6F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.8125F, KeyframeAnimations.posVec(0F, 0.4243F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9375F, KeyframeAnimations.posVec(0F, -0.4243F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.posVec(0F, -0.6F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, -1.8794F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(0F, -0.8452F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0.684F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 1.8126F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 1.8794F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(0F, 0.8452F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, -0.684F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(0F, -1.8126F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, -1.8794F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("tail", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, -2.5F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(0F, -4.8296F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, -4.3301F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, -1.2941F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 2.5F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(0F, 4.8296F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 4.3301F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(0F, 1.2941F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, -2.5F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("tail_tip", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 3.5F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(0F, -1.8117F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, -6.0622F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, -6.7615F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, -3.5F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(0F, 1.8117F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 6.0622F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(0F, 6.7615F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 3.5F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .build();
    }

    private static AnimationDefinition fire() {
        return AnimationDefinition.Builder.withLength(2F).looping()
            .addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(-14F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(-14F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(-6F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(-6F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("jaw", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(-9F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(-9F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("throat", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0F, KeyframeAnimations.scaleVec(1.22F, 1.247F, 1.13F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.scaleVec(1.1936F, 1.2127F, 1.13F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.scaleVec(1.13F, 1.13F, 1.13F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.scaleVec(1.0664F, 1.0473F, 1.13F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.scaleVec(1.04F, 1.013F, 1.13F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.scaleVec(1.0664F, 1.0473F, 1.13F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.scaleVec(1.13F, 1.13F, 1.13F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.scaleVec(1.1936F, 1.2127F, 1.13F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.scaleVec(1.22F, 1.247F, 1.13F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.scaleVec(1.1936F, 1.2127F, 1.13F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.scaleVec(1.13F, 1.13F, 1.13F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.375F, KeyframeAnimations.scaleVec(1.0664F, 1.0473F, 1.13F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.scaleVec(1.04F, 1.013F, 1.13F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625F, KeyframeAnimations.scaleVec(1.0664F, 1.0473F, 1.13F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.scaleVec(1.13F, 1.13F, 1.13F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.scaleVec(1.1936F, 1.2127F, 1.13F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.scaleVec(1.22F, 1.247F, 1.13F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("throat", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0F, KeyframeAnimations.posVec(0F, -0.8F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.posVec(0F, -0.8F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("hot", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0F, KeyframeAnimations.scaleVec(1.22F, 1.247F, 1.13F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.scaleVec(1.1936F, 1.2127F, 1.13F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.scaleVec(1.13F, 1.13F, 1.13F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.scaleVec(1.0664F, 1.0473F, 1.13F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.scaleVec(1.04F, 1.013F, 1.13F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.scaleVec(1.0664F, 1.0473F, 1.13F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.scaleVec(1.13F, 1.13F, 1.13F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.scaleVec(1.1936F, 1.2127F, 1.13F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.scaleVec(1.22F, 1.247F, 1.13F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.scaleVec(1.1936F, 1.2127F, 1.13F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.scaleVec(1.13F, 1.13F, 1.13F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.375F, KeyframeAnimations.scaleVec(1.0664F, 1.0473F, 1.13F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.scaleVec(1.04F, 1.013F, 1.13F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625F, KeyframeAnimations.scaleVec(1.0664F, 1.0473F, 1.13F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.scaleVec(1.13F, 1.13F, 1.13F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.scaleVec(1.1936F, 1.2127F, 1.13F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.scaleVec(1.22F, 1.247F, 1.13F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("hot", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0F, KeyframeAnimations.posVec(0F, -0.8F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.posVec(0F, -0.8F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("cheek_l", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, -4F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(0F, -2.8284F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 2.8284F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 4F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(0F, 2.8284F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(0F, -2.8284F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, -4F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(0F, -2.8284F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.375F, KeyframeAnimations.degreeVec(0F, 2.8284F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 4F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625F, KeyframeAnimations.degreeVec(0F, 2.8284F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(0F, -2.8284F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, -4F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("cheek_r", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 4F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(0F, 2.8284F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, -2.8284F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, -4F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(0F, -2.8284F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(0F, 2.8284F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 4F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(0F, 2.8284F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.375F, KeyframeAnimations.degreeVec(0F, -2.8284F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, -4F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625F, KeyframeAnimations.degreeVec(0F, -2.8284F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(0F, 2.8284F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, 4F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("arm_l", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(-3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(-2.1213F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(2.1213F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(2.1213F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(-2.1213F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(-3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(-2.1213F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.375F, KeyframeAnimations.degreeVec(2.1213F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625F, KeyframeAnimations.degreeVec(2.1213F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(-2.1213F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(-3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("arm_r", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(-3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(-2.1213F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(2.1213F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(2.1213F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(-2.1213F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(-3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(-2.1213F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.375F, KeyframeAnimations.degreeVec(2.1213F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625F, KeyframeAnimations.degreeVec(2.1213F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(-2.1213F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(-3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .build();
    }

    private static AnimationDefinition fire_final() {
        return AnimationDefinition.Builder.withLength(2F).looping()
            .addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(-14F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(-14F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(-6F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(-6F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("jaw", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(-16F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(-16F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("throat", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0F, KeyframeAnimations.scaleVec(1.42F, 1.456F, 1.3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.scaleVec(1.3849F, 1.4103F, 1.3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.scaleVec(1.3F, 1.3F, 1.3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.scaleVec(1.2151F, 1.1897F, 1.3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.scaleVec(1.18F, 1.144F, 1.3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.scaleVec(1.2151F, 1.1897F, 1.3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.scaleVec(1.3F, 1.3F, 1.3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.scaleVec(1.3849F, 1.4103F, 1.3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.scaleVec(1.42F, 1.456F, 1.3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.scaleVec(1.3849F, 1.4103F, 1.3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.scaleVec(1.3F, 1.3F, 1.3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.375F, KeyframeAnimations.scaleVec(1.2151F, 1.1897F, 1.3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.scaleVec(1.18F, 1.144F, 1.3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625F, KeyframeAnimations.scaleVec(1.2151F, 1.1897F, 1.3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.scaleVec(1.3F, 1.3F, 1.3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.scaleVec(1.3849F, 1.4103F, 1.3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.scaleVec(1.42F, 1.456F, 1.3F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("throat", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0F, KeyframeAnimations.posVec(0F, -0.8F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.posVec(0F, -0.8F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("hot", new AnimationChannel(AnimationChannel.Targets.SCALE,
                new Keyframe(0F, KeyframeAnimations.scaleVec(1.42F, 1.456F, 1.3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.scaleVec(1.3849F, 1.4103F, 1.3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.scaleVec(1.3F, 1.3F, 1.3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.scaleVec(1.2151F, 1.1897F, 1.3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.scaleVec(1.18F, 1.144F, 1.3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.scaleVec(1.2151F, 1.1897F, 1.3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.scaleVec(1.3F, 1.3F, 1.3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.scaleVec(1.3849F, 1.4103F, 1.3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.scaleVec(1.42F, 1.456F, 1.3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.scaleVec(1.3849F, 1.4103F, 1.3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.scaleVec(1.3F, 1.3F, 1.3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.375F, KeyframeAnimations.scaleVec(1.2151F, 1.1897F, 1.3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.scaleVec(1.18F, 1.144F, 1.3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625F, KeyframeAnimations.scaleVec(1.2151F, 1.1897F, 1.3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.scaleVec(1.3F, 1.3F, 1.3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.scaleVec(1.3849F, 1.4103F, 1.3F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.scaleVec(1.42F, 1.456F, 1.3F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("hot", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0F, KeyframeAnimations.posVec(0F, -0.8F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.posVec(0F, -0.8F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("cheek_l", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, -4F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(0F, -2.8284F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, 2.8284F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, 4F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(0F, 2.8284F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(0F, -2.8284F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, -4F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(0F, -2.8284F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.375F, KeyframeAnimations.degreeVec(0F, 2.8284F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, 4F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625F, KeyframeAnimations.degreeVec(0F, 2.8284F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(0F, -2.8284F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, -4F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("cheek_r", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 4F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(0F, 2.8284F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(0F, -2.8284F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(0F, -4F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(0F, -2.8284F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(0F, 2.8284F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(0F, 4F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(0F, 2.8284F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.375F, KeyframeAnimations.degreeVec(0F, -2.8284F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(0F, -4F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625F, KeyframeAnimations.degreeVec(0F, -2.8284F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(0F, 2.8284F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(0F, 4F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("arm_l", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(-3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(-2.1213F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(2.1213F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(2.1213F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(-2.1213F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(-3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(-2.1213F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.375F, KeyframeAnimations.degreeVec(2.1213F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625F, KeyframeAnimations.degreeVec(2.1213F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(-2.1213F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(-3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("arm_r", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(-3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.degreeVec(-2.1213F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.degreeVec(2.1213F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.degreeVec(3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.degreeVec(2.1213F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.degreeVec(-2.1213F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(-3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.degreeVec(-2.1213F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.375F, KeyframeAnimations.degreeVec(2.1213F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625F, KeyframeAnimations.degreeVec(2.1213F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.degreeVec(-2.1213F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.degreeVec(-3F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0F, KeyframeAnimations.posVec(0F, -0.5F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.125F, KeyframeAnimations.posVec(0F, -0.3536F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.375F, KeyframeAnimations.posVec(0F, 0.3536F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.5F, KeyframeAnimations.posVec(0F, 0.5F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.625F, KeyframeAnimations.posVec(0F, 0.3536F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.75F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.875F, KeyframeAnimations.posVec(0F, -0.3536F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.posVec(0F, -0.5F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.125F, KeyframeAnimations.posVec(0F, -0.3536F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.25F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.375F, KeyframeAnimations.posVec(0F, 0.3536F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.posVec(0F, 0.5F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.625F, KeyframeAnimations.posVec(0F, 0.3536F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.75F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.875F, KeyframeAnimations.posVec(0F, -0.3536F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(2F, KeyframeAnimations.posVec(0F, -0.5F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .build();
    }

    private static AnimationDefinition turn() {
        return AnimationDefinition.Builder.withLength(1.8F)
            .addAnimation("body", new AnimationChannel(AnimationChannel.Targets.POSITION,
                new Keyframe(0F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.posVec(0F, -0.3F, -2.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.posVec(0F, -0.3F, -2.5F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.8F, KeyframeAnimations.posVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("chest", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(10F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(10F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.8F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("head", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.25F, KeyframeAnimations.degreeVec(-12F, 14F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.65F, KeyframeAnimations.degreeVec(-12F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.8F, KeyframeAnimations.degreeVec(12F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.95F, KeyframeAnimations.degreeVec(12F, -20F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.1F, KeyframeAnimations.degreeVec(-12F, -12F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(-12F, -12F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.8F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("arm_l", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2F, KeyframeAnimations.degreeVec(-68F, 0F, 26F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.35F, KeyframeAnimations.degreeVec(-54F, 0F, 30F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(-54F, 0F, 30F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(-68F, 0F, 26F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.8F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("fore_l", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2F, KeyframeAnimations.degreeVec(14F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.35F, KeyframeAnimations.degreeVec(12F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(12F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(14F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.8F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("paw_l", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.2F, KeyframeAnimations.degreeVec(56F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.35F, KeyframeAnimations.degreeVec(60F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(60F, 25F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.7F, KeyframeAnimations.degreeVec(56F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.9F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.8F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("arm_r", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(-68F, 0F, -26F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.15F, KeyframeAnimations.degreeVec(-54F, 0F, -30F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.4F, KeyframeAnimations.degreeVec(-54F, 0F, -30F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(-68F, 0F, -26F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.7F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.8F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("fore_r", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(14F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.15F, KeyframeAnimations.degreeVec(12F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.4F, KeyframeAnimations.degreeVec(12F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(14F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.7F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.8F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("paw_r", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1F, KeyframeAnimations.degreeVec(56F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.15F, KeyframeAnimations.degreeVec(60F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.4F, KeyframeAnimations.degreeVec(60F, -25F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.5F, KeyframeAnimations.degreeVec(56F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.7F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.8F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("cup0", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.35F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.6F, KeyframeAnimations.degreeVec(0F, -90F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.8F, KeyframeAnimations.degreeVec(0F, -90F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("cup1", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(0.8F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.05F, KeyframeAnimations.degreeVec(0F, -90F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.8F, KeyframeAnimations.degreeVec(0F, -90F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .addAnimation("cup2", new AnimationChannel(AnimationChannel.Targets.ROTATION,
                new Keyframe(0F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.15F, KeyframeAnimations.degreeVec(0F, 0F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.4F, KeyframeAnimations.degreeVec(0F, -90F, 0F), AnimationChannel.Interpolations.CATMULLROM),
                new Keyframe(1.8F, KeyframeAnimations.degreeVec(0F, -90F, 0F), AnimationChannel.Interpolations.CATMULLROM)))
            .build();
    }

    private KilnmouthRig() {
    }
}

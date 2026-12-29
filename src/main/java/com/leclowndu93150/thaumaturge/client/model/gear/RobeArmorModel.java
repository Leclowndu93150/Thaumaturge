package com.leclowndu93150.thaumaturge.client.model.gear;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;

public final class RobeArmorModel extends AbstractTTArmorModel {
    private static final int TEXTURE_WIDTH = 128;
    private static final int TEXTURE_HEIGHT = 192;

    private final ModelPart front;
    private final ModelPart frontEnd;
    private final ModelPart tailRight;
    private final ModelPart tailRightEnd;
    private final ModelPart tailLeft;
    private final ModelPart tailLeftEnd;

    public RobeArmorModel(ModelPart root) {
        super(root);
        front = body.getChild("front");
        frontEnd = front.getChild("front_end");
        tailRight = body.getChild("tail_right");
        tailRightEnd = tailRight.getChild("tail_right_end");
        tailLeft = body.getChild("tail_left");
        tailLeftEnd = tailLeft.getChild("tail_left_end");
    }

    @Override
    public void setupAnim(
            LivingEntity entity,
            float limbSwing,
            float limbSwingAmount,
            float ageInTicks,
            float netHeadYaw,
            float headPitch) {
        super.setupAnim(entity, limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch);
        ArmorCloth.Motion motion = ArmorCloth.sample(entity, limbSwing, limbSwingAmount, ageInTicks);
        if (entity instanceof ArmorStand) {
            return;
        }
        ArmorCloth.hangFront(front, frontEnd, Math.min(rightLeg.xRot, leftLeg.xRot), body, motion);
        ArmorCloth.hangBack(tailRight, rightLeg, body, motion.flutter(), motion);
        ArmorCloth.hangBack(tailLeft, leftLeg, body, -motion.flutter(), motion);
        ArmorCloth.trailHem(tailRightEnd, motion.flutter(), motion);
        ArmorCloth.trailHem(tailLeftEnd, -motion.flutter(), motion);
    }

    public static LayerDefinition createHead() {
        MeshDefinition mesh = createMesh();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild(
                "head",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-4.75F, -9.0F, -4.75F, 9.5F, 9.5F, 9.5F)
                        .texOffs(28, 19)
                        .addBox(-5.0F, -8.5F, -5.75F, 1.5F, 9.25F, 1.5F)
                        .texOffs(22, 19)
                        .addBox(3.5F, -8.5F, -5.75F, 1.5F, 9.25F, 1.5F),
                PartPose.ZERO);
        head.addOrReplaceChild(
                "hood_brow",
                CubeListBuilder.create()
                        .texOffs(90, 51)
                        .addBox(-4.5F, -0.25F, -1.75F, 9.0F, 1.5F, 3.0F)
                        .texOffs(34, 19)
                        .addBox(-0.75F, 0.0F, -2.0F, 1.5F, 1.5F, 0.5F),
                PartPose.offsetAndRotation(0.0F, -9.25F, -4.5F, 0.12F, 0.0F, 0.0F));
        PartDefinition peakUpper = head.addOrReplaceChild(
                "peak_upper",
                CubeListBuilder.create().texOffs(67, 15).addBox(-4.5F, 0.0F, 0.0F, 9.0F, 8.0F, 5.5F),
                PartPose.offsetAndRotation(0.0F, -9.0F, 1.0F, -0.24F, 0.0F, 0.0F));
        PartDefinition peakMiddle = peakUpper.addOrReplaceChild(
                "peak_middle",
                CubeListBuilder.create().texOffs(0, 39).addBox(-3.75F, 0.0F, -0.25F, 7.5F, 6.5F, 2.5F),
                PartPose.offsetAndRotation(0.0F, 0.05F, 5.4F, -0.26F, 0.0F, 0.0F));
        peakMiddle.addOrReplaceChild(
                "peak_tip",
                CubeListBuilder.create().texOffs(0, 48).addBox(-2.5F, 0.0F, -0.25F, 5.0F, 4.5F, 1.5F),
                PartPose.offsetAndRotation(0.0F, 0.05F, 2.4F, -0.2F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, TEXTURE_WIDTH, TEXTURE_HEIGHT);
    }

    public static LayerDefinition createChest() {
        MeshDefinition mesh = createMesh();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild(
                "body",
                CubeListBuilder.create()
                        .texOffs(38, 0)
                        .addBox(-4.5F, 0.0F, -2.75F, 9.0F, 12.0F, 5.5F)
                        .texOffs(91, 35)
                        .addBox(-5.0F, -0.75F, -3.0F, 10.0F, 2.5F, 6.0F)
                        .texOffs(96, 15)
                        .addBox(-4.5F, 1.75F, -3.0F, 1.5F, 7.5F, 0.5F)
                        .texOffs(103, 14)
                        .addBox(3.0F, 1.75F, -3.0F, 1.5F, 7.5F, 0.5F)
                        .texOffs(65, 47)
                        .addBox(-3.0F, 1.5F, -3.5F, 6.0F, 4.5F, 1.0F)
                        .texOffs(65, 53)
                        .addBox(-2.5F, 5.75F, -3.375F, 5.0F, 3.0F, 1.0F)
                        .texOffs(119, 48)
                        .addBox(-1.5F, 3.75F, -4.0F, 3.0F, 2.5F, 0.5F)
                        .texOffs(91, 29)
                        .addBox(-1.0F, 3.25F, -3.875F, 2.0F, 3.5F, 0.5F)
                        .texOffs(0, 30)
                        .addBox(-5.0F, 9.0F, -3.25F, 10.0F, 2.0F, 6.5F)
                        .texOffs(28, 54)
                        .addBox(-1.25F, 8.75F, -3.75F, 2.5F, 2.5F, 0.5F),
                PartPose.ZERO);
        body.addOrReplaceChild(
                "chain_right",
                CubeListBuilder.create().texOffs(100, 15).addBox(-0.25F, -3.0F, -0.25F, 0.5F, 3.0F, 0.5F),
                PartPose.offsetAndRotation(-0.7F, 3.75F, -3.4F, 0.0F, 0.0F, -0.42F));
        body.addOrReplaceChild(
                "chain_left",
                CubeListBuilder.create().texOffs(100, 15).addBox(-0.25F, -3.0F, -0.25F, 0.5F, 3.0F, 0.5F),
                PartPose.offsetAndRotation(0.7F, 3.75F, -3.4F, 0.0F, 0.0F, 0.42F));
        body.addOrReplaceChild(
                "strap_right",
                CubeListBuilder.create().texOffs(103, 0).addBox(-0.75F, -6.5F, -0.25F, 1.5F, 13.0F, 0.5F),
                PartPose.offsetAndRotation(0.0F, 5.0F, 3.05F, 0.0F, 0.0F, -0.62F));
        body.addOrReplaceChild(
                "strap_left",
                CubeListBuilder.create().texOffs(103, 0).addBox(-0.75F, -6.5F, -0.25F, 1.5F, 13.0F, 0.5F),
                PartPose.offsetAndRotation(0.0F, 5.0F, 3.13F, 0.0F, 0.0F, 0.62F));
        body.addOrReplaceChild(
                "book",
                CubeListBuilder.create()
                        .texOffs(43, 39)
                        .addBox(-2.75F, -3.75F, 0.0F, 5.5F, 7.5F, 0.5F)
                        .texOffs(55, 39)
                        .addBox(-2.75F, -3.75F, 1.75F, 5.5F, 7.5F, 0.5F)
                        .texOffs(67, 39)
                        .addBox(-2.25F, -3.25F, 0.5F, 4.5F, 6.5F, 1.5F)
                        .texOffs(118, 24)
                        .addBox(-3.0F, -3.75F, 0.0F, 0.5F, 7.5F, 2.5F),
                PartPose.offsetAndRotation(0.25F, 5.0F, 3.3F, 0.0F, 0.0F, 0.72F));
        body.addOrReplaceChild(
                "scroll",
                CubeListBuilder.create().texOffs(0, 54).addBox(-4.0F, -1.25F, 0.0F, 8.0F, 2.5F, 2.5F),
                PartPose.offsetAndRotation(0.0F, 10.25F, 3.1F, 0.0F, 0.0F, -0.16F));
        PartDefinition front = body.addOrReplaceChild(
                "front",
                CubeListBuilder.create().texOffs(34, 47).addBox(-2.5F, 0.0F, -0.5F, 5.0F, 6.5F, 0.5F),
                PartPose.offsetAndRotation(0.0F, 10.75F, -2.75F, -0.06F, 0.0F, 0.0F));
        front.addOrReplaceChild(
                "front_end",
                CubeListBuilder.create().texOffs(79, 51).addBox(-2.5F, 0.0F, -0.5F, 5.0F, 5.0F, 0.5F),
                PartPose.offsetAndRotation(0.0F, 6.5F, 0.0F, 0.04F, 0.0F, 0.0F));
        PartDefinition tailRight = body.addOrReplaceChild(
                "tail_right",
                CubeListBuilder.create().texOffs(55, 47).addBox(-2.25F, 0.0F, -0.25F, 4.5F, 6.5F, 0.5F),
                PartPose.offsetAndRotation(-2.3F, 11.0F, 2.75F, 0.1F, 0.0F, 0.03F));
        tailRight.addOrReplaceChild(
                "tail_right_end",
                CubeListBuilder.create().texOffs(114, 51).addBox(-2.25F, 0.0F, -0.25F, 4.5F, 4.5F, 0.5F),
                PartPose.offsetAndRotation(0.0F, 6.5F, 0.0F, 0.08F, 0.0F, 0.0F));
        PartDefinition tailLeft = body.addOrReplaceChild(
                "tail_left",
                CubeListBuilder.create().texOffs(45, 47).addBox(-2.25F, 0.0F, -0.25F, 4.5F, 6.5F, 0.5F),
                PartPose.offsetAndRotation(2.3F, 11.0F, 2.75F, 0.1F, 0.0F, -0.03F));
        tailLeft.addOrReplaceChild(
                "tail_left_end",
                CubeListBuilder.create().texOffs(79, 39).addBox(-2.25F, 0.0F, -0.25F, 4.5F, 4.5F, 0.5F),
                PartPose.offsetAndRotation(0.0F, 6.5F, 0.0F, 0.08F, 0.0F, 0.0F));
        PartDefinition rightArm = root.addOrReplaceChild(
                "right_arm",
                CubeListBuilder.create()
                        .texOffs(107, 12)
                        .addBox(-3.5F, -2.5F, -2.5F, 5.0F, 7.0F, 5.0F)
                        .texOffs(96, 24)
                        .addBox(-3.75F, 4.0F, -2.85F, 5.5F, 5.5F, 5.5F)
                        .texOffs(20, 47)
                        .addBox(-3.75F, 5.5F, 2.65F, 5.5F, 5.5F, 1.5F),
                PartPose.offset(-5.0F, 2.0F, 0.0F));
        PartDefinition leftArm = root.addOrReplaceChild(
                "left_arm",
                CubeListBuilder.create()
                        .texOffs(107, 0)
                        .addBox(-1.5F, -2.5F, -2.5F, 5.0F, 7.0F, 5.0F)
                        .texOffs(0, 19)
                        .addBox(-1.75F, 4.0F, -2.85F, 5.5F, 5.5F, 5.5F)
                        .texOffs(105, 44)
                        .addBox(-1.75F, 5.5F, 2.65F, 5.5F, 5.5F, 1.5F),
                PartPose.offset(5.0F, 2.0F, 0.0F));
        PartDefinition pauldronRight = rightArm.addOrReplaceChild(
                "pauldron_right",
                CubeListBuilder.create().texOffs(20, 39).addBox(-2.25F, -0.5F, -3.5F, 4.5F, 1.0F, 7.0F),
                PartPose.offsetAndRotation(-1.0F, -2.75F, 0.0F, 0.0F, 0.0F, 0.12F));
        pauldronRight.addOrReplaceChild(
                "lame_top_right",
                CubeListBuilder.create().texOffs(50, 18).addBox(-0.5F, 0.0F, -3.5F, 1.0F, 3.5F, 7.0F),
                PartPose.offsetAndRotation(-2.5F, -0.5F, 0.0F, 0.0F, 0.0F, 0.42F));
        pauldronRight.addOrReplaceChild(
                "lame_middle_right",
                CubeListBuilder.create().texOffs(50, 29).addBox(-0.5F, 0.0F, -3.25F, 1.0F, 3.5F, 6.5F),
                PartPose.offsetAndRotation(-2.6F, 1.75F, 0.0F, 0.0F, 0.0F, 0.36F));
        pauldronRight.addOrReplaceChild(
                "lame_low_right",
                CubeListBuilder.create().texOffs(65, 29).addBox(-0.5F, 0.0F, -3.0F, 1.0F, 3.5F, 6.0F),
                PartPose.offsetAndRotation(-2.6F, 4.0F, 0.0F, 0.0F, 0.0F, 0.3F));
        PartDefinition pauldronLeft = leftArm.addOrReplaceChild(
                "pauldron_left",
                CubeListBuilder.create().texOffs(20, 39).addBox(-2.25F, -0.5F, -3.5F, 4.5F, 1.0F, 7.0F),
                PartPose.offsetAndRotation(1.0F, -2.75F, 0.0F, 0.0F, 0.0F, -0.12F));
        pauldronLeft.addOrReplaceChild(
                "lame_top_left",
                CubeListBuilder.create().texOffs(50, 18).addBox(-0.5F, 0.0F, -3.5F, 1.0F, 3.5F, 7.0F),
                PartPose.offsetAndRotation(2.5F, -0.5F, 0.0F, 0.0F, 0.0F, -0.42F));
        pauldronLeft.addOrReplaceChild(
                "lame_middle_left",
                CubeListBuilder.create().texOffs(50, 29).addBox(-0.5F, 0.0F, -3.25F, 1.0F, 3.5F, 6.5F),
                PartPose.offsetAndRotation(2.6F, 1.75F, 0.0F, 0.0F, 0.0F, -0.36F));
        pauldronLeft.addOrReplaceChild(
                "lame_low_left",
                CubeListBuilder.create().texOffs(65, 29).addBox(-0.5F, 0.0F, -3.0F, 1.0F, 3.5F, 6.0F),
                PartPose.offsetAndRotation(2.6F, 4.0F, 0.0F, 0.0F, 0.0F, -0.3F));
        return LayerDefinition.create(mesh, TEXTURE_WIDTH, TEXTURE_HEIGHT);
    }

    public static LayerDefinition createLegs() {
        MeshDefinition mesh = createMesh();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild(
                "body",
                CubeListBuilder.create().texOffs(79, 44).addBox(-4.25F, 9.4F, -2.25F, 8.5F, 2.5F, 4.5F),
                PartPose.ZERO);
        PartDefinition rightLeg = root.addOrReplaceChild(
                "right_leg",
                CubeListBuilder.create().texOffs(85, 0).addBox(-2.25F, 0.0F, -2.25F, 4.5F, 10.0F, 4.5F),
                PartPose.offset(-1.9F, 12.0F, 0.0F));
        PartDefinition sideRight = rightLeg.addOrReplaceChild(
                "side_right",
                CubeListBuilder.create().texOffs(38, 18).addBox(-0.25F, 0.0F, -2.75F, 0.5F, 6.0F, 5.5F),
                PartPose.offsetAndRotation(-2.4F, -0.75F, 0.0F, 0.0F, 0.0F, 0.05F));
        sideRight.addOrReplaceChild(
                "side_right_end",
                CubeListBuilder.create().texOffs(79, 29).addBox(-0.25F, 0.0F, -2.75F, 0.5F, 4.0F, 5.5F),
                PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.0F, 0.0F, 0.05F));
        rightLeg.addOrReplaceChild(
                "tasset_right",
                CubeListBuilder.create().texOffs(21, 54).addBox(-1.25F, 0.0F, -0.5F, 2.5F, 3.0F, 1.0F),
                PartPose.offsetAndRotation(-1.35F, -1.0F, -2.5F, -0.3F, 0.0F, 0.0F));
        rightLeg.addOrReplaceChild(
                "tasset_right_middle",
                CubeListBuilder.create().texOffs(13, 48).addBox(-1.25F, 0.0F, -0.5F, 2.5F, 3.0F, 1.0F),
                PartPose.offsetAndRotation(-1.35F, 1.0F, -2.6F, -0.26F, 0.0F, 0.0F));
        rightLeg.addOrReplaceChild(
                "tasset_right_low",
                CubeListBuilder.create().texOffs(119, 44).addBox(-1.25F, 0.0F, -0.5F, 2.5F, 3.0F, 1.0F),
                PartPose.offsetAndRotation(-1.35F, 3.0F, -2.6F, -0.22F, 0.0F, 0.0F));
        PartDefinition leftLeg = root.addOrReplaceChild(
                "left_leg",
                CubeListBuilder.create().texOffs(67, 0).addBox(-2.25F, -0.03F, -2.28F, 4.5F, 10.0F, 4.5F),
                PartPose.offset(1.9F, 12.0F, 0.0F));
        PartDefinition sideLeft = leftLeg.addOrReplaceChild(
                "side_left",
                CubeListBuilder.create().texOffs(38, 18).addBox(-0.25F, 0.0F, -2.75F, 0.5F, 6.0F, 5.5F),
                PartPose.offsetAndRotation(2.4F, -0.75F, 0.0F, 0.0F, 0.0F, -0.05F));
        sideLeft.addOrReplaceChild(
                "side_left_end",
                CubeListBuilder.create().texOffs(79, 29).addBox(-0.25F, 0.0F, -2.75F, 0.5F, 4.0F, 5.5F),
                PartPose.offsetAndRotation(0.0F, 6.0F, 0.0F, 0.0F, 0.0F, -0.05F));
        leftLeg.addOrReplaceChild(
                "tasset_left",
                CubeListBuilder.create().texOffs(21, 54).addBox(-1.25F, 0.0F, -0.5F, 2.5F, 3.0F, 1.0F),
                PartPose.offsetAndRotation(1.35F, -1.0F, -2.5F, -0.3F, 0.0F, 0.0F));
        leftLeg.addOrReplaceChild(
                "tasset_left_middle",
                CubeListBuilder.create().texOffs(13, 48).addBox(-1.25F, 0.0F, -0.5F, 2.5F, 3.0F, 1.0F),
                PartPose.offsetAndRotation(1.35F, 1.0F, -2.6F, -0.26F, 0.0F, 0.0F));
        leftLeg.addOrReplaceChild(
                "tasset_left_low",
                CubeListBuilder.create().texOffs(119, 44).addBox(-1.25F, 0.0F, -0.5F, 2.5F, 3.0F, 1.0F),
                PartPose.offsetAndRotation(1.35F, 3.0F, -2.6F, -0.22F, 0.0F, 0.0F));
        leftLeg.addOrReplaceChild(
                "pouch",
                CubeListBuilder.create().texOffs(33, 30).addBox(0.0F, 0.0F, -2.0F, 2.0F, 5.0F, 4.0F),
                PartPose.offsetAndRotation(2.9F, 0.75F, 0.25F, 0.0F, 0.0F, -0.1F));
        return LayerDefinition.create(mesh, TEXTURE_WIDTH, TEXTURE_HEIGHT);
    }

    private static MeshDefinition createMesh() {
        MeshDefinition mesh = KnightArmorModel.emptyMesh();
        PartDefinition body = mesh.getRoot().getChild("body");
        KnightArmorModel.emptyChild(KnightArmorModel.emptyChild(body, "front"), "front_end");
        KnightArmorModel.emptyChild(KnightArmorModel.emptyChild(body, "tail_right"), "tail_right_end");
        KnightArmorModel.emptyChild(KnightArmorModel.emptyChild(body, "tail_left"), "tail_left_end");
        return mesh;
    }
}

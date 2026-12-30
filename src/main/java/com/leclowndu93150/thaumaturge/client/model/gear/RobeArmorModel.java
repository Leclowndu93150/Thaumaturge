package com.leclowndu93150.thaumaturge.client.model.gear;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;

public final class RobeArmorModel extends AbstractTTArmorModel {
    private static final int TEXTURE_WIDTH = 128;
    private static final int TEXTURE_HEIGHT = 128;

    private final ModelPart front;
    private final ModelPart frontEnd;
    private final ModelPart back;
    private final ModelPart backEnd;

    public RobeArmorModel(ModelPart root) {
        super(root);
        front = body.getChild("front");
        frontEnd = front.getChild("front_end");
        back = body.getChild("back");
        backEnd = back.getChild("back_end");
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
        ArmorCloth.hangBack(back, backEnd, Math.max(rightLeg.xRot, leftLeg.xRot), body, motion);
    }

    public static LayerDefinition createHead() {
        MeshDefinition mesh = createMesh();
        PartDefinition root = mesh.getRoot();
        PartDefinition head = root.addOrReplaceChild(
                "head",
                CubeListBuilder.create()
                        .texOffs(5, 47)
                        .addBox(-4.5F, -8.5F, -4.5F, 9.0F, 9.0F, 9.0F, new CubeDeformation(0.25F)),
                PartPose.ZERO);
        head.addOrReplaceChild(
                "peak",
                CubeListBuilder.create().texOffs(15, 65).addBox(-4.0F, -5.0F, -1.0F, 5.0F, 5.0F, 3.0F),
                PartPose.offsetAndRotation(1.5F, -2.0F, 4.0F, -0.2618F, 0.0F, 0.0F));
        head.addOrReplaceChild(
                "peak_tip",
                CubeListBuilder.create().texOffs(16, 73).addBox(-4.0F, -5.0F, -1.0F, 4.0F, 4.0F, 3.0F),
                PartPose.offsetAndRotation(2.0F, 0.0F, 4.5F, -0.48F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, TEXTURE_WIDTH, TEXTURE_HEIGHT);
    }

    public static LayerDefinition createChest() {
        MeshDefinition mesh = createMesh();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild(
                "body",
                CubeListBuilder.create()
                        .texOffs(64, 33)
                        .addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.45F))
                        .texOffs(0, 5)
                        .addBox(-4.0F, 1.5F, -4.0F, 8.0F, 8.0F, 2.0F, new CubeDeformation(-0.25F))
                        .texOffs(0, 21)
                        .addBox(-4.0F, 1.0F, 2.0F, 8.0F, 10.0F, 2.0F, new CubeDeformation(-0.25F))
                        .texOffs(22, 17)
                        .addBox(-5.0F, 6.0F, -3.5F, 10.0F, 4.0F, 7.0F, new CubeDeformation(-0.5F))
                        .texOffs(22, 17)
                        .addBox(-5.0F, 1.0F, -3.5F, 10.0F, 4.0F, 7.0F, new CubeDeformation(-0.5F))
                        .texOffs(1, 36)
                        .addBox(-2.5F, 3.35F, -4.25F, 5.0F, 5.0F, 1.0F, new CubeDeformation(-0.2F)),
                PartPose.ZERO);
        body.addOrReplaceChild(
                "collar",
                CubeListBuilder.create()
                        .texOffs(61, 49)
                        .addBox(-4.0F, -1.0F, -3.5F, 8.0F, 2.0F, 7.0F, new CubeDeformation(0.6F)),
                PartPose.offsetAndRotation(0.0F, 1.0F, 0.5F, 0.1745F, 0.0F, 0.0F));
        body.addOrReplaceChild(
                "book",
                CubeListBuilder.create()
                        .texOffs(22, 31)
                        .addBox(-3.0F, -4.0F, -1.5F, 6.0F, 8.0F, 3.0F, new CubeDeformation(-0.5F)),
                PartPose.offsetAndRotation(-0.25F, 6.25F, 4.75F, 0.0F, 0.0F, 0.6109F));
        PartDefinition rightArm = root.addOrReplaceChild(
                "right_arm",
                CubeListBuilder.create()
                        .texOffs(88, 33)
                        .addBox(-3.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.29F))
                        .texOffs(89, 49)
                        .addBox(-2.5F, 5.25F, 2.0F, 3.0F, 5.0F, 1.0F)
                        .texOffs(97, 49)
                        .addBox(-2.0F, 7.25F, 2.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F))
                        .texOffs(50, 0)
                        .addBox(-5.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(-1.7F)),
                PartPose.offset(-5.0F, 2.0F, 0.0F));
        rightArm.addOrReplaceChild(
                "right_pauldron",
                CubeListBuilder.create()
                        .texOffs(61, 19)
                        .addBox(-3.0F, -2.0F, -3.0F, 6.0F, 4.0F, 6.0F, new CubeDeformation(-0.5F)),
                PartPose.offsetAndRotation(-1.31F, -1.41F, 0.0F, 0.0F, 0.0F, -0.1745F));
        rightArm.addOrReplaceChild(
                "right_pauldron_guard",
                CubeListBuilder.create().texOffs(41, 29).addBox(1.0F, -2.0F, -3.0F, 1.0F, 5.0F, 6.0F),
                PartPose.offsetAndRotation(-1.5F, -3.22F, 0.0F, 0.0F, 0.0F, -0.1745F));
        rightArm.addOrReplaceChild(
                "right_lame",
                CubeListBuilder.create()
                        .texOffs(40, 40)
                        .addBox(-3.25F, 0.25F, -3.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(-0.5F))
                        .texOffs(40, 40)
                        .addBox(-2.75F, 2.25F, -3.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(-0.51F)),
                PartPose.offsetAndRotation(-0.5F, -0.25F, 0.0F, 0.0F, 0.0F, 0.1745F));
        PartDefinition leftArm = root.addOrReplaceChild(
                "left_arm",
                CubeListBuilder.create()
                        .texOffs(88, 33)
                        .mirror()
                        .addBox(-1.0F, -2.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(0.29F))
                        .mirror(false)
                        .texOffs(89, 49)
                        .mirror()
                        .addBox(-0.5F, 5.25F, 2.0F, 3.0F, 5.0F, 1.0F)
                        .mirror(false)
                        .texOffs(97, 49)
                        .mirror()
                        .addBox(0.0F, 7.25F, 2.5F, 2.0F, 3.0F, 1.0F, new CubeDeformation(-0.1F))
                        .mirror(false)
                        .texOffs(50, 0)
                        .mirror()
                        .addBox(-3.0F, -4.0F, -4.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(-1.7F))
                        .mirror(false),
                PartPose.offset(5.0F, 2.0F, 0.0F));
        leftArm.addOrReplaceChild(
                "left_pauldron",
                CubeListBuilder.create()
                        .texOffs(61, 19)
                        .mirror()
                        .addBox(-3.0F, -2.0F, -3.0F, 6.0F, 4.0F, 6.0F, new CubeDeformation(-0.5F))
                        .mirror(false),
                PartPose.offsetAndRotation(1.31F, -1.41F, 0.0F, 0.0F, 0.0F, 0.1745F));
        leftArm.addOrReplaceChild(
                "left_pauldron_guard",
                CubeListBuilder.create()
                        .texOffs(41, 29)
                        .mirror()
                        .addBox(-2.0F, -2.0F, -3.0F, 1.0F, 5.0F, 6.0F)
                        .mirror(false),
                PartPose.offsetAndRotation(1.5F, -3.22F, 0.0F, 0.0F, 0.0F, 0.1745F));
        leftArm.addOrReplaceChild(
                "left_lame",
                CubeListBuilder.create()
                        .texOffs(40, 40)
                        .mirror()
                        .addBox(1.25F, 0.25F, -3.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(-0.5F))
                        .mirror(false)
                        .texOffs(40, 40)
                        .mirror()
                        .addBox(0.75F, 2.25F, -3.0F, 2.0F, 4.0F, 6.0F, new CubeDeformation(-0.51F))
                        .mirror(false),
                PartPose.offsetAndRotation(0.5F, -0.25F, 0.0F, 0.0F, 0.0F, -0.1745F));
        PartDefinition front = body.addOrReplaceChild(
                "front",
                CubeListBuilder.create()
                        .texOffs(90, 14)
                        .addBox(-3.0F, -0.25F, -0.5F, 6.0F, 7.0F, 1.0F, new CubeDeformation(-0.2F)),
                PartPose.offsetAndRotation(0.0F, 12.5F, -3.0F, -0.0873F, 0.0F, 0.0F));
        front.addOrReplaceChild(
                "front_end",
                CubeListBuilder.create()
                        .texOffs(90, 22)
                        .addBox(-3.0F, -0.25F, -0.5F, 6.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F))
                        .texOffs(91, 26)
                        .addBox(-2.5F, 2.25F, -0.5F, 5.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)),
                PartPose.offsetAndRotation(0.0F, 6.5F, 0.0F, -0.0873F, 0.0F, 0.0F));
        PartDefinition back = body.addOrReplaceChild(
                "back",
                CubeListBuilder.create()
                        .texOffs(90, 14)
                        .addBox(-3.0F, -0.25F, -0.5F, 6.0F, 7.0F, 1.0F, new CubeDeformation(-0.2F)),
                PartPose.offsetAndRotation(0.0F, 12.5F, 3.0F, -0.0873F, 3.1416F, 0.0F));
        back.addOrReplaceChild(
                "back_end",
                CubeListBuilder.create()
                        .texOffs(90, 22)
                        .addBox(-3.0F, -0.25F, -0.5F, 6.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F))
                        .texOffs(91, 26)
                        .addBox(-2.5F, 2.25F, -0.5F, 5.0F, 2.0F, 1.0F, new CubeDeformation(-0.2F)),
                PartPose.offsetAndRotation(0.0F, 6.5F, 0.0F, -0.0873F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, TEXTURE_WIDTH, TEXTURE_HEIGHT);
    }

    public static LayerDefinition createLegs() {
        MeshDefinition mesh = createMesh();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild(
                "body",
                CubeListBuilder.create()
                        .texOffs(91, 0)
                        .addBox(-5.0F, 9.5F, -3.5F, 10.0F, 4.0F, 7.0F, new CubeDeformation(-0.4F)),
                PartPose.ZERO);
        PartDefinition rightLeg = root.addOrReplaceChild(
                "right_leg",
                CubeListBuilder.create()
                        .texOffs(88, 33)
                        .addBox(-2.0F, 0.0F, -2.0F, 4.0F, 9.0F, 4.0F, new CubeDeformation(0.3F)),
                PartPose.offset(-1.9F, 12.0F, 0.0F));
        PartDefinition leftLeg = root.addOrReplaceChild(
                "left_leg",
                CubeListBuilder.create()
                        .texOffs(88, 33)
                        .mirror()
                        .addBox(-2.0F, 0.0F, -2.0F, 4.0F, 9.0F, 4.0F, new CubeDeformation(0.29F))
                        .mirror(false),
                PartPose.offset(1.9F, 12.0F, 0.0F));
        rightLeg.addOrReplaceChild(
                "right_cloak",
                CubeListBuilder.create().texOffs(105, 32).addBox(-2.0F, 1.0F, -2.5F, 5.0F, 8.0F, 5.0F),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, 0.2094F));
        rightLeg.addOrReplaceChild(
                "right_tasset",
                CubeListBuilder.create().texOffs(25, 9).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(-1.55F, 2.95F, -2.5F, -0.1745F, 0.0F, 0.0349F));
        rightLeg.addOrReplaceChild(
                "right_tasset_2",
                CubeListBuilder.create().texOffs(25, 9).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(-1.62F, 4.95F, -2.5F, -0.1745F, 0.0F, 0.0349F));
        rightLeg.addOrReplaceChild(
                "right_tasset_3",
                CubeListBuilder.create().texOffs(25, 9).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(-1.69F, 6.95F, -2.5F, -0.1745F, 0.0F, 0.0349F));
        leftLeg.addOrReplaceChild(
                "left_cloak",
                CubeListBuilder.create()
                        .texOffs(105, 32)
                        .mirror()
                        .addBox(-3.0F, 1.0F, -2.5F, 5.0F, 8.0F, 5.0F)
                        .mirror(false),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, 0.0F, -0.2094F));
        leftLeg.addOrReplaceChild(
                "left_tasset",
                CubeListBuilder.create().texOffs(25, 12).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(1.6F, 2.95F, -2.5F, -0.1745F, 0.0F, -0.0349F));
        leftLeg.addOrReplaceChild(
                "left_tasset_2",
                CubeListBuilder.create().texOffs(25, 12).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(1.67F, 4.94F, -2.5F, -0.1745F, 0.0F, -0.0349F));
        leftLeg.addOrReplaceChild(
                "left_tasset_3",
                CubeListBuilder.create().texOffs(25, 12).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 2.0F, 1.0F),
                PartPose.offsetAndRotation(1.74F, 6.94F, -2.5F, -0.1745F, 0.0F, -0.0349F));
        return LayerDefinition.create(mesh, TEXTURE_WIDTH, TEXTURE_HEIGHT);
    }

    private static MeshDefinition createMesh() {
        MeshDefinition mesh = KnightArmorModel.emptyMesh();
        PartDefinition body = mesh.getRoot().getChild("body");
        KnightArmorModel.emptyChild(KnightArmorModel.emptyChild(body, "front"), "front_end");
        KnightArmorModel.emptyChild(KnightArmorModel.emptyChild(body, "back"), "back_end");
        return mesh;
    }
}

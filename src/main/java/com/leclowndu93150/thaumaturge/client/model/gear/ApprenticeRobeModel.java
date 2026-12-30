package com.leclowndu93150.thaumaturge.client.model.gear;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public final class ApprenticeRobeModel extends AbstractTTArmorModel {
    private static final int TEXTURE_WIDTH = 128;
    private static final int TEXTURE_HEIGHT = 128;

    public ApprenticeRobeModel(ModelPart root) {
        super(root);
    }

    public static LayerDefinition createChest() {
        MeshDefinition mesh = KnightArmorModel.emptyMesh();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild(
                "body",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-4.0F, 0.0F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.45F))
                        .texOffs(0, 17)
                        .addBox(-4.0F, -0.125F, -2.0F, 8.0F, 12.0F, 4.0F, new CubeDeformation(0.35F)),
                PartPose.ZERO);
        root.addOrReplaceChild(
                "right_arm",
                CubeListBuilder.create()
                        .texOffs(27, 9)
                        .addBox(-3.0F, -2.0F, -2.0F, 4.0F, 9.0F, 4.0F, new CubeDeformation(0.3F))
                        .texOffs(44, 15)
                        .mirror()
                        .addBox(-3.0F, 6.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.42F))
                        .mirror(false),
                PartPose.offset(-5.0F, 2.0F, 0.0F));
        root.addOrReplaceChild(
                "left_arm",
                CubeListBuilder.create()
                        .texOffs(27, 9)
                        .mirror()
                        .addBox(-1.0F, -2.0F, -2.0F, 4.0F, 9.0F, 4.0F, new CubeDeformation(0.3F))
                        .mirror(false)
                        .texOffs(44, 15)
                        .addBox(-1.0F, 6.0F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.42F)),
                PartPose.offset(5.0F, 2.0F, 0.0F));
        body.addOrReplaceChild(
                "collar",
                CubeListBuilder.create()
                        .texOffs(24, 0)
                        .addBox(-4.0F, -1.0F, -3.5F, 8.0F, 2.0F, 7.0F, new CubeDeformation(0.4F)),
                PartPose.offsetAndRotation(0.0F, 0.5F, 0.5F, 0.1745F, 0.0F, 0.0F));
        body.addOrReplaceChild(
                "lapel_left",
                CubeListBuilder.create().texOffs(48, 0).addBox(-1.0F, -2.0F, -1.0F, 2.0F, 3.0F, 1.0F),
                PartPose.offsetAndRotation(2.0F, 3.0F, -1.75F, 0.1745F, 0.0F, 0.1745F));
        body.addOrReplaceChild(
                "lapel_right",
                CubeListBuilder.create()
                        .texOffs(48, 0)
                        .mirror()
                        .addBox(-1.0F, -2.0F, -1.0F, 2.0F, 3.0F, 1.0F)
                        .mirror(false),
                PartPose.offsetAndRotation(-2.0F, 3.0F, -1.75F, 0.1745F, 0.0F, -0.1745F));
        return LayerDefinition.create(mesh, TEXTURE_WIDTH, TEXTURE_HEIGHT);
    }

    public static LayerDefinition createLegs() {
        MeshDefinition mesh = KnightArmorModel.emptyMesh();
        PartDefinition root = mesh.getRoot();
        PartDefinition body = root.addOrReplaceChild(
                "body",
                CubeListBuilder.create()
                        .texOffs(20, 36)
                        .addBox(-5.0F, 9.5F, -3.5F, 10.0F, 4.0F, 7.0F, new CubeDeformation(-0.5F)),
                PartPose.ZERO);
        PartDefinition rightLeg = root.addOrReplaceChild(
                "right_leg",
                CubeListBuilder.create()
                        .texOffs(27, 9)
                        .addBox(-2.025F, -0.05F, -2.0F, 4.0F, 9.0F, 4.0F, new CubeDeformation(0.3F)),
                PartPose.offset(-1.9F, 12.0F, 0.0F));
        PartDefinition leftLeg = root.addOrReplaceChild(
                "left_leg",
                CubeListBuilder.create()
                        .texOffs(27, 9)
                        .mirror()
                        .addBox(-1.975F, -0.05F, -2.0F, 4.0F, 9.0F, 4.0F, new CubeDeformation(0.29F))
                        .mirror(false),
                PartPose.offset(1.9F, 12.0F, 0.0F));
        body.addOrReplaceChild(
                "scroll_back",
                CubeListBuilder.create()
                        .texOffs(57, 31)
                        .addBox(-2.0F, -6.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(-1.2F)),
                PartPose.offsetAndRotation(3.0F, 11.5F, 3.0F, -0.3451F, 1.4144F, 0.0F));
        body.addOrReplaceChild(
                "scroll_front",
                CubeListBuilder.create()
                        .texOffs(57, 31)
                        .addBox(-2.0F, -6.0F, -2.0F, 4.0F, 12.0F, 4.0F, new CubeDeformation(-1.2F)),
                PartPose.offsetAndRotation(3.25F, 11.5F, -3.25F, 0.6858F, 1.4763F, -2.6495F));
        rightLeg.addOrReplaceChild(
                "right_tail",
                CubeListBuilder.create()
                        .texOffs(55, 0)
                        .mirror()
                        .addBox(-1.0F, -0.25F, -0.5F, 4.0F, 7.0F, 1.0F, new CubeDeformation(-0.2F))
                        .mirror(false),
                PartPose.offsetAndRotation(-1.06F, 0.57F, 2.25F, 0.0873F, 0.0F, 0.0F));
        rightLeg.addOrReplaceChild(
                "right_tail_hem",
                CubeListBuilder.create()
                        .texOffs(55, 8)
                        .mirror()
                        .addBox(0.0F, -0.225F, -0.55F, 3.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F))
                        .mirror(false)
                        .texOffs(56, 12)
                        .mirror()
                        .addBox(0.0F, 2.275F, -0.55F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.21F))
                        .mirror(false),
                PartPose.offsetAndRotation(-2.06F, 7.04F, 2.82F, 0.1745F, 0.0F, 0.0F));
        rightLeg.addOrReplaceChild(
                "right_skirt",
                CubeListBuilder.create()
                        .texOffs(26, 22)
                        .addBox(-2.0F, -3.0F, -3.0F, 4.0F, 6.0F, 5.0F, new CubeDeformation(0.1F)),
                PartPose.offsetAndRotation(-0.52F, 2.95F, 0.5F, 0.0F, 0.0F, 0.0436F));
        leftLeg.addOrReplaceChild(
                "left_skirt",
                CubeListBuilder.create()
                        .texOffs(26, 22)
                        .mirror()
                        .addBox(-2.0F, -3.0F, -3.0F, 4.0F, 6.0F, 5.0F, new CubeDeformation(0.1F))
                        .mirror(false),
                PartPose.offsetAndRotation(0.52F, 2.95F, 0.5F, 0.0F, 0.0F, -0.0436F));
        leftLeg.addOrReplaceChild(
                "left_tail",
                CubeListBuilder.create()
                        .texOffs(55, 0)
                        .addBox(-3.0F, -0.25F, -0.5F, 4.0F, 7.0F, 1.0F, new CubeDeformation(-0.2F)),
                PartPose.offsetAndRotation(1.06F, 0.57F, 2.25F, 0.0873F, 0.0F, 0.0F));
        leftLeg.addOrReplaceChild(
                "left_tail_hem",
                CubeListBuilder.create()
                        .texOffs(55, 8)
                        .addBox(-3.0F, -0.225F, -0.55F, 3.0F, 3.0F, 1.0F, new CubeDeformation(-0.2F))
                        .texOffs(56, 12)
                        .addBox(-2.0F, 2.275F, -0.55F, 2.0F, 2.0F, 1.0F, new CubeDeformation(-0.21F)),
                PartPose.offsetAndRotation(2.06F, 7.04F, 2.82F, 0.1745F, 0.0F, 0.0F));
        body.addOrReplaceChild(
                "pouch",
                CubeListBuilder.create().texOffs(45, 27).addBox(-7.05F, -2.575F, -0.25F, 5.0F, 4.0F, 2.0F),
                PartPose.offsetAndRotation(3.06F, 12.57F, 2.25F, 0.0873F, 0.0F, 0.0F));
        return LayerDefinition.create(mesh, TEXTURE_WIDTH, TEXTURE_HEIGHT);
    }

    public static LayerDefinition createFeet() {
        MeshDefinition mesh = KnightArmorModel.emptyMesh();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild(
                "right_leg",
                CubeListBuilder.create()
                        .texOffs(4, 33)
                        .addBox(-2.0F, 7.1F, -2.0F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.34F))
                        .texOffs(44, 21)
                        .mirror()
                        .addBox(-2.025F, 6.5F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.46F))
                        .mirror(false),
                PartPose.offset(-1.9F, 12.0F, 0.0F));
        root.addOrReplaceChild(
                "left_leg",
                CubeListBuilder.create()
                        .texOffs(44, 21)
                        .addBox(-1.975F, 6.5F, -2.0F, 4.0F, 2.0F, 4.0F, new CubeDeformation(0.45F))
                        .texOffs(4, 33)
                        .mirror()
                        .addBox(-2.0F, 7.1F, -2.0F, 4.0F, 5.0F, 4.0F, new CubeDeformation(0.33F))
                        .mirror(false),
                PartPose.offset(1.9F, 12.0F, 0.0F));
        return LayerDefinition.create(mesh, TEXTURE_WIDTH, TEXTURE_HEIGHT);
    }
}

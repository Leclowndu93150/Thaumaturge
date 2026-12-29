package com.leclowndu93150.thaumaturge.client.model.entity;

import com.leclowndu93150.thaumaturge.content.entity.construct.EntityTurretCrossbow;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.entity.vehicle.AbstractMinecart;

public final class AdvancedCrossbowModel extends HierarchicalModel<EntityTurretCrossbow> {
    private static final float SLOPE_TILT = -0.8F;
    private static final float SHIELD_TURN = 0.12F;
    private static final float PLATE_TILT = 0.22F;
    private static final float RAIL_TRAVEL = 1.33F;

    private final ModelPart root;
    private final CrossbowRig rig;
    private final ModelPart loader;

    public AdvancedCrossbowModel(ModelPart root) {
        super(RenderType::entityTranslucent);
        this.root = root;
        rig = new CrossbowRig(root);
        loader = root.getChild(CrossbowRig.AIM).getChild(CrossbowRig.LOADER);
    }

    @Override
    public ModelPart root() {
        return root;
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition aim = CrossbowRig.addTo(mesh.getRoot());
        aim.addOrReplaceChild(
                "body",
                CubeListBuilder.create()
                        .texOffs(8, 11)
                        .addBox(-2.0F, 0.0F, -6.0F, 4.0F, 2.0F, 18.0F)
                        .texOffs(0, 31)
                        .addBox(-2.0F, -5.0F, -6.0F, 4.0F, 5.0F, 9.0F)
                        .texOffs(44, 48)
                        .addBox(-4.0F, 0.5F, 9.5F, 8.0F, 1.0F, 1.0F)
                        .texOffs(52, 9)
                        .addBox(-1.5F, -4.5F, 3.0F, 3.0F, 4.5F, 3.0F)
                        .texOffs(0, 45)
                        .addBox(-2.5F, -2.0F, 7.0F, 5.0F, 2.0F, 5.0F)
                        .texOffs(52, 17)
                        .addBox(-1.5F, -4.5F, 8.0F, 3.0F, 2.5F, 3.0F),
                PartPose.ZERO);
        aim.addOrReplaceChild(
                "slope",
                CubeListBuilder.create().texOffs(52, 23).addBox(-1.25F, 0.0F, 0.0F, 2.5F, 2.0F, 3.5F),
                PartPose.offsetAndRotation(0.0F, -4.5F, 5.75F, SLOPE_TILT, 0.0F, 0.0F));
        PartDefinition loader = aim.addOrReplaceChild(CrossbowRig.LOADER, CubeListBuilder.create(), PartPose.ZERO);
        addSide(aim, loader, "_right", -1.0F);
        addSide(aim, loader, "_left", 1.0F);
        aim.addOrReplaceChild(
                "jar",
                CubeListBuilder.create().texOffs(40, 40).addBox(-2.0F, -5.5F, 7.5F, 4.0F, 3.5F, 4.0F),
                PartPose.ZERO);
        return LayerDefinition.create(mesh, CrossbowRig.TEXTURE_SIZE, CrossbowRig.TEXTURE_SIZE);
    }

    private static void addSide(PartDefinition aim, PartDefinition loader, String side, float sign) {
        aim.addOrReplaceChild(
                "grip" + side,
                CubeListBuilder.create().texOffs(0, 21).addBox(-0.75F, 0.25F, 9.25F, 1.5F, 1.5F, 1.5F),
                PartPose.offset(sign * 4.25F, 0.0F, 0.0F));
        aim.addOrReplaceChild(
                "lamp" + side,
                CubeListBuilder.create().texOffs(25, 9).addBox(-0.5F, -0.5F, 0.0F, 1.0F, 1.0F, 0.5F),
                PartPose.offset(sign * 1.5F, -1.0F, 12.0F));
        aim.addOrReplaceChild(
                "bracket" + side,
                CubeListBuilder.create().texOffs(32, 48).addBox(-2.5F, -4.25F, -6.5F, 4.5F, 2.0F, 1.5F),
                PartPose.offset(sign * 4.0F, 0.0F, 0.0F));
        aim.addOrReplaceChild(
                "bracket_end" + side,
                CubeListBuilder.create().texOffs(0, 13).addBox(-1.0F, -4.25F, -8.0F, 2.0F, 2.0F, 2.0F),
                PartPose.offset(sign * 5.0F, 0.0F, 0.0F));
        CubeListBuilder cap = CubeListBuilder.create().texOffs(0, 17).addBox(-1.0F, -4.0F, -3.5F, 2.0F, 2.5F, 1.5F);
        PartDefinition rail = loader.addOrReplaceChild(
                "rail" + side,
                CubeListBuilder.create().texOffs(40, 31).addBox(-0.75F, -3.75F, -3.0F, 1.5F, 2.0F, 7.0F),
                PartPose.offset(sign * 2.75F, 0.0F, 0.0F));
        rail.addOrReplaceChild("front", cap, PartPose.ZERO);
        rail.addOrReplaceChild("back", cap, PartPose.offset(0.0F, 0.0F, 6.0F));
        addShield(aim, side, sign);
    }

    private static void addShield(PartDefinition aim, String side, float sign) {
        PartDefinition shield = aim.addOrReplaceChild(
                "shield" + side,
                CubeListBuilder.create().texOffs(26, 31).addBox(-3.0F, -4.5F, -1.0F, 6.0F, 9.0F, 1.0F),
                PartPose.offsetAndRotation(sign * 5.25F, -1.25F, -8.0F, 0.0F, -sign * SHIELD_TURN, 0.0F));
        PartDefinition top = shield.addOrReplaceChild(
                "top",
                CubeListBuilder.create().texOffs(20, 46).addBox(-2.5F, -4.0F, -1.0F, 5.0F, 4.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, -4.25F, 0.25F, -PLATE_TILT, 0.0F, 0.0F));
        PartDefinition low = shield.addOrReplaceChild(
                "low",
                CubeListBuilder.create().texOffs(26, 41).addBox(-2.5F, 0.0F, -1.0F, 5.0F, 4.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, 4.25F, 0.25F, PLATE_TILT, 0.0F, 0.0F));
        addBolts(shield, "upper", 2.25F, -3.75F);
        addBolts(shield, "lower", 2.25F, 3.75F);
        addBolts(top, "edge", 1.75F, -3.25F);
        addBolts(low, "edge", 1.75F, 3.25F);
    }

    private static void addBolts(PartDefinition plate, String row, float x, float y) {
        CubeListBuilder bolt = CubeListBuilder.create().texOffs(17, 6).addBox(-0.5F, -0.5F, -0.5F, 1.0F, 1.0F, 0.5F);
        plate.addOrReplaceChild(row + "_bolt_right", bolt, PartPose.offset(-x, y, -1.0F));
        plate.addOrReplaceChild(row + "_bolt_left", bolt, PartPose.offset(x, y, -1.0F));
    }

    @Override
    public void setupAnim(
            EntityTurretCrossbow entity,
            float limbSwing,
            float limbSwingAmount,
            float ageInTicks,
            float netHeadYaw,
            float headPitch) {
        root.getAllParts().forEach(ModelPart::resetPose);
        float partialTicks = ageInTicks - entity.tickCount;
        float shot = entity.getShotProgress(partialTicks);
        rig.aimAt(CrossbowRig.headYaw(entity, partialTicks), headPitch);
        rig.showArrow(!entity.getMainHandItem().isEmpty());
        rig.flexBow(shot);
        rig.foldLegs(entity.getVehicle() instanceof AbstractMinecart);
        loader.z = -RAIL_TRAVEL * CrossbowRig.loaderStroke(shot, entity.getLoadProgress(partialTicks));
    }
}

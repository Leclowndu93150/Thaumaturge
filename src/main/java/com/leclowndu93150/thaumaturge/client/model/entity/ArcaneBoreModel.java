package com.leclowndu93150.thaumaturge.client.model.entity;

import com.leclowndu93150.thaumaturge.client.render.BoreDrillFx;
import com.leclowndu93150.thaumaturge.content.entity.construct.EntityArcaneBore;
import java.util.EnumSet;
import java.util.Set;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;

public final class ArcaneBoreModel extends HierarchicalModel<EntityArcaneBore> {
    protected final ModelPart root;

    @Override
    public ModelPart root() {
        return root;
    }

    private static final int TEXTURE_WIDTH = 64;
    private static final int TEXTURE_HEIGHT = 32;
    private static final Set<Direction> GLASS_SIDES = EnumSet.complementOf(EnumSet.of(Direction.NORTH));
    private static final int LEG_COUNT = 4;
    private static final float LEG_SPREAD = Mth.PI / 6.0F;
    private static final float SHOE_DISTANCE = 6.25F;
    private static final float CORE_BOB = 0.25F;
    private static final float CORE_PERIOD_TICKS = 40.0F;
    private static final float TIP_RECOIL = 0.25F;
    private static final float TIP_RECOIL_RATE = 1.2F;

    private final ModelPart base;
    private final ModelPart tip;
    private final ModelPart core;
    private final float tipRestZ;
    private final float coreRestY;

    public ArcaneBoreModel(ModelPart root) {
        super(RenderType::entityTranslucent);
        this.root = root;
        base = root.getChild("base");
        tip = base.getChild("tip");
        core = base.getChild("core");
        tipRestZ = tip.z;
        coreRestY = core.y;
    }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild(
                "hub",
                CubeListBuilder.create().texOffs(47, 0).addBox(-2.0F, 1.0F, -2.0F, 4.0F, 1.0F, 4.0F),
                PartPose.offset(0.0F, 12.0F, 0.0F));
        PartDefinition base = root.addOrReplaceChild(
                "base",
                CubeListBuilder.create()
                        .texOffs(8, 0)
                        .addBox(-3.0F, -6.0F, -3.0F, 6.0F, 6.0F, 6.0F)
                        .texOffs(8, 12)
                        .addBox(-1.5F, -4.5F, -4.0F, 3.0F, 3.0F, 1.0F)
                        .texOffs(42, 10)
                        .addBox(-1.0F, -4.0F, -6.5F, 2.0F, 2.0F, 2.5F)
                        .texOffs(47, 5)
                        .addBox(-2.0F, -5.0F, 3.0F, 4.0F, 4.0F, 1.0F),
                PartPose.offset(0.0F, 13.0F, 0.0F));
        base.addOrReplaceChild(
                "core",
                CubeListBuilder.create().texOffs(24, 12).addBox(-1.0F, -1.0F, -1.0F, 2.0F, 2.0F, 2.0F),
                PartPose.offset(0.0F, -3.0F, 5.75F));
        base.addOrReplaceChild(
                "tip",
                CubeListBuilder.create()
                        .texOffs(16, 12)
                        .addBox(-1.5F, -1.5F, -1.0F, 3.0F, 3.0F, 1.0F)
                        .texOffs(32, 8)
                        .addBox(-1.5F, -1.5F, -3.0F, 3.0F, 3.0F, 2.0F)
                        .texOffs(57, 5)
                        .addBox(-1.0F, -1.0F, -4.0F, 2.0F, 2.0F, 1.0F),
                PartPose.offset(0.0F, -3.0F, -6.0F));
        base.addOrReplaceChild(
                "dome",
                CubeListBuilder.create().texOffs(32, 0).addBox(-2.0F, -5.0F, 4.0F, 4.0F, 4.0F, 3.5F, GLASS_SIDES),
                PartPose.offset(0.0F, 0.0F, 0.0F));
        for (int side = 0; side < LEG_COUNT; side++) {
            float yaw = side * Mth.HALF_PI;
            root.addOrReplaceChild(
                    "leg" + side,
                    CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, 1.0F, -1.0F, 2.0F, 11.0F, 2.0F),
                    PartPose.offsetAndRotation(0.0F, 12.0F, 0.0F, LEG_SPREAD, yaw, 0.0F));
            root.addOrReplaceChild(
                    "shoe" + side,
                    CubeListBuilder.create().texOffs(51, 10).addBox(-1.25F, 10.5F, -1.25F, 2.5F, 1.5F, 2.5F),
                    PartPose.offset(Mth.sin(yaw) * SHOE_DISTANCE, 12.0F, Mth.cos(yaw) * SHOE_DISTANCE));
        }
        return LayerDefinition.create(mesh, TEXTURE_WIDTH, TEXTURE_HEIGHT);
    }

    public void setAim(float yawDegrees, float pitchDegrees) {
        base.yRot = yawDegrees * Mth.DEG_TO_RAD;
        base.xRot = pitchDegrees * Mth.DEG_TO_RAD;
    }

    public void animate(float ageInTicks, boolean digging, float beamSpinDegrees) {
        float phase = ageInTicks / CORE_PERIOD_TICKS * Mth.TWO_PI;
        core.y = coreRestY - Mth.sin(phase) * CORE_BOB;
        core.yRot = phase * 0.5F;
        tip.zRot = digging ? beamSpinDegrees * Mth.DEG_TO_RAD : 0.0F;
        tip.z = digging ? tipRestZ + Mth.sin(ageInTicks * TIP_RECOIL_RATE) * TIP_RECOIL : tipRestZ;
    }

    @Override
    public void setupAnim(
            EntityArcaneBore entity,
            float limbSwing,
            float limbSwingAmount,
            float ageInTicks,
            float netHeadYaw,
            float headPitch) {
        root.getAllParts().forEach(ModelPart::resetPose);
        float partialTicks = ageInTicks - entity.tickCount;
        setAim(netHeadYaw, headPitch);
        animate(
                ageInTicks,
                (entity.clientDiggingSmoothed() && entity.isActive() && entity.validInventory()),
                BoreDrillFx.beamSpin(entity.level().getGameTime(), partialTicks));
    }
}

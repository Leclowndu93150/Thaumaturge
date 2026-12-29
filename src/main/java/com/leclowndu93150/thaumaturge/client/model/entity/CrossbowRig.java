package com.leclowndu93150.thaumaturge.client.model.entity;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;

final class CrossbowRig {
    static final int TEXTURE_SIZE = 64;
    static final String AIM = "aim";
    static final String LOADER = "loader";

    private static final String LEG = "leg";
    private static final String SHOE = "shoe";
    private static final String ARROW = "arrow";
    private static final String BOW_RIGHT = "bow_right";
    private static final String BOW_LEFT = "bow_left";
    private static final String LIMB = "limb";
    private static final String NOCK = "nock";
    private static final String STRING = "string";
    private static final int LEG_COUNT = 4;
    private static final float LEG_Y = 12.0F;
    private static final float LEG_SPREAD = Mth.PI / 6.0F;
    private static final float SHOE_DISTANCE = 6.25F;
    private static final float CART_LEG_Y = 4.0F;
    private static final float CART_LEG_SPREAD = 0.1F;
    private static final float CART_SHOE_DISTANCE = 1.2F;
    private static final float ARM_SWEEP = 0.24F;
    private static final float LIMB_SWEEP = 0.26F;
    private static final float NOCK_SWEEP = 0.28F;
    private static final float STRING_DRAW = 0.476F;
    private static final float STRING_REST = Mth.PI + ARM_SWEEP + LIMB_SWEEP + NOCK_SWEEP + STRING_DRAW;
    private static final float ARM_RELAX = 0.14F;
    private static final float STRING_RELAX = 0.47F;
    private static final float RELEASE_END = 0.11F;
    private static final float DRAW_START = 0.42F;

    private final ModelPart aim;
    private final ModelPart arrow;
    private final ModelPart bowRight;
    private final ModelPart bowLeft;
    private final ModelPart stringRight;
    private final ModelPart stringLeft;
    private final ModelPart[] legs = new ModelPart[LEG_COUNT];
    private final ModelPart[] shoes = new ModelPart[LEG_COUNT];

    CrossbowRig(ModelPart root) {
        aim = root.getChild(AIM);
        arrow = aim.getChild(ARROW);
        bowRight = aim.getChild(BOW_RIGHT);
        bowLeft = aim.getChild(BOW_LEFT);
        stringRight = bowRight.getChild(LIMB).getChild(NOCK).getChild(STRING);
        stringLeft = bowLeft.getChild(LIMB).getChild(NOCK).getChild(STRING);
        for (int side = 0; side < LEG_COUNT; side++) {
            legs[side] = root.getChild(LEG + side);
            shoes[side] = root.getChild(SHOE + side);
        }
    }

    static PartDefinition addTo(PartDefinition root) {
        root.addOrReplaceChild(
                "hub",
                CubeListBuilder.create().texOffs(22, 0).addBox(-2.0F, 1.0F, -2.0F, 4.0F, 1.0F, 4.0F),
                PartPose.offset(0.0F, 11.0F, 0.0F));
        for (int side = 0; side < LEG_COUNT; side++) {
            float yaw = side * Mth.HALF_PI;
            root.addOrReplaceChild(
                    LEG + side,
                    CubeListBuilder.create().texOffs(0, 0).addBox(-1.0F, 1.0F, -1.0F, 2.0F, 11.0F, 2.0F),
                    PartPose.offsetAndRotation(0.0F, LEG_Y, 0.0F, LEG_SPREAD, yaw, 0.0F));
            root.addOrReplaceChild(
                    SHOE + side,
                    CubeListBuilder.create().texOffs(22, 5).addBox(-1.25F, 10.5F, -1.25F, 2.5F, 1.5F, 2.5F),
                    PartPose.offset(Mth.sin(yaw) * SHOE_DISTANCE, LEG_Y, Mth.cos(yaw) * SHOE_DISTANCE));
        }
        PartDefinition aim = root.addOrReplaceChild(
                AIM,
                CubeListBuilder.create()
                        .texOffs(8, 0)
                        .addBox(-2.5F, -1.5F, -6.75F, 5.0F, 3.5F, 2.0F)
                        .texOffs(38, 0)
                        .addBox(-1.5F, -1.25F, -8.75F, 3.0F, 3.0F, 2.0F),
                PartPose.offset(0.0F, 10.0F, 0.0F));
        aim.addOrReplaceChild(
                ARROW,
                CubeListBuilder.create()
                        .texOffs(41, 5)
                        .addBox(-0.25F, -5.25F, -3.0F, 0.5F, 0.5F, 2.5F)
                        .texOffs(40, 8)
                        .addBox(-0.75F, -5.25F, -4.5F, 1.5F, 0.5F, 1.5F)
                        .texOffs(32, 8)
                        .addBox(-0.75F, -5.25F, -0.5F, 1.5F, 0.5F, 2.5F),
                PartPose.ZERO);
        addRightBow(aim);
        addLeftBow(aim);
        return aim;
    }

    private static void addRightBow(PartDefinition aim) {
        PartDefinition bow = aim.addOrReplaceChild(
                BOW_RIGHT,
                CubeListBuilder.create().texOffs(48, 4).addBox(-3.5F, -1.0F, -0.75F, 4.0F, 2.0F, 1.5F),
                PartPose.offsetAndRotation(-2.25F, 0.0F, -5.75F, 0.0F, ARM_SWEEP, 0.0F));
        PartDefinition limb = bow.addOrReplaceChild(
                LIMB,
                CubeListBuilder.create().texOffs(8, 6).addBox(-3.0F, -0.75F, -0.5F, 3.5F, 1.5F, 1.0F),
                PartPose.offsetAndRotation(-3.5F, 0.0F, 0.0F, 0.0F, LIMB_SWEEP, 0.0F));
        PartDefinition nock = limb.addOrReplaceChild(
                NOCK,
                CubeListBuilder.create().texOffs(59, 4).addBox(-1.0F, -1.5F, -0.5F, 1.5F, 2.5F, 1.0F),
                PartPose.offsetAndRotation(-3.0F, 0.0F, 0.0F, 0.0F, NOCK_SWEEP, 0.0F));
        nock.addOrReplaceChild(
                STRING,
                CubeListBuilder.create().texOffs(8, 9).addBox(-8.0F, -0.25F, -0.25F, 8.0F, 0.5F, 0.5F),
                PartPose.offsetAndRotation(-0.5F, -1.0F, 0.0F, 0.0F, -STRING_REST, 0.0F));
    }

    private static void addLeftBow(PartDefinition aim) {
        PartDefinition bow = aim.addOrReplaceChild(
                BOW_LEFT,
                CubeListBuilder.create().texOffs(48, 0).addBox(-0.5F, -1.0F, -0.75F, 4.0F, 2.0F, 1.5F),
                PartPose.offsetAndRotation(2.25F, 0.0F, -5.75F, 0.0F, -ARM_SWEEP, 0.0F));
        PartDefinition limb = bow.addOrReplaceChild(
                LIMB,
                CubeListBuilder.create().texOffs(32, 5).addBox(-0.5F, -0.75F, -0.5F, 3.5F, 1.5F, 1.0F),
                PartPose.offsetAndRotation(3.5F, 0.0F, 0.0F, 0.0F, -LIMB_SWEEP, 0.0F));
        PartDefinition nock = limb.addOrReplaceChild(
                NOCK,
                CubeListBuilder.create().texOffs(59, 0).addBox(-0.5F, -1.5F, -0.5F, 1.5F, 2.5F, 1.0F),
                PartPose.offsetAndRotation(3.0F, 0.0F, 0.0F, 0.0F, -NOCK_SWEEP, 0.0F));
        nock.addOrReplaceChild(
                STRING,
                CubeListBuilder.create().texOffs(46, 8).addBox(0.0F, -0.25F, -0.25F, 8.0F, 0.5F, 0.5F),
                PartPose.offsetAndRotation(0.5F, -1.0F, 0.0F, 0.0F, STRING_REST, 0.0F));
    }

    void aimAt(float yawDegrees, float pitchDegrees) {
        aim.yRot = yawDegrees * Mth.DEG_TO_RAD;
        aim.xRot = pitchDegrees * Mth.DEG_TO_RAD;
    }

    static float headYaw(LivingEntity entity, float partialTicks) {
        return Mth.rotLerp(partialTicks, entity.yHeadRotO, entity.yHeadRot);
    }

    void showArrow(boolean loaded) {
        arrow.visible = loaded;
    }

    void flexBow(float shot) {
        float slack = slack(shot);
        float arms = ARM_RELAX * slack;
        float strings = arms + STRING_RELAX * slack;
        bowRight.yRot = ARM_SWEEP - arms;
        bowLeft.yRot = arms - ARM_SWEEP;
        stringRight.yRot = strings - STRING_REST;
        stringLeft.yRot = STRING_REST - strings;
    }

    void foldLegs(boolean ridingMinecart) {
        float height = ridingMinecart ? CART_LEG_Y : LEG_Y;
        float spread = ridingMinecart ? CART_LEG_SPREAD : LEG_SPREAD;
        float reach = ridingMinecart ? CART_SHOE_DISTANCE : SHOE_DISTANCE;
        for (int side = 0; side < LEG_COUNT; side++) {
            float yaw = side * Mth.HALF_PI;
            legs[side].y = height;
            legs[side].xRot = spread;
            shoes[side].setPos(Mth.sin(yaw) * reach, height, Mth.cos(yaw) * reach);
        }
    }

    static float loaderStroke(float shot, float load) {
        float redraw = shot > DRAW_START ? Mth.sin(drawn(shot) * Mth.PI) : 0.0F;
        return Math.max(redraw, Mth.sin(load * Mth.PI));
    }

    private static float slack(float shot) {
        if (shot <= 0.0F) {
            return 0.0F;
        }
        if (shot < RELEASE_END) {
            float left = 1.0F - shot / RELEASE_END;
            return 1.0F - left * left * left;
        }
        return shot < DRAW_START ? 1.0F : 1.0F - drawn(shot);
    }

    private static float drawn(float shot) {
        return 0.5F - 0.5F * Mth.cos((shot - DRAW_START) / (1.0F - DRAW_START) * Mth.PI);
    }
}

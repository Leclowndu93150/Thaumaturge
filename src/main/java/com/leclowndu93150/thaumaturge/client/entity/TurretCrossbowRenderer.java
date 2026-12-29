package com.leclowndu93150.thaumaturge.client.entity;

import com.leclowndu93150.thaumaturge.TTIds;
import com.leclowndu93150.thaumaturge.client.model.entity.AdvancedCrossbowModel;
import com.leclowndu93150.thaumaturge.client.model.entity.CrossbowModel;
import com.leclowndu93150.thaumaturge.content.entity.construct.EntityTurretCrossbow;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

public final class TurretCrossbowRenderer extends MobRenderer<EntityTurretCrossbow, EntityModel<EntityTurretCrossbow>> {
    private static final ResourceLocation BASIC_TEXTURE = TTIds.rl("textures/entity/crossbow.png");
    private static final ResourceLocation ADVANCED_TEXTURE = TTIds.rl("textures/entity/crossbow_advanced.png");
    private static final float SHADOW = 0.5F;

    private final ResourceLocation texture;

    private TurretCrossbowRenderer(
            EntityRendererProvider.Context context, EntityModel<EntityTurretCrossbow> model, ResourceLocation texture) {
        super(context, model, SHADOW);
        this.texture = texture;
    }

    public static TurretCrossbowRenderer basic(EntityRendererProvider.Context context) {
        return new TurretCrossbowRenderer(
                context, new CrossbowModel(context.bakeLayer(TTModelLayers.TURRET_CROSSBOW)), BASIC_TEXTURE);
    }

    public static TurretCrossbowRenderer advanced(EntityRendererProvider.Context context) {
        return new TurretCrossbowRenderer(
                context,
                new AdvancedCrossbowModel(context.bakeLayer(TTModelLayers.TURRET_CROSSBOW_ADVANCED)),
                ADVANCED_TEXTURE);
    }

    @Override
    protected void setupRotations(
            EntityTurretCrossbow entity,
            PoseStack poseStack,
            float bob,
            float bodyYaw,
            float partialTick,
            float scale) {
        super.setupRotations(entity, poseStack, bob, 0.0F, partialTick, scale);
    }

    @Override
    public ResourceLocation getTextureLocation(EntityTurretCrossbow entity) {
        return texture;
    }
}

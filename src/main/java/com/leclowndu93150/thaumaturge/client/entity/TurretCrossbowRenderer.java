package com.leclowndu93150.thaumaturge.client.entity;

import com.leclowndu93150.thaumaturge.TTIds;
import com.leclowndu93150.thaumaturge.client.model.entity.AdvancedCrossbowModel;
import com.leclowndu93150.thaumaturge.client.model.entity.CrossbowModel;
import com.leclowndu93150.thaumaturge.content.entity.construct.EntityTurretCrossbow;
import com.leclowndu93150.thaumaturge.content.entity.construct.EntityTurretCrossbowAdvanced;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.vehicle.minecart.AbstractMinecart;

public final class TurretCrossbowRenderer<T extends EntityTurretCrossbow> extends MobRenderer<T, TurretCrossbowRenderState, EntityModel<TurretCrossbowRenderState>> {
    private static final Identifier BASIC_TEXTURE = TTIds.rl("textures/entity/crossbow.png");
    private static final Identifier ADVANCED_TEXTURE = TTIds.rl("textures/entity/crossbow_advanced.png");
    private static final float SHADOW = 0.5F;

    private final Identifier texture;

    private TurretCrossbowRenderer(EntityRendererProvider.Context context, EntityModel<TurretCrossbowRenderState> model, Identifier texture) {
        super(context, model, SHADOW);
        this.texture = texture;
    }

    public static TurretCrossbowRenderer<EntityTurretCrossbow> basic(EntityRendererProvider.Context context) {
        return new TurretCrossbowRenderer<>(context, new CrossbowModel(context.bakeLayer(TTModelLayers.TURRET_CROSSBOW)), BASIC_TEXTURE);
    }

    public static TurretCrossbowRenderer<EntityTurretCrossbowAdvanced> advanced(EntityRendererProvider.Context context) {
        return new TurretCrossbowRenderer<>(context, new AdvancedCrossbowModel(context.bakeLayer(TTModelLayers.TURRET_CROSSBOW_ADVANCED)), ADVANCED_TEXTURE);
    }

    @Override
    public Identifier getTextureLocation(TurretCrossbowRenderState renderState) {
        return texture;
    }

    @Override
    public TurretCrossbowRenderState createRenderState() {
        return new TurretCrossbowRenderState();
    }

    @Override
    public void extractRenderState(T entity, TurretCrossbowRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.bodyRot = 0.0F;
        state.yRot = Mth.wrapDegrees(Mth.rotLerp(partialTicks, entity.yHeadRotO, entity.yHeadRot));
        state.shotProgress = entity.getShotProgress(partialTicks);
        state.loadProgress = entity.getLoadProgress(partialTicks);
        state.loaded = !entity.getMainHandItem().isEmpty();
        state.ridingMinecart = entity.getVehicle() instanceof AbstractMinecart;
    }
}

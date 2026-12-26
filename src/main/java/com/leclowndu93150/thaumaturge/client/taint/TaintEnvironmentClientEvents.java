package com.leclowndu93150.thaumaturge.client.taint;

import com.leclowndu93150.thaumaturge.TTIds;
import com.leclowndu93150.thaumaturge.client.render.FogPlanes;
import com.leclowndu93150.thaumaturge.config.ThaumaturgeClientConfig;
import com.leclowndu93150.thaumaturge.data.worldgen.biome.TTBiomes;
import com.leclowndu93150.thaumaturge.network.ClientboundTaintEnvironmentPayload;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.world.level.material.FogType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.ViewportEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;

@EventBusSubscriber(modid = TTIds.MODID, value = Dist.CLIENT)
public final class TaintEnvironmentClientEvents {
    private static final int PLAIN_WATER_FOG = 0xFF050533;
    private static final float FOG_FULL_PRESSURE = 0.4F;
    private static final float MAX_FOG_INTENSITY = 0.95F;
    private static final float FOG_NEAR_PLANE = 2.0F;
    private static final float FOG_FAR_PLANE = 28.0F;

    private TaintEnvironmentClientEvents() {}

    public static void handle(ClientboundTaintEnvironmentPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> TaintEnvironmentHolder.accept(payload.pressure()));
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        TaintEnvironmentHolder.tick();
    }

    @SubscribeEvent
    public static void onRenderFog(ViewportEvent.RenderFog event) {
        float pressure = TaintEnvironmentHolder.pressure();
        if (pressure > 0.0F && ThaumaturgeClientConfig.taintEnvironmentFog()) {
            FogPlanes.pullToward(event.getFogData(), Mth.clamp(pressure / FOG_FULL_PRESSURE, 0.0F, MAX_FOG_INTENSITY), FOG_NEAR_PLANE, FOG_FAR_PLANE);
        }
    }

    @SubscribeEvent
    public static void onComputeFogColor(ViewportEvent.ComputeFogColor event) {
        ClientLevel level = Minecraft.getInstance().level;
        if (level == null || ThaumaturgeClientConfig.taintedLandsWaterFog() || event.getCamera().getFluidInCamera() != FogType.WATER
                || !level.getBiome(event.getCamera().blockPosition()).is(TTBiomes.TAINTED_LANDS)) {
            return;
        }
        event.setRed(ARGB.redFloat(PLAIN_WATER_FOG));
        event.setGreen(ARGB.greenFloat(PLAIN_WATER_FOG));
        event.setBlue(ARGB.blueFloat(PLAIN_WATER_FOG));
    }

    @SubscribeEvent
    public static void onLoggingOut(ClientPlayerNetworkEvent.LoggingOut event) {
        TaintEnvironmentHolder.reset();
    }
}

package com.leclowndu93150.thaumaturge.client.taint;

import com.leclowndu93150.thaumaturge.TTIds;
import com.leclowndu93150.thaumaturge.client.render.FogPlanes;
import com.leclowndu93150.thaumaturge.config.ThaumaturgeClientConfig;
import com.leclowndu93150.thaumaturge.content.particle.TaintFumeParticleOptions;
import com.leclowndu93150.thaumaturge.data.worldgen.biome.TTBiomes;
import net.minecraft.client.Minecraft;
import net.minecraft.util.FastColor.ARGB32;
import net.minecraft.util.Mth;
import net.minecraft.world.level.material.FogType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.ViewportEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;

@EventBusSubscriber(value = Dist.CLIENT, modid = TTIds.MODID)
public final class TaintEnvironmentClientEvents {
    private static final int FUME_COLOR = ARGB32.color(0xD0, 0x75, 0x18, 0x91);
    private static final float FOG_NEAR_PLANE = 2.0F;
    private static final float FOG_FAR_PLANE = 28.0F;
    private static final int DEFAULT_WATER_FOG_COLOR = 0x050533;

    private TaintEnvironmentClientEvents() {}

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        TaintEnvironmentClientState.tick();
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null || minecraft.player == null || minecraft.isPaused()) {
            return;
        }
        float pressure = TaintEnvironmentClientState.pressure();
        if (pressure < 0.3F || minecraft.level.random.nextFloat() > pressure * 0.12F) {
            return;
        }
        double x = minecraft.player.getX() + minecraft.level.random.nextInt(17) - 8;
        double y = minecraft.player.getY() + minecraft.level.random.nextInt(7) - 2;
        double z = minecraft.player.getZ() + minecraft.level.random.nextInt(17) - 8;
        minecraft.level.addParticle(new TaintFumeParticleOptions(FUME_COLOR, 0.7F), x, y, z, 0.0, 0.01, 0.0);
    }

    @SubscribeEvent
    public static void onFog(ViewportEvent.RenderFog event) {
        if (!ThaumaturgeClientConfig.taintEnvironmentFog()) {
            return;
        }
        float pressure = TaintEnvironmentClientState.pressure();
        if (pressure <= 0.0F) {
            return;
        }
        float intensity = Mth.clamp(pressure / 0.4F, 0.0F, 0.95F);
        FogPlanes.pullToward(event, intensity, FOG_NEAR_PLANE, FOG_FAR_PLANE);
    }

    @SubscribeEvent
    public static void onComputeFogColor(ViewportEvent.ComputeFogColor event) {
        if (ThaumaturgeClientConfig.taintedLandsWaterFog()) {
            return;
        }
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null
                || event.getCamera().getFluidInCamera() != FogType.WATER
                || !minecraft
                        .level
                        .getBiome(event.getCamera().getBlockPosition())
                        .is(TTBiomes.TAINTED_LANDS)) {
            return;
        }
        event.setRed(((DEFAULT_WATER_FOG_COLOR >> 16) & 0xFF) / 255.0F);
        event.setGreen(((DEFAULT_WATER_FOG_COLOR >> 8) & 0xFF) / 255.0F);
        event.setBlue((DEFAULT_WATER_FOG_COLOR & 0xFF) / 255.0F);
    }

    @SubscribeEvent
    public static void onLogout(PlayerEvent.PlayerLoggedOutEvent event) {
        TaintEnvironmentClientState.reset();
    }
}

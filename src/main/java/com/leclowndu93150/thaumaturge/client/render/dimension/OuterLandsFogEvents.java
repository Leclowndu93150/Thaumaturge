package com.leclowndu93150.thaumaturge.client.render.dimension;

import com.leclowndu93150.thaumaturge.TTIds;
import com.leclowndu93150.thaumaturge.config.ThaumaturgeClientConfig;
import com.leclowndu93150.thaumaturge.content.eldritch.OuterLands;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.world.level.material.FogType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ViewportEvent;

@EventBusSubscriber(modid = TTIds.MODID, value = Dist.CLIENT)
public final class OuterLandsFogEvents {
    private OuterLandsFogEvents() {}

    @SubscribeEvent
    public static void onRenderFog(ViewportEvent.RenderFog event) {
        ClientLevel level = Minecraft.getInstance().level;
        if (level == null || ThaumaturgeClientConfig.outerLandsFog() || event.getType() != FogType.ATMOSPHERIC || level.dimension() != OuterLands.DIMENSION) {
            return;
        }
        FogData fog = event.getFogData();
        fog.environmentalStart = fog.renderDistanceStart;
        fog.environmentalEnd = fog.renderDistanceEnd;
    }
}

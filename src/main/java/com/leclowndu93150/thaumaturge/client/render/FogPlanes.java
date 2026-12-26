package com.leclowndu93150.thaumaturge.client.render;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.util.Mth;
import net.neoforged.neoforge.client.event.ViewportEvent;

public final class FogPlanes {
    private static final float MAX_SANE_FOG_PLANE = 4096.0F;
    private static final float FALLBACK_FAR_PLANE = 512.0F;
    private static final float FALLBACK_NEAR_PLANE = 256.0F;

    private FogPlanes() {}

    public static void pullToward(ViewportEvent.RenderFog event, float intensity, float near, float far) {
        float currentFar = Math.min(event.getFarPlaneDistance(), RenderSystem.getShaderFogEnd());
        float currentNear = Math.min(event.getNearPlaneDistance(), RenderSystem.getShaderFogStart());
        event.setFarPlaneDistance(closer(currentFar, FALLBACK_FAR_PLANE, intensity, far));
        event.setNearPlaneDistance(closer(currentNear, FALLBACK_NEAR_PLANE, intensity, near));
        event.setCanceled(true);
    }

    private static float closer(float plane, float fallback, float intensity, float target) {
        return Math.min(plane, Mth.lerp(intensity, usable(plane, fallback), target));
    }

    private static float usable(float plane, float fallback) {
        return !Float.isFinite(plane) || plane > MAX_SANE_FOG_PLANE ? fallback : plane;
    }
}

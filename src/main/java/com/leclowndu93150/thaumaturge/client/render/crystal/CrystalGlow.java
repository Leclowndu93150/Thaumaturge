package com.leclowndu93150.thaumaturge.client.render.crystal;

import net.minecraft.client.Minecraft;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.common.NeoForgeConfig;

public final class CrystalGlow {
    private static final String SODIUM = "sodium";
    private static final String EMBEDDIUM = "embeddium";

    private CrystalGlow() {}

    public static boolean blendsSmoothly() {
        return Minecraft.useAmbientOcclusion() && (lightPipelineReplaced() || neoForgePipeline());
    }

    private static boolean lightPipelineReplaced() {
        return ModList.get().isLoaded(SODIUM) || ModList.get().isLoaded(EMBEDDIUM);
    }

    private static boolean neoForgePipeline() {
        return NeoForgeConfig.CLIENT.experimentalForgeLightPipelineEnabled.getAsBoolean();
    }
}

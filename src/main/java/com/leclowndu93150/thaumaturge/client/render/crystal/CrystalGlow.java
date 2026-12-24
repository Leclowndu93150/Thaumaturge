package com.leclowndu93150.thaumaturge.client.render.crystal;

import net.minecraft.client.Minecraft;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.client.config.NeoForgeClientConfig;

public final class CrystalGlow {
    private static final String SODIUM = "sodium";

    private CrystalGlow() {}

    public static boolean blendsSmoothly() {
        return Minecraft.getInstance().options.ambientOcclusion().get() && (ModList.get().isLoaded(SODIUM) || NeoForgeClientConfig.INSTANCE.enhancedLighting.getAsBoolean());
    }
}

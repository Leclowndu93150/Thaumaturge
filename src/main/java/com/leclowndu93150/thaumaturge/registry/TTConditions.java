package com.leclowndu93150.thaumaturge.registry;

import com.leclowndu93150.thaumaturge.TTIds;
import com.leclowndu93150.thaumaturge.config.BiomeGenerationCondition;
import com.mojang.serialization.MapCodec;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.conditions.ICondition;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public final class TTConditions {
    public static final DeferredRegister<MapCodec<? extends ICondition>> CONDITIONS = DeferredRegister.create(NeoForgeRegistries.Keys.CONDITION_CODECS, TTIds.MODID);

    public static final DeferredHolder<MapCodec<? extends ICondition>, MapCodec<BiomeGenerationCondition>> BIOME_GENERATION = CONDITIONS.register("biome_generation",
            () -> BiomeGenerationCondition.CODEC);

    private TTConditions() {}

    public static void register(IEventBus bus) {
        CONDITIONS.register(bus);
    }
}

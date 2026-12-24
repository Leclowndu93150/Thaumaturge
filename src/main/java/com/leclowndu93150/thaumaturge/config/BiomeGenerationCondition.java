package com.leclowndu93150.thaumaturge.config;

import com.mojang.serialization.MapCodec;
import net.neoforged.neoforge.common.conditions.ICondition;

public record BiomeGenerationCondition(GeneratedBiome biome) implements ICondition {
    public static final MapCodec<BiomeGenerationCondition> CODEC = GeneratedBiome.CODEC.fieldOf("biome").xmap(BiomeGenerationCondition::new, BiomeGenerationCondition::biome);

    @Override
    public boolean test(IContext context) {
        return biome.enabled();
    }

    @Override
    public MapCodec<? extends ICondition> codec() {
        return CODEC;
    }
}

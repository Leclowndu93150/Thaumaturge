package com.leclowndu93150.thaumaturge.config;

import com.mojang.serialization.Codec;
import net.minecraft.util.StringRepresentable;
import net.neoforged.neoforge.common.ModConfigSpec;

public enum GeneratedBiome implements StringRepresentable {
    MAGICAL_FOREST("magical_forest", ThaumaturgeCommonConfig.GENERATE_MAGICAL_FOREST), MAGICAL_FOREST_CAVES("magical_forest_caves",
            ThaumaturgeCommonConfig.GENERATE_MAGICAL_FOREST_CAVES), TAINTED_LANDS("tainted_lands", ThaumaturgeCommonConfig.GENERATE_TAINTED_LANDS);

    public static final Codec<GeneratedBiome> CODEC = StringRepresentable.fromEnum(GeneratedBiome::values);

    private final String name;
    private final ModConfigSpec.BooleanValue toggle;

    GeneratedBiome(String name, ModConfigSpec.BooleanValue toggle) {
        this.name = name;
        this.toggle = toggle;
    }

    public boolean enabled() {
        return toggle.get();
    }

    @Override
    public String getSerializedName() {
        return name;
    }
}

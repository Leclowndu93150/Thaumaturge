package com.leclowndu93150.thaumaturge.content.essentia.smeltery;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

/**
 * How an essentia smelter works, from the block data map {@code thaumaturge:smelter_stats}.
 *
 * @param smeltInterval the ticks between two hand-overs of essentia to the alembics
 * @param efficiency    the chance for each essentia point to be kept instead of turning into flux
 * @param capacity      the essentia points the smelter can hold
 * @param bonus         the chance for each kept essentia point to give one more
 */
public record SmelterStats(int smeltInterval, float efficiency, int capacity, float bonus) {
    public static final int DEFAULT_CAPACITY = 256;
    public static final float DEFAULT_BONUS = 0.0F;
    public static final SmelterStats DEFAULT = new SmelterStats(15, 0.8F);

    public static final Codec<SmelterStats> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                    Codec.intRange(1, Integer.MAX_VALUE)
                            .fieldOf("smelt_interval")
                            .forGetter(SmelterStats::smeltInterval),
                    Codec.floatRange(0.0F, 1.0F).fieldOf("efficiency").forGetter(SmelterStats::efficiency),
                    Codec.intRange(1, 1_000_000)
                            .optionalFieldOf("capacity", DEFAULT_CAPACITY)
                            .forGetter(SmelterStats::capacity),
                    Codec.floatRange(0.0F, 1.0F)
                            .optionalFieldOf("bonus", DEFAULT_BONUS)
                            .forGetter(SmelterStats::bonus))
            .apply(instance, SmelterStats::new));

    public SmelterStats(int smeltInterval, float efficiency) {
        this(smeltInterval, efficiency, DEFAULT_CAPACITY, DEFAULT_BONUS);
    }
}

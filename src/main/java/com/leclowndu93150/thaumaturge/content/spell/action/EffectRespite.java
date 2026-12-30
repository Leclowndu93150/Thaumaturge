package com.leclowndu93150.thaumaturge.content.spell.action;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;

public final class EffectRespite {
    private final Map<Holder<MobEffect>, Long> endsAt = new HashMap<>();

    public boolean protectsFrom(Holder<MobEffect> effect, long gameTime) {
        return gameTime < endsAt.getOrDefault(effect, 0L);
    }

    public void begin(Holder<MobEffect> effect, long end) {
        endsAt.put(effect, end);
    }
}

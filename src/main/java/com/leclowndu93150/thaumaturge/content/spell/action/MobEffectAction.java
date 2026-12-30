package com.leclowndu93150.thaumaturge.content.spell.action;

import com.leclowndu93150.thaumaturge.api.spell.affinity.ActionContext;
import com.leclowndu93150.thaumaturge.api.spell.affinity.SpellAction;
import com.leclowndu93150.thaumaturge.api.spell.affinity.SpellActionType;
import com.leclowndu93150.thaumaturge.registry.TTAttachments;
import com.leclowndu93150.thaumaturge.registry.TTSpellActions;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;

public record MobEffectAction(
        Holder<MobEffect> effect,
        float ticks,
        float perDuration,
        float amplifier,
        float perPower,
        int maxAmplifier,
        float chance,
        int respite)
        implements SpellAction {
    public static final MapCodec<MobEffectAction> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
                    MobEffect.CODEC.fieldOf("effect").forGetter(MobEffectAction::effect),
                    Codec.FLOAT.optionalFieldOf("ticks", 0.0F).forGetter(MobEffectAction::ticks),
                    Codec.FLOAT.optionalFieldOf("per_duration", 20.0F).forGetter(MobEffectAction::perDuration),
                    Codec.FLOAT.optionalFieldOf("amplifier", 0.0F).forGetter(MobEffectAction::amplifier),
                    Codec.FLOAT.optionalFieldOf("per_power", 0.0F).forGetter(MobEffectAction::perPower),
                    Codec.INT.optionalFieldOf("max_amplifier", 4).forGetter(MobEffectAction::maxAmplifier),
                    Codec.floatRange(0.0F, 1.0F).optionalFieldOf("chance", 1.0F).forGetter(MobEffectAction::chance),
                    Codec.INT.optionalFieldOf("respite", 0).forGetter(MobEffectAction::respite))
            .apply(i, MobEffectAction::new));

    public MobEffectAction(
            Holder<MobEffect> effect,
            float ticks,
            float perDuration,
            float amplifier,
            float perPower,
            int maxAmplifier,
            float chance) {
        this(effect, ticks, perDuration, amplifier, perPower, maxAmplifier, chance, 0);
    }

    @Override
    public SpellActionType<?> type() {
        return TTSpellActions.MOB_EFFECT.get();
    }

    @Override
    public void apply(ActionContext ctx) {
        if (chance < 1.0F && ctx.cast().random().nextFloat() >= chance) {
            return;
        }
        ActionTargets.living(ctx).ifPresent(living -> {
            int duration = Math.round(ActionTargets.lasting(ticks, perDuration, ctx));
            int level = Mth.clamp(Mth.floor(ActionTargets.magnitude(amplifier, perPower, ctx)), 0, maxAmplifier);
            if (duration <= 0 || respite > 0 && !startRespite(living, duration)) {
                return;
            }
            living.addEffect(
                    new MobEffectInstance(effect, duration, level), ctx.cast().caster());
        });
    }

    private boolean startRespite(LivingEntity target, int duration) {
        EffectRespite respites = target.getData(TTAttachments.EFFECT_RESPITE);
        long now = target.level().getGameTime();
        if (respites.protectsFrom(effect, now)) {
            return false;
        }
        respites.begin(effect, now + duration + respite);
        return true;
    }
}

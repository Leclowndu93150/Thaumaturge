package com.leclowndu93150.thaumaturge.content.spell.casting;

import com.leclowndu93150.thaumaturge.registry.TTAttributes;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import org.jspecify.annotations.Nullable;

public final class SpellAttributes {
    private SpellAttributes() {}

    public static float damage(@Nullable Entity caster, float amount) {
        return amount * (1.0F + bonus(caster, TTAttributes.SPELL_DAMAGE));
    }

    public static int cooldown(@Nullable Entity caster, int ticks) {
        return Math.round(ticks * (1.0F - bonus(caster, TTAttributes.SPELL_COOLDOWN_REDUCTION)));
    }

    private static float bonus(@Nullable Entity caster, Holder<Attribute> attribute) {
        AttributeInstance instance = caster instanceof LivingEntity living ? living.getAttribute(attribute) : null;
        return instance == null ? 0.0F : (float) instance.getValue();
    }
}

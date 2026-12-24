package com.leclowndu93150.thaumaturge.content.spell.action;

import com.leclowndu93150.thaumaturge.api.spell.affinity.ActionContext;
import com.leclowndu93150.thaumaturge.api.spell.affinity.SpellAction;
import com.leclowndu93150.thaumaturge.api.spell.affinity.SpellActionType;
import com.leclowndu93150.thaumaturge.registry.TTSpellActions;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.phys.Vec3;

public record KnockbackAction(float base, float perPower, float lift, boolean pull) implements SpellAction {
    public static final MapCodec<KnockbackAction> CODEC = RecordCodecBuilder.mapCodec(i -> i
            .group(Codec.FLOAT.optionalFieldOf("base", 0.4F).forGetter(KnockbackAction::base), Codec.FLOAT.optionalFieldOf("per_power", 0.2F).forGetter(KnockbackAction::perPower),
                    Codec.FLOAT.optionalFieldOf("lift", 0.2F).forGetter(KnockbackAction::lift), Codec.BOOL.optionalFieldOf("pull", false).forGetter(KnockbackAction::pull))
            .apply(i, KnockbackAction::new));

    private static final float MAX_STRENGTH = 3.0F;

    @Override
    public SpellActionType<?> type() {
        return TTSpellActions.KNOCKBACK.get();
    }

    @Override
    public void apply(ActionContext ctx) {
        Entity entity = ActionTargets.entity(ctx).orElse(null);
        if (entity == null || entity == ctx.cast().caster() && !pull) {
            return;
        }
        float strength = Math.min(MAX_STRENGTH, ActionTargets.magnitude(base, perPower, ctx));
        if (entity instanceof LivingEntity living) {
            strength *= (float) Math.max(0.0, 1.0 - living.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE));
        }
        Vec3 heading = ctx.target().direction();
        Vec3 horizontal = new Vec3(heading.x, 0.0, heading.z);
        if (horizontal.lengthSqr() > 0.0) {
            horizontal = horizontal.normalize();
        }
        Vec3 push = horizontal.scale(pull ? -strength : strength).add(0.0, lift * strength, 0.0);
        entity.setDeltaMovement(capped(entity.getDeltaMovement(), push));
        entity.hurtMarked = true;
    }

    private Vec3 capped(Vec3 current, Vec3 push) {
        Vec3 next = current.add(push);
        double limit = Math.max(MAX_STRENGTH, current.horizontalDistance());
        double speed = next.horizontalDistance();
        double scale = speed > limit ? limit / speed : 1.0;
        double rise = push.y > 0.0 ? Math.min(next.y, Math.max(current.y, lift * MAX_STRENGTH)) : next.y;
        return new Vec3(next.x * scale, rise, next.z * scale);
    }
}

package com.leclowndu93150.thaumaturge.content.spell.action;

import com.leclowndu93150.thaumaturge.api.spell.affinity.ActionContext;
import com.leclowndu93150.thaumaturge.api.spell.affinity.SpellAction;
import com.leclowndu93150.thaumaturge.api.spell.affinity.SpellActionType;
import com.leclowndu93150.thaumaturge.content.spell.delivery.SelfHitResult;
import com.leclowndu93150.thaumaturge.registry.TTSpellActions;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public record LaunchAction(float base, float perPower, float max) implements SpellAction {
    public static final MapCodec<LaunchAction> CODEC = RecordCodecBuilder.mapCodec(i -> i.group(
                    Codec.FLOAT.optionalFieldOf("base", 0.6F).forGetter(LaunchAction::base),
                    Codec.FLOAT.optionalFieldOf("per_power", 0.2F).forGetter(LaunchAction::perPower),
                    Codec.FLOAT.optionalFieldOf("max", 1.6F).forGetter(LaunchAction::max))
            .apply(i, LaunchAction::new));

    private static final double GROUND_LIFT = 0.35;

    @Override
    public SpellActionType<?> type() {
        return TTSpellActions.LAUNCH.get();
    }

    @Override
    public void apply(ActionContext ctx) {
        if (!(ctx.target().hit() instanceof SelfHitResult self)
                || !(self.getEntity() instanceof Player caster)
                || !canLaunch(caster)) {
            return;
        }
        float speed = Math.min(max, ActionTargets.magnitude(base, perPower, ctx));
        Vec3 current = caster.getDeltaMovement();
        Vec3 next = new Vec3(current.x, Math.max(0.0, current.y), current.z)
                .add(ctx.target().direction().scale(speed));
        double limit = Math.max(speed, current.length());
        if (next.length() > limit) {
            next = next.normalize().scale(limit);
        }
        if (caster.onGround()) {
            next = new Vec3(next.x, Math.max(GROUND_LIFT, next.y), next.z);
        }
        caster.setDeltaMovement(next);
        caster.hurtMarked = true;
        caster.currentImpulseImpactPos = caster.position();
        caster.setIgnoreFallDamageFromCurrentImpulse(true);
    }

    private static boolean canLaunch(Player caster) {
        return caster.onGround() || caster.isInWater() || !caster.isIgnoringFallDamageFromCurrentImpulse();
    }
}

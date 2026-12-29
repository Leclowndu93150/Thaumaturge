package com.leclowndu93150.thaumaturge.content.spell.effect;

import com.leclowndu93150.thaumaturge.api.spell.behavior.AbstractEffectBehavior;
import com.leclowndu93150.thaumaturge.api.spell.behavior.SpellBehaviorType;
import com.leclowndu93150.thaumaturge.api.spell.cast.CastContext;
import com.leclowndu93150.thaumaturge.api.spell.cast.SpellTarget;
import com.leclowndu93150.thaumaturge.content.spell.engine.SpellBlockAccess;
import com.leclowndu93150.thaumaturge.registry.TTBlocks;
import com.leclowndu93150.thaumaturge.registry.TTSpellBehaviors;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

public final class LightEffect extends AbstractEffectBehavior {
    public static final MapCodec<LightEffect> CODEC = MapCodec.unit(new LightEffect());

    private static final float DEFAULT_GLOW_SECONDS = 10.0F;
    private static final int TICKS_PER_SECOND = 20;

    @Override
    public SpellBehaviorType<?> type() {
        return TTSpellBehaviors.LIGHT.get();
    }

    @Override
    protected void apply(CastContext ctx, SpellTarget target, float power, int index) {
        if (target.entity().isPresent()) {
            if (target.entity().get() instanceof LivingEntity living && living.isAlive()) {
                int ticks = Math.round(AffinityRunner.duration(ctx, DEFAULT_GLOW_SECONDS) * TICKS_PER_SECOND);
                living.addEffect(new MobEffectInstance(MobEffects.GLOWING, ticks), ctx.caster());
                ctx.fx().impact(ctx.part().fx(), target.position(), ctx.color());
            }
            return;
        }
        target.block().ifPresent(hit -> kindle(ctx, hit));
    }

    private static void kindle(CastContext ctx, BlockHitResult hit) {
        ServerLevel level = ctx.level();
        BlockPos pos = hit.getBlockPos().relative(hit.getDirection());
        if (level.isInWorldBounds(pos) && hasRoom(level.getBlockState(pos)) && SpellBlockAccess.mayPlace(ctx, pos)) {
            level.setBlockAndUpdate(pos, TTBlocks.MAGE_LIGHT.get().defaultBlockState());
            ctx.fx().impact(ctx.part().fx(), Vec3.atCenterOf(pos), ctx.color());
        }
    }

    private static boolean hasRoom(BlockState state) {
        return state.canBeReplaced() && state.getFluidState().isEmpty() && !state.is(TTBlocks.MAGE_LIGHT.get());
    }
}

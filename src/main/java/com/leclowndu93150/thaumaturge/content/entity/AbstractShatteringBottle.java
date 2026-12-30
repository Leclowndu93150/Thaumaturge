package com.leclowndu93150.thaumaturge.content.entity;

import com.leclowndu93150.thaumaturge.content.item.ThrowProfile;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ItemSupplier;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public abstract class AbstractShatteringBottle extends ThrowableItemProjectile implements ItemSupplier {
    public static final ThrowProfile THROW = new ThrowProfile(0.66F, 1.0F, -5.0F, 0.5F);

    private static final byte SHATTER_EVENT = 3;
    private static final int SHARD_COUNT = 8;
    private static final double SHARD_SPREAD = 0.15;
    private static final double SHARD_LIFT = 0.2;
    private static final float BREAK_VOLUME = 1.0F;
    private static final float BREAK_PITCH_BASE = 0.9F;
    private static final float BREAK_PITCH_SPREAD = 0.1F;

    protected AbstractShatteringBottle(EntityType<? extends AbstractShatteringBottle> type, Level level) {
        super(type, level);
    }

    protected AbstractShatteringBottle(
            EntityType<? extends AbstractShatteringBottle> type, Level level, LivingEntity thrower, ItemStack stack) {
        super(type, thrower, level);
        setItem(stack);
    }

    protected abstract void spill(ServerLevel level, Vec3 impact);

    protected abstract void addSplash(Level level, RandomSource random);

    @Override
    public final void handleEntityEvent(byte id) {
        if (id != SHATTER_EVENT) {
            super.handleEntityEvent(id);
            return;
        }
        Level level = this.level();
        RandomSource random = this.getRandom();
        addSplash(level, random);
        ItemParticleOption shard = new ItemParticleOption(ParticleTypes.ITEM, new ItemStack(getDefaultItem()));
        for (int i = 0; i < SHARD_COUNT; i++) {
            level.addParticle(
                    shard,
                    this.getX(),
                    this.getY(),
                    this.getZ(),
                    random.nextGaussian() * SHARD_SPREAD,
                    random.nextDouble() * SHARD_LIFT,
                    random.nextGaussian() * SHARD_SPREAD);
        }
        level.playLocalSound(
                this.getX(),
                this.getY(),
                this.getZ(),
                SoundEvents.SPLASH_POTION_BREAK,
                SoundSource.NEUTRAL,
                BREAK_VOLUME,
                BREAK_PITCH_BASE + random.nextFloat() * BREAK_PITCH_SPREAD,
                false);
    }

    @Override
    protected final void onHit(HitResult hit) {
        super.onHit(hit);
        if (!(this.level() instanceof ServerLevel level)) {
            return;
        }
        spill(level, hit.getLocation());
        level.broadcastEntityEvent(this, SHATTER_EVENT);
        this.discard();
    }

    protected static double signed(RandomSource random) {
        return random.nextDouble() * 2.0 - 1.0;
    }
}

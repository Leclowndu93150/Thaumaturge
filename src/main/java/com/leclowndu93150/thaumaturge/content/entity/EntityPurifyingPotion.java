package com.leclowndu93150.thaumaturge.content.entity;

import com.leclowndu93150.thaumaturge.api.entity.trait.MobTraits;
import com.leclowndu93150.thaumaturge.content.particle.BubbleParticleOptions;
import com.leclowndu93150.thaumaturge.registry.TTEntities;
import com.leclowndu93150.thaumaturge.registry.TTItems;
import com.leclowndu93150.thaumaturge.registry.TTMobEffects;
import com.leclowndu93150.thaumaturge.registry.TTMobTraits;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.NeutralMob;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class EntityPurifyingPotion extends AbstractShatteringBottle {
    private static final double SPLASH_RADIUS = 4.0;
    private static final int BUBBLE_COUNT = 60;
    private static final int BUBBLE_COLOR = 0xF1E2A4;
    private static final float BUBBLE_ALPHA = 0.6F;
    private static final float BUBBLE_SCALE = 0.4F;
    private static final int BUBBLE_AGE = 20;
    private static final float BUBBLE_BUOYANCY = -0.01F;
    private static final double BUBBLE_SPREAD = 2.0;
    private static final double BUBBLE_VELOCITY = 0.15;
    private static final int CURE_PARTICLES = 12;
    private static final double CURE_SPREAD = 0.4;
    private static final double BODY_MIDDLE = 0.5;
    private static final float CURE_VOLUME = 0.7F;
    private static final float CURE_PITCH = 1.4F;

    public EntityPurifyingPotion(EntityType<? extends EntityPurifyingPotion> type, Level level) {
        super(type, level);
    }

    public EntityPurifyingPotion(Level level, LivingEntity thrower, ItemStack stack) {
        super(TTEntities.PURIFYING_SPLASH_POTION.get(), level, thrower, stack);
    }

    @Override
    protected Item getDefaultItem() {
        return TTItems.PURIFYING_SPLASH_POTION.get();
    }

    @Override
    protected void addSplash(Level level, RandomSource random) {
        for (int i = 0; i < BUBBLE_COUNT; i++) {
            level.addParticle(
                    new BubbleParticleOptions(
                            BUBBLE_COLOR, BUBBLE_ALPHA, BUBBLE_SCALE, BUBBLE_AGE, BUBBLE_BUOYANCY, false),
                    this.getX() + signed(random) * BUBBLE_SPREAD,
                    this.getY() + random.nextDouble(),
                    this.getZ() + signed(random) * BUBBLE_SPREAD,
                    signed(random) * BUBBLE_VELOCITY,
                    random.nextDouble() * BUBBLE_VELOCITY,
                    signed(random) * BUBBLE_VELOCITY);
        }
    }

    @Override
    protected void spill(ServerLevel level, Vec3 impact) {
        for (LivingEntity creature :
                level.getEntitiesOfClass(LivingEntity.class, new AABB(impact, impact).inflate(SPLASH_RADIUS))) {
            creature.removeEffect(TTMobEffects.FLUX_TAINT);
            if (MobTraits.remove(creature, TTMobTraits.TAINTED)) {
                calm(creature);
                celebrate(level, creature);
            }
        }
    }

    private static void calm(LivingEntity creature) {
        if (creature instanceof NeutralMob neutral) {
            neutral.stopBeingAngry();
        }
        if (creature instanceof Mob mob) {
            mob.setTarget(null);
        }
    }

    private static void celebrate(ServerLevel level, LivingEntity creature) {
        level.sendParticles(
                ParticleTypes.HAPPY_VILLAGER,
                creature.getX(),
                creature.getY(BODY_MIDDLE),
                creature.getZ(),
                CURE_PARTICLES,
                CURE_SPREAD,
                CURE_SPREAD,
                CURE_SPREAD,
                0.0);
        level.playSound(
                null,
                creature.blockPosition(),
                SoundEvents.AMETHYST_BLOCK_CHIME,
                SoundSource.NEUTRAL,
                CURE_VOLUME,
                CURE_PITCH);
    }
}

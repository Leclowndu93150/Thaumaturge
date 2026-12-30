package com.leclowndu93150.thaumaturge.content.entity;

import com.leclowndu93150.thaumaturge.api.entity.trait.MobTraits;
import com.leclowndu93150.thaumaturge.content.taint.TaintHelper;
import com.leclowndu93150.thaumaturge.content.taint.flux.PhysicalFlux;
import com.leclowndu93150.thaumaturge.content.taint.spread.TaintFeeding;
import com.leclowndu93150.thaumaturge.registry.TTEntities;
import com.leclowndu93150.thaumaturge.registry.TTItems;
import com.leclowndu93150.thaumaturge.registry.TTMobEffects;
import com.leclowndu93150.thaumaturge.registry.TTParticles;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

public final class EntityBottleTaint extends AbstractShatteringBottle {
    private static final double EFFECT_REACH = 5.0;
    private static final int EFFECT_TICKS = 100;
    private static final int PLANT_SCAN_ABOVE = 2;
    private static final int PLANT_SCAN_BELOW = 3;
    private static final int GOO_ATTEMPTS = 3;
    private static final int GOO_REACH = 2;
    private static final int GOO_MAX_QUANTITY = 2;
    private static final int SPLOSION_COUNT = 100;
    private static final double SPLOSION_VELOCITY = 1.0;

    public EntityBottleTaint(EntityType<? extends EntityBottleTaint> type, Level level) {
        super(type, level);
    }

    public EntityBottleTaint(Level level, LivingEntity thrower, ItemStack stack) {
        super(TTEntities.BOTTLE_TAINT.get(), level, thrower, stack);
    }

    @Override
    protected Item getDefaultItem() {
        return TTItems.BOTTLE_TAINT.get();
    }

    @Override
    protected void addSplash(Level level, RandomSource random) {
        for (int i = 0; i < SPLOSION_COUNT; i++) {
            level.addParticle(TTParticles.TAINT_SPLOSION.get(), this.getX(), this.getY() + random.nextDouble() * this.getBbHeight(), this.getZ(), signed(random) * SPLOSION_VELOCITY,
                    signed(random) * SPLOSION_VELOCITY, signed(random) * SPLOSION_VELOCITY);
        }
    }

    @Override
    protected void spill(ServerLevel level, Vec3 impact) {
        BlockPos origin = BlockPos.containing(impact);
        afflictNearby(level, impact);
        plantSeed(level, origin);
        scatterGoo(level, origin);
    }

    private void afflictNearby(ServerLevel level, Vec3 impact) {
        AABB reach = new AABB(impact, impact).inflate(EFFECT_REACH);
        for (LivingEntity creature : level.getEntitiesOfClass(LivingEntity.class, reach, EntityBottleTaint::canAfflict)) {
            creature.addEffect(new MobEffectInstance(TTMobEffects.FLUX_TAINT, EFFECT_TICKS, 0));
        }
    }

    private void plantSeed(ServerLevel level, BlockPos origin) {
        BlockPos.MutableBlockPos pos = origin.mutable();
        for (int y = origin.getY() + PLANT_SCAN_ABOVE; y >= origin.getY() - PLANT_SCAN_BELOW; y--) {
            pos.setY(y);
            BlockPos below = pos.below();
            if (level.getBlockState(pos).isAir() && level.getBlockState(below).isFaceSturdy(level, below, Direction.UP)) {
                TaintHelper.plantSeed(level, pos.immutable(), TaintFeeding.reserveCap());
                return;
            }
        }
    }

    private void scatterGoo(ServerLevel level, BlockPos origin) {
        RandomSource random = this.getRandom();
        for (int i = 0; i < GOO_ATTEMPTS; i++) {
            BlockPos column = origin.offset(random.nextInt(GOO_REACH * 2 + 1) - GOO_REACH, 0, random.nextInt(GOO_REACH * 2 + 1) - GOO_REACH);
            int quantity = 1 + random.nextInt(GOO_MAX_QUANTITY);
            if (level.hasChunkAt(column)) {
                placeGoo(level, column, quantity);
            }
        }
    }

    private void placeGoo(ServerLevel level, BlockPos column, int quantity) {
        if (!tryGoo(level, column, quantity)) {
            tryGoo(level, column.below(), quantity);
        }
    }

    private boolean tryGoo(ServerLevel level, BlockPos pos, int quantity) {
        BlockState state = level.getBlockState(pos);
        BlockPos support = pos.below();
        if ((state.isAir() || state.canBeReplaced()) && level.getBlockState(support).isRedstoneConductor(level, support)) {
            return PhysicalFlux.placeGoo(level, pos, quantity);
        }
        return false;
    }

    private static boolean canAfflict(LivingEntity creature) {
        return !MobTraits.isTainted(creature) && !creature.is(EntityTypeTags.UNDEAD);
    }
}

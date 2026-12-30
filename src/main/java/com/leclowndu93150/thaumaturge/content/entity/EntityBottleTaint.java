package com.leclowndu93150.thaumaturge.content.entity;

import com.leclowndu93150.thaumaturge.api.entity.trait.MobTraits;
import com.leclowndu93150.thaumaturge.content.taint.TaintHelper;
import com.leclowndu93150.thaumaturge.content.taint.flux.PhysicalFlux;
import com.leclowndu93150.thaumaturge.content.taint.spread.TaintFeeding;
import com.leclowndu93150.thaumaturge.content.world.LoadedChunks;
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
    private static final double SPLASH_RADIUS = 5.0;
    private static final int FLUX_TAINT_TICKS = 100;
    private static final int FIBRE_SEARCH_UP = 2;
    private static final int FIBRE_SEARCH_DOWN = 3;
    private static final int HYBRID_GOO_ATTEMPTS = 3;
    private static final int HYBRID_GOO_REACH = 2;
    private static final int HYBRID_GOO_MAX_EXTRA_QUANTA = 2;
    private static final int SPLOSION_COUNT = 100;
    private static final double SPLOSION_VELOCITY = 1.0;

    public EntityBottleTaint(EntityType<? extends EntityBottleTaint> type, Level level) {
        super(type, level);
    }

    public EntityBottleTaint(Level level, LivingEntity owner, ItemStack stack) {
        super(TTEntities.BOTTLE_TAINT.get(), level, owner, stack);
    }

    @Override
    protected Item getDefaultItem() {
        return TTItems.BOTTLE_TAINT.get();
    }

    @Override
    protected void addSplash(Level level, RandomSource random) {
        for (int i = 0; i < SPLOSION_COUNT; i++) {
            level.addParticle(
                    TTParticles.TAINT_SPLOSION.get(),
                    this.getX(),
                    this.getY() + random.nextDouble() * this.getBbHeight(),
                    this.getZ(),
                    signed(random) * SPLOSION_VELOCITY,
                    signed(random) * SPLOSION_VELOCITY,
                    signed(random) * SPLOSION_VELOCITY);
        }
    }

    @Override
    protected void spill(ServerLevel level, Vec3 impact) {
        BlockPos origin = BlockPos.containing(impact);
        applyAreaEffect(level, impact);
        plantSeed(level, origin);
        scatterHybridGoo(level, origin);
    }

    private void applyAreaEffect(ServerLevel server, Vec3 impact) {
        AABB box = new AABB(impact, impact).inflate(SPLASH_RADIUS);
        for (LivingEntity target : server.getEntitiesOfClass(
                LivingEntity.class,
                box,
                e -> !MobTraits.isTainted(e) && !e.getType().is(EntityTypeTags.UNDEAD))) {
            target.addEffect(new MobEffectInstance(TTMobEffects.FLUX_TAINT, FLUX_TAINT_TICKS, 0, false, true));
        }
    }

    private void plantSeed(ServerLevel server, BlockPos origin) {
        BlockPos.MutableBlockPos cursor = origin.mutable();
        for (int y = origin.getY() + FIBRE_SEARCH_UP; y >= origin.getY() - FIBRE_SEARCH_DOWN; y--) {
            cursor.setY(y);
            BlockPos below = cursor.below();
            if (server.getBlockState(cursor).isAir()
                    && server.getBlockState(below).isFaceSturdy(server, below, Direction.UP)) {
                TaintHelper.plantSeed(server, cursor.immutable(), TaintFeeding.reserveCap());
                return;
            }
        }
    }

    private void scatterHybridGoo(ServerLevel server, BlockPos origin) {
        for (int attempt = 0; attempt < HYBRID_GOO_ATTEMPTS; attempt++) {
            BlockPos column = origin.offset(gooOffset(), 0, gooOffset());
            int quanta = 1 + this.random.nextInt(HYBRID_GOO_MAX_EXTRA_QUANTA);
            if (LoadedChunks.contains(server, column) && !tryGoo(server, column, quanta)) {
                tryGoo(server, column.below(), quanta);
            }
        }
    }

    private int gooOffset() {
        return this.random.nextInt(HYBRID_GOO_REACH * 2 + 1) - HYBRID_GOO_REACH;
    }

    private static boolean tryGoo(ServerLevel server, BlockPos pos, int quanta) {
        BlockState here = server.getBlockState(pos);
        BlockPos support = pos.below();
        if ((here.isAir() || here.canBeReplaced())
                && server.getBlockState(support).isRedstoneConductor(server, support)) {
            return PhysicalFlux.placeGoo(server, pos, quanta);
        }
        return false;
    }
}

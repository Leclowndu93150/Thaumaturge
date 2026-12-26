package com.leclowndu93150.thaumaturge.content.warding;

import com.leclowndu93150.thaumaturge.TTIds;
import com.leclowndu93150.thaumaturge.content.particle.WardFlashParticleOptions;
import com.leclowndu93150.thaumaturge.content.world.space.BlockForwarding;
import com.leclowndu93150.thaumaturge.content.world.space.BlocksMovedEvent;
import com.leclowndu93150.thaumaturge.content.world.space.LevelSpaces;
import com.leclowndu93150.thaumaturge.registry.TTBlocks;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.util.BlockSnapshot;
import net.neoforged.neoforge.event.entity.ProjectileImpactEvent;
import net.neoforged.neoforge.event.entity.living.LivingDestroyBlockEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.event.level.ChunkEvent;
import net.neoforged.neoforge.event.level.ChunkWatchEvent;
import net.neoforged.neoforge.event.level.ExplosionEvent;

@EventBusSubscriber(modid = TTIds.MODID)
public final class WardEvents {
    private WardEvents() {}

    @SubscribeEvent
    public static void onBreakBlock(BlockEvent.BreakEvent event) {
        if (event.getPlayer().getAbilities().instabuild && event.getLevel() instanceof ServerLevel level) {
            clearWard(level, event.getPos());
            clearLock(level, event.getPos());
            return;
        }
        if (WardHandler.isWarded(event.getLevel(), event.getPos())) {
            event.setCanceled(true);
            return;
        }
        if (event.getLevel() instanceof ServerLevel level) {
            clearLock(level, event.getPos());
        }
    }

    @SubscribeEvent
    public static void onBreakSpeed(PlayerEvent.BreakSpeed event) {
        if (event.getEntity().getAbilities().instabuild) {
            return;
        }
        event.getPosition().ifPresent(pos -> {
            if (WardHandler.isWarded(event.getEntity().level(), pos)) {
                event.setCanceled(true);
            }
        });
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onBlockPlaced(BlockEvent.EntityPlaceEvent event) {
        if (event.isCanceled() || !(event.getLevel() instanceof ServerLevel level)) {
            return;
        }
        if (event instanceof BlockEvent.EntityMultiPlaceEvent multiPlace) {
            for (BlockSnapshot snapshot : multiPlace.getReplacedBlockSnapshots()) {
                clearStaleWard(level, snapshot);
            }
            return;
        }
        clearStaleWard(level, event.getBlockSnapshot());
    }

    @SubscribeEvent
    public static void onDetonate(ExplosionEvent.Detonate event) {
        event.getAffectedBlocks().removeIf(pos -> WardHandler.isWarded(event.getLevel(), pos));
    }

    @SubscribeEvent
    public static void onEntityDestroyBlock(LivingDestroyBlockEvent event) {
        if (WardHandler.isWarded(event.getEntity().level(), event.getPos())) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void onProjectileImpact(ProjectileImpactEvent event) {
        if (!(event.getRayTraceResult() instanceof BlockHitResult blockHit)) {
            return;
        }
        if (!(event.getProjectile().level() instanceof ServerLevel level)) {
            return;
        }
        BlockPos pos = blockHit.getBlockPos();
        if (!WardHandler.isWarded(level, pos)) {
            return;
        }
        Vec3 centre = LevelSpaces.worldCenter(level, pos);
        BlockPos particlePos = BlockPos.containing(centre);
        Direction face = Direction.getNearest(LevelSpaces.faceNormal(level, pos, blockHit.getDirection()));
        Vec3 hit = LevelSpaces.frameOf(level, pos).toWorld(blockHit.getLocation());
        level.sendParticles(
                WardFlashParticleOptions.at(particlePos, face, hit),
                centre.x,
                centre.y,
                centre.z,
                1,
                0.0,
                0.0,
                0.0,
                0.0);
    }

    @SubscribeEvent
    public static void onChunkLoad(ChunkEvent.Load event) {
        if (event.getLevel() instanceof ServerLevel && event.getChunk() instanceof LevelChunk chunk) {
            WardHandler.prune(chunk);
        }
    }

    @SubscribeEvent
    public static void onChunkWatch(ChunkWatchEvent.Sent event) {
        if (!(event.getLevel() instanceof ServerLevel level)) {
            return;
        }
        BlockPos origin = event.getPos().getWorldPosition();
        LevelChunk chunk = LevelSpaces.loadedChunk(level, origin);
        if (chunk != null) {
            WardHandler.syncChunk(event.getPlayer(), chunk);
        }
    }

    @SubscribeEvent
    public static void onBlocksMoved(BlocksMovedEvent event) {
        event.moves().forEach((from, to) -> {
            WardHandler.carry(event.from(), from, event.to(), to);
            if (ArcaneAccess.carry(event.from(), from, event.to(), to) && event.withinLevel()) {
                BlockForwarding.record(event.to(), from, to);
            }
        });
    }

    private static void clearStaleWard(ServerLevel level, BlockSnapshot replaced) {
        BlockPos pos = replaced.getPos();
        if (level.getBlockState(pos).getBlock() instanceof SelfWardingBlock) {
            return;
        }
        if (!WardHandler.holdsWard(level, pos, replaced.getState())) {
            clearWard(level, pos);
        }
    }

    private static void clearWard(ServerLevel level, BlockPos pos) {
        UUID owner = WardHandler.owner(level, pos);
        if (owner == null) {
            return;
        }
        WardHandler.unward(level, pos, owner);
        if (!level.getBlockState(pos).is(TTBlocks.ARCANE_DOOR.get())) {
            return;
        }
        BlockPos otherHalf =
                level.getBlockState(pos).getValue(DoorBlock.HALF) == DoubleBlockHalf.LOWER ? pos.above() : pos.below();
        UUID otherOwner = WardHandler.owner(level, otherHalf);
        if (otherOwner != null) {
            WardHandler.unward(level, otherHalf, otherOwner);
        }
    }

    private static void clearLock(ServerLevel level, BlockPos pos) {
        if (!ArcaneAccess.isLock(level, pos)) {
            return;
        }
        if (level.getBlockState(pos).is(TTBlocks.ARCANE_DOOR.get())
                && level.getBlockState(pos).getValue(DoorBlock.HALF) == DoubleBlockHalf.UPPER) {
            pos = pos.below();
        }
        ArcaneAccess.removeLock(level, pos);
    }
}

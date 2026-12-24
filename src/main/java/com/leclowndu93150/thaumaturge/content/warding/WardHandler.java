package com.leclowndu93150.thaumaturge.content.warding;

import com.leclowndu93150.thaumaturge.config.ThaumaturgeCommonConfig;
import com.leclowndu93150.thaumaturge.network.ClientboundWardChunkPayload;
import com.leclowndu93150.thaumaturge.network.ClientboundWardUpdatePayload;
import com.leclowndu93150.thaumaturge.registry.TTAttachments;
import com.leclowndu93150.thaumaturge.registry.TTBlockTags;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.FallingBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.chunk.LevelChunk;
import net.neoforged.neoforge.network.PacketDistributor;
import org.jspecify.annotations.Nullable;

public final class WardHandler {
    private WardHandler() {}

    public static boolean isWarded(LevelAccessor level, BlockPos pos) {
        if (level instanceof ServerLevel serverLevel) {
            WardChunkData data = existing(serverLevel, pos);
            return data != null && data.contains(pos);
        }
        return level.isClientSide() && ClientWardHolder.isWarded(pos);
    }

    public static @Nullable UUID owner(ServerLevel level, BlockPos pos) {
        WardChunkData data = existing(level, pos);
        return data == null ? null : data.owner(pos);
    }

    public static boolean canWard(BlockGetter level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        return holdsWard(level, pos, state) && !state.is(TTBlockTags.UNWARDABLE) && !(state.getBlock() instanceof FallingBlock)
                && (!state.hasBlockEntity() || ThaumaturgeCommonConfig.ALLOW_WARDING_BLOCK_ENTITIES.get());
    }

    public static boolean holdsWard(BlockGetter level, BlockPos pos, BlockState state) {
        return !state.isAir() && (!state.getCollisionShape(level, pos).isEmpty() || state.is(TTBlockTags.WARDABLE_NON_SOLID)) && state.getDestroySpeed(level, pos) >= 0.0F;
    }

    public static boolean ward(ServerLevel level, BlockPos pos, UUID owner) {
        if (!level.hasChunkAt(pos) || !canWard(level, pos) || isWarded(level, pos)) {
            return false;
        }
        LevelChunk chunk = level.getChunkAt(pos);
        chunk.getData(TTAttachments.WARDS.get()).put(pos, owner);
        chunk.markUnsaved();
        PacketDistributor.sendToPlayersTrackingChunk(level, chunk.getPos(), new ClientboundWardUpdatePayload(pos, Optional.of(owner)));
        return true;
    }

    public static void claim(ServerLevel level, BlockPos pos, UUID owner) {
        clear(level, pos);
        ward(level, pos, owner);
    }

    public static boolean unward(ServerLevel level, BlockPos pos, UUID owner) {
        if (!level.hasChunkAt(pos)) {
            return false;
        }
        WardChunkData data = existing(level, pos);
        if (data == null || !owner.equals(data.owner(pos)) || !data.remove(pos)) {
            return false;
        }
        LevelChunk chunk = level.getChunkAt(pos);
        chunk.markUnsaved();
        PacketDistributor.sendToPlayersTrackingChunk(level, chunk.getPos(), new ClientboundWardUpdatePayload(pos, Optional.empty()));
        return true;
    }

    public static void clear(ServerLevel level, BlockPos pos) {
        UUID owner = owner(level, pos);
        if (owner != null) {
            unward(level, pos, owner);
        }
    }

    public static @Nullable BlockPos partner(BlockState state, BlockPos pos) {
        if (!state.hasProperty(BlockStateProperties.DOUBLE_BLOCK_HALF)) {
            return null;
        }
        return state.getValue(BlockStateProperties.DOUBLE_BLOCK_HALF) == DoubleBlockHalf.LOWER ? pos.above() : pos.below();
    }

    public static void syncChunk(ServerPlayer player, LevelChunk chunk) {
        if (!chunk.hasData(TTAttachments.WARDS.get())) {
            return;
        }
        WardChunkData data = chunk.getData(TTAttachments.WARDS.get());
        if (data.isEmpty()) {
            return;
        }
        PacketDistributor.sendToPlayer(player, ClientboundWardChunkPayload.of(chunk.getPos(), data.owners()));
    }

    public static void prune(LevelChunk chunk) {
        if (!chunk.hasData(TTAttachments.WARDS.get())) {
            return;
        }
        WardChunkData data = chunk.getData(TTAttachments.WARDS.get());
        Map<BlockPos, UUID> owners = data.owners();
        if (owners.keySet().removeIf(pos -> !holdsWard(chunk, pos, chunk.getBlockState(pos)))) {
            chunk.markUnsaved();
        }
    }

    private static @Nullable WardChunkData existing(ServerLevel level, BlockPos pos) {
        if (!level.hasChunkAt(pos)) {
            return null;
        }
        LevelChunk chunk = level.getChunkAt(pos);
        return chunk.hasData(TTAttachments.WARDS.get()) ? chunk.getData(TTAttachments.WARDS.get()) : null;
    }
}

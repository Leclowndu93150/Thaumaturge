package com.leclowndu93150.thaumaturge.content.essentia.bellows;

import com.leclowndu93150.thaumaturge.content.blockentity.AbstractSyncedBlockEntity;
import com.leclowndu93150.thaumaturge.content.essentia.IBellowsPower;
import com.leclowndu93150.thaumaturge.mixin.world.level.block.entity.AbstractFurnaceBlockEntityAccessor;
import com.leclowndu93150.thaumaturge.registry.TTBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public final class BlockEntityBellows extends AbstractSyncedBlockEntity implements IBellowsPower {
    private static final float PUFF_VOLUME = 0.02F;
    private static final float PUFF_BASE_PITCH = 0.5F;
    private static final float PUFF_PITCH_SPREAD = 0.08F;
    private static final int BOOST_INTERVAL = 2;
    private static final int BOOST_STEP = 1;
    private static final int BOOST_MARGIN = 5;
    private static final String CLOCK_KEY = "AnimationOffset";
    private static final String PAUSED_KEY = "AnimationPausedAt";
    private static final long RUNNING = -1L;

    private long clockOffset;
    private long pausedAt = RUNNING;

    public BlockEntityBellows(BlockPos pos, BlockState state) {
        super(TTBlockEntities.BELLOWS.get(), pos, state);
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, BlockEntityBellows bellows) {
        long gameTime = level.getGameTime();
        boolean enabled = state.getValue(BlockBellows.ENABLED);
        bellows.trackPause(gameTime, enabled);
        if (!enabled) {
            return;
        }
        if (BellowsStroke.startsSqueeze(bellows.strokeTime(gameTime), pos)) {
            RandomSource random = level.getRandom();
            level.playSound(null, pos, SoundEvents.GHAST_SHOOT, SoundSource.BLOCKS, PUFF_VOLUME, PUFF_BASE_PITCH + (random.nextFloat() - random.nextFloat()) * PUFF_PITCH_SPREAD);
        }
        if (gameTime % BOOST_INTERVAL == 0) {
            bellows.boostFurnace(level, pos.relative(state.getValue(BlockBellows.FACING)));
        }
    }

    private void boostFurnace(Level level, BlockPos target) {
        if (!(level.getBlockEntity(target) instanceof AbstractFurnaceBlockEntity furnace)) {
            return;
        }
        AbstractFurnaceBlockEntityAccessor access = (AbstractFurnaceBlockEntityAccessor) furnace;
        int progress = access.thaumaturge$getCookTime();
        if (progress > 0 && progress < access.thaumaturge$getCookTimeTotal() - BOOST_MARGIN) {
            access.thaumaturge$setCookTime(progress + BOOST_STEP);
            furnace.setChanged();
        }
    }

    public float inflation(float partialTick) {
        if (level == null) {
            return BellowsStroke.FULL;
        }
        return BellowsStroke.inflation(strokeTime(level.getGameTime()), pausedAt == RUNNING ? partialTick : 0.0F, worldPosition);
    }

    private void trackPause(long gameTime, boolean enabled) {
        if (enabled == (pausedAt == RUNNING)) {
            return;
        }
        if (enabled) {
            clockOffset += gameTime - pausedAt;
            pausedAt = RUNNING;
        } else {
            pausedAt = gameTime;
        }
        setChangedAndSync();
    }

    private long strokeTime(long gameTime) {
        return (pausedAt == RUNNING ? gameTime : pausedAt) - clockOffset;
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        clockOffset = input.getLongOr(CLOCK_KEY, 0L);
        pausedAt = input.getLongOr(PAUSED_KEY, RUNNING);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        output.putLong(CLOCK_KEY, clockOffset);
        output.putLong(PAUSED_KEY, pausedAt);
    }

    @Override
    public Direction bellowsFacing() {
        return getBlockState().getValue(BlockBellows.FACING);
    }

    @Override
    public boolean bellowsEnabled() {
        return getBlockState().getValue(BlockBellows.ENABLED);
    }
}

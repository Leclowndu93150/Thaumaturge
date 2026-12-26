package com.leclowndu93150.thaumaturge.content.world.plant;

import com.leclowndu93150.thaumaturge.content.manabean.BlockEntityManaPod;
import com.leclowndu93150.thaumaturge.content.manabean.BlockManaPod;
import java.util.Collections;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

public final class PlantGrowth {
    private static final String AGE_NAME = "age";
    private static final int PARTICLES = 15;
    private static final double PARTICLE_SPREAD = 0.3;

    private PlantGrowth() {}

    public static boolean canAdvance(Level level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        IntegerProperty age = ageOf(state);
        return age != null && state.getValue(age) < Collections.max(age.getPossibleValues());
    }

    public static void advance(ServerLevel level, BlockPos pos) {
        BlockState state = level.getBlockState(pos);
        IntegerProperty age = ageOf(state);
        if (age == null) {
            return;
        }
        if (level.getBlockEntity(pos) instanceof BlockEntityManaPod pod) {
            pod.checkGrowth();
        } else {
            level.setBlock(pos, state.setValue(age, state.getValue(age) + 1), Block.UPDATE_ALL);
        }
        Vec3 centre = Vec3.atCenterOf(pos);
        level.sendParticles(
                ParticleTypes.HAPPY_VILLAGER,
                centre.x,
                centre.y,
                centre.z,
                PARTICLES,
                PARTICLE_SPREAD,
                PARTICLE_SPREAD,
                PARTICLE_SPREAD,
                0.0);
        level.playSound(null, pos, SoundEvents.BONE_MEAL_USE, SoundSource.BLOCKS, 1.0F, 1.0F);
    }

    private static @Nullable IntegerProperty ageOf(BlockState state) {
        Block block = state.getBlock();
        if (block instanceof BonemealableBlock || !(block instanceof BushBlock || block instanceof BlockManaPod)) {
            return null;
        }
        for (Property<?> property : state.getProperties()) {
            if (property instanceof IntegerProperty age && AGE_NAME.equals(age.getName())) {
                return age;
            }
        }
        return null;
    }
}

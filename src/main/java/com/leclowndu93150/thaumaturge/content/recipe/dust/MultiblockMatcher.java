package com.leclowndu93150.thaumaturge.content.recipe.dust;

import com.leclowndu93150.thaumaturge.api.recipe.Blueprint;
import com.leclowndu93150.thaumaturge.api.recipe.DustTriggerPlacement;
import java.util.Comparator;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.core.BlockPos.MutableBlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

public final class MultiblockMatcher {
    private static final List<Direction> ORIENTATIONS = List.of(Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST);
    private static final List<Direction> MATCH_ORDER = List.of(Direction.SOUTH, Direction.WEST, Direction.NORTH, Direction.EAST);
    private static final Comparator<BlockPos> SEARCH_ORDER = Comparator.<BlockPos>comparingInt(BlockPos::getY).thenComparingInt(BlockPos::getX).thenComparingInt(BlockPos::getZ).reversed();
    private static final int NO_INDEX = 0;
    private static final int NO_TURNS = 0;
    private static final int NORTH_TURNS = 1;
    private static final int WEST_TURNS = 2;
    private static final int SOUTH_TURNS = 3;

    private MultiblockMatcher() {}

    public static @Nullable DustTriggerPlacement find(Level level, BlockPos clicked, Blueprint blueprint) {
        BlockState clickedState = level.getBlockState(clicked);
        MutableBlockPos origin = new MutableBlockPos();
        MutableBlockPos probe = new MutableBlockPos();
        BlockPos bestAnchor = null;
        Direction bestOrientation = null;
        for (Direction orientation : MATCH_ORDER) {
            List<BlueprintCell> cells = new RotatedBlueprint(blueprint, rotationsFor(orientation)).cells();
            for (BlueprintCell anchor : cells) {
                BlockPos offset = anchor.offset();
                if (bestAnchor != null && SEARCH_ORDER.compare(offset, bestAnchor) >= 0) {
                    continue;
                }
                if (!anchor.part().source().matches(clickedState)) {
                    continue;
                }
                origin.setWithOffset(clicked, -offset.getX(), -offset.getY(), -offset.getZ());
                if (fits(level, origin, cells, probe)) {
                    bestAnchor = offset;
                    bestOrientation = orientation;
                }
            }
        }
        if (bestAnchor == null) {
            return null;
        }
        return new DustTriggerPlacement(-bestAnchor.getX(), -bestAnchor.getY(), -bestAnchor.getZ(), bestOrientation);
    }

    public static int horizontalIndex(Direction direction) {
        int index = ORIENTATIONS.indexOf(direction);
        return index < 0 ? NO_INDEX : index;
    }

    public static int rotationsFor(Direction direction) {
        return switch (direction) {
            case NORTH -> NORTH_TURNS;
            case WEST -> WEST_TURNS;
            case SOUTH -> SOUTH_TURNS;
            case EAST, UP, DOWN -> NO_TURNS;
        };
    }

    private static boolean fits(Level level, BlockPos origin, List<BlueprintCell> cells, MutableBlockPos probe) {
        for (BlueprintCell cell : cells) {
            probe.setWithOffset(origin, cell.offset());
            if (!cell.part().source().matches(level.getBlockState(probe))) {
                return false;
            }
        }
        return true;
    }
}

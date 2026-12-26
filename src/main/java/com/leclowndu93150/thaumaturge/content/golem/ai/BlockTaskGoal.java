package com.leclowndu93150.thaumaturge.content.golem.ai;

import com.leclowndu93150.thaumaturge.api.golems.tasks.Task;
import com.leclowndu93150.thaumaturge.content.golem.EntityThaumaturgeGolem;
import com.leclowndu93150.thaumaturge.content.golem.tasks.TaskBoard;
import com.leclowndu93150.thaumaturge.content.world.space.LevelSpaces;
import com.leclowndu93150.thaumaturge.registry.TTGolemTraits;
import java.util.Comparator;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

public final class BlockTaskGoal extends TaskGoal {
    private static final double PATH_SLACK_SQR = 2.25;
    private static final float GAZE_TURN = 10.0F;

    private @Nullable BlockPos standingSpot;

    public BlockTaskGoal(EntityThaumaturgeGolem golem) {
        super(golem);
    }

    @Override
    protected boolean claim(ServerLevel level) {
        standingSpot = null;
        var tasks = TaskBoard.of(level).openBlockTasks(golem.getUUID(), golem);
        for (Task task : tasks) {
            BlockPos target = task.pos();
            if (!mayTake(task, target) || !shouldTestPath(target)) {
                continue;
            }
            PathResult result = pathEndsNear(target);
            if (result == PathResult.REACHABLE || result == PathResult.REACHABLE_COOPERATIVE) {
                standingSpot = result == PathResult.REACHABLE_COOPERATIVE ? null : nearestOpenSide(target);
                take(task);
                return true;
            }
            if (GolemPathSearchBudget.wasDeferred(level, golem.getUUID())) {
                break;
            }
            boolean fixedRoute = standsInWorld() && !LevelSpaces.isDetached(level, target);
            if (fixedRoute || result == PathResult.NO_ROUTE) {
                rememberFailedPath(target);
            }
            if (!fixedRoute) {
                break;
            }
        }
        return false;
    }

    @Override
    protected void approach(Task task) {
        BlockPos block = destination(task);
        var frame = LevelSpaces.frameOf(golem.level(), block);
        if (!frame.isWorld() && golem.getNavigation() instanceof GolemSpaceNavigation spaces) {
            spaces.moveToFrame(frame, Vec3.atCenterOf(block), golem.getGolemMoveSpeed());
        } else {
            Vec3 goal = LevelSpaces.worldCenter(golem.level(), block);
            golem.getNavigation().moveTo(goal.x, goal.y, goal.z, golem.getGolemMoveSpeed());
        }
    }

    @Override
    protected double distanceSqrTo(Task task) {
        var frame = LevelSpaces.frameOf(golem.level(), destination(task));
        if (!golem.onGround()
                && !golem.properties().hasTrait(TTGolemTraits.FLYER.get())
                && !frame.isWorld()
                && frame.directionToWorld(new Vec3(0, 1, 0)).y < 0.99) {
            return Double.MAX_VALUE;
        }
        return golem.distanceToSqr(LevelSpaces.worldCenter(golem.level(), destination(task)));
    }

    private BlockPos destination(Task task) {
        return standingSpot != null ? standingSpot : task.pos();
    }

    @Override
    public void tick() {
        super.tick();
        Task task = golem.getTask();
        if (task != null) {
            Vec3 centre = LevelSpaces.worldCenter(golem.level(), task.pos());
            golem.getLookControl().setLookAt(centre.x, centre.y, centre.z, GAZE_TURN, golem.getMaxHeadXRot());
        }
    }

    private @Nullable BlockPos nearestOpenSide(BlockPos pos) {
        return Direction.Plane.HORIZONTAL.stream()
                .map(pos::relative)
                .filter(side -> golem.level()
                        .getBlockState(side)
                        .getCollisionShape(golem.level(), side)
                        .isEmpty())
                .min(Comparator.comparingDouble(
                        side -> LevelSpaces.worldCenter(golem.level(), side).distanceToSqr(golem.position())))
                .orElse(null);
    }

    static boolean pathEndpointReaches(Vec3 endpoint, Vec3 target) {
        if (endpoint.distanceToSqr(target) < PATH_SLACK_SQR) return true;
        double dx = endpoint.x - target.x;
        double dz = endpoint.z - target.z;
        double dy = Math.abs(endpoint.y - target.y);
        return Math.abs(dx) < 0.7
                && Math.abs(dz) < 0.7
                && dy >= 1.75
                && dy <= 2.25
                && dx * dx + dz * dz + (dy - 1) * (dy - 1) < PATH_SLACK_SQR;
    }

    private PathResult pathEndsNear(BlockPos pos) {
        Vec3 worldTarget = LevelSpaces.worldCenter(golem.level(), pos);
        if (golem.distanceToSqr(worldTarget) < reachSqr) return PathResult.REACHABLE;
        Path path = golem.getNavigation().createPath(pos, 1);
        Node end = path == null ? null : path.getEndNode();
        if (end == null) {
            return PathResult.NO_ROUTE;
        }
        Vec3 pathEnd = GolemSpaceNavigation.pathEndWorld(golem.level(), path);
        boolean reachable = pathEndpointReaches(pathEnd, worldTarget);
        return !reachable
                ? PathResult.PARTIAL
                : GolemSpaceNavigation.isCooperativePath(path)
                        ? PathResult.REACHABLE_COOPERATIVE
                        : PathResult.REACHABLE;
    }

    private enum PathResult {
        REACHABLE,
        REACHABLE_COOPERATIVE,
        PARTIAL,
        NO_ROUTE
    }
}

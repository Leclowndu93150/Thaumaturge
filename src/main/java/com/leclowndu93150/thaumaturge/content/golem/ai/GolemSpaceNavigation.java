package com.leclowndu93150.thaumaturge.content.golem.ai;

import com.leclowndu93150.thaumaturge.content.world.space.LevelSpaces;
import com.leclowndu93150.thaumaturge.content.world.space.SpaceFrame;
import com.leclowndu93150.thaumaturge.content.world.space.WorldFrame;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.level.pathfinder.PathFinder;
import net.minecraft.world.level.pathfinder.WalkNodeEvaluator;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

public final class GolemSpaceNavigation extends PathNavigation {
    private static final double GRID = 0.5;
    private static final double SURFACE_RAY_MARGIN = 0.01;
    private static final int MAX_VISITED = 2048;
    private static final int VALIDATE_EVERY = 5;
    private static final double JUMP_RISE_EPSILON = 0.01;
    private static final long FAILED_ASCENT_TTL_TICKS = 160;
    private static final int MAX_FAILED_ASCENTS = 6;
    private static final double MAX_VALID_EDGE_HORIZONTAL_SQR = 2.25;
    private static final double JUMP_APPROACH_DISTANCE_SQR = 1.55 * 1.55;
    private static final double MIN_JUMP_FORWARD_DISTANCE_SQR = 0.1 * 0.1;
    private static final double CROSS_FRAME_TAKEOFF_RADIUS_SQR = 0.18 * 0.18;
    private static final int NATIVE_STUCK_TICKS = 45;
    private static final int NATIVE_FALLBACK_TICKS = 120;
    private static final double NATIVE_PROGRESS_LOCAL_SQR = 0.25 * 0.25;
    private static final double NATIVE_GOAL_LOCAL_TOLERANCE_SQR = 0.5 * 0.5;
    private final PathNavigation nativeNavigation;
    private final boolean flying;
    private int routeAge;
    private int progressNode = -1;
    private double bestDistance = Double.POSITIVE_INFINITY;
    private int stalled;
    private GolemPathGeometry.@Nullable Surface avoided;
    private @Nullable BlockPos avoidedTarget;
    private long avoidUntil;
    private final List<FailedAscent> failedAscents = new ArrayList<>();
    private @Nullable SpacePath recentJumpRoute;
    private int recentJumpNode = -1;
    private long recentJumpTick = Long.MIN_VALUE;

    private record FailedAscent(SpaceFrame frame, Vec3 localFeet, long expiresAt) {}

    static boolean sameFailedAscent(SpaceFrame a, Vec3 aLocal, SpaceFrame b, Vec3 bLocal) {
        return a.equals(b) && aLocal.distanceToSqr(bLocal) < 0.30 * 0.30;
    }

    static boolean allowableJumpRise(double rise, double jumpHeight) {
        return rise <= jumpHeight + JUMP_RISE_EPSILON;
    }

    private void recordFailedAscent(SpacePath route, int node) {
        if (flying || node <= 0 || node >= route.points.size() || !route.jumpEdge(node)) return;
        GolemPathGeometry.Surface from = route.points.get(node - 1);
        GolemPathGeometry.Surface landing = route.points.get(node);
        if (from.frame().isWorld()
                || !from.frame().equals(landing.frame())
                || landing.worldFeet().y - from.worldFeet().y < 0.65) return;
        long now = level.getGameTime();
        failedAscents.removeIf(failed -> failed.expiresAt() <= now
                || sameFailedAscent(failed.frame(), failed.localFeet(), landing.frame(), landing.localFeet()));
        if (failedAscents.size() >= MAX_FAILED_ASCENTS) failedAscents.removeFirst();
        failedAscents.add(new FailedAscent(landing.frame(), landing.localFeet(), now + FAILED_ASCENT_TTL_TICKS));
    }

    private void recordRecentFailedAscent(SpacePath route, int node) {
        recordFailedAscent(route, node);
        if (recentJumpRoute == route && level.getGameTime() - recentJumpTick <= 32)
            recordFailedAscent(route, recentJumpNode);
    }

    private boolean recentlyFailedAscent(GolemPathGeometry.Surface landing) {
        long now = level.getGameTime();
        failedAscents.removeIf(failed -> failed.expiresAt() <= now);
        return failedAscents.stream()
                .anyMatch(failed ->
                        sameFailedAscent(failed.frame(), failed.localFeet(), landing.frame(), landing.localFeet()));
    }

    private @Nullable BlockPos failedTarget;
    private @Nullable UUID failedEntity;
    private @Nullable SpaceFrame failedFrame;
    private Vec3 failedStart = Vec3.ZERO;
    private Vec3 failedGoal = Vec3.ZERO;
    private long retryAfter;
    private @Nullable SearchJob pendingSearch;
    private @Nullable SearchOutcome finishedSearch;
    private @Nullable Entity nativeGoalEntity;
    private @Nullable SpaceFrame nativeGoalFrame;
    private Vec3 nativeGoalLocal = Vec3.ZERO;
    private Vec3 nativeProgressLocal = Vec3.ZERO;
    private int nativeProgressNode;
    private long nativeProgressTick;
    private @Nullable UUID nativeBlockedEntity;
    private long nativeBlockedUntil;
    private @Nullable SpacePath awaitingJumpLift;
    private int awaitingJumpNode = -1;
    private long awaitingJumpSince;

    private void clearAwaitingJump() {
        awaitingJumpLift = null;
        awaitingJumpNode = -1;
    }

    static boolean hasJumpLift(Vec3 feet, Vec3 takeoff, double verticalVelocity) {
        return verticalVelocity > 0.035 && feet.y >= takeoff.y - 0.02;
    }

    private static final int RESULT_TTL_TICKS = 40;
    private static final int ABANDON_SEARCH_AFTER_TICKS = 30;
    private static final int CLAIM_READY_ROUTE_TICKS = 10;
    private static final double SEARCH_ORIGIN_TOLERANCE_SQR = 0.36;
    private static final double SEARCH_GOAL_TOLERANCE_SQR = 0.36;
    private static final double SEARCH_TRANSFORM_DRIFT_SQR = 3.0 * 3.0;
    private static final double FOREIGN_FRAME_SEARCH_DRIFT_SQR = 9.0 * 9.0;

    static double allowedStartTransformDriftSqr(SpaceFrame source, SpaceFrame target) {
        return !source.isWorld() && !source.equals(target)
                ? FOREIGN_FRAME_SEARCH_DRIFT_SQR
                : SEARCH_TRANSFORM_DRIFT_SQR;
    }

    static boolean invalidatedByTransformDrift(
            SpaceFrame source, SpaceFrame target, double sourceDriftSqr, double goalDriftSqr) {
        if (!source.isWorld() && source.equals(target)) return false;
        double allowedGoal = target.isWorld() ? SEARCH_TRANSFORM_DRIFT_SQR : FOREIGN_FRAME_SEARCH_DRIFT_SQR;
        return sourceDriftSqr > allowedStartTransformDriftSqr(source, target) || goalDriftSqr > allowedGoal;
    }

    static boolean isCooperativePath(@Nullable Path route) {
        return route instanceof SpacePath;
    }

    private record GoalAnchor(SpaceFrame frame, Vec3 localFeet) {
        Vec3 worldFeet() {
            return frame.toWorld(localFeet);
        }

        boolean samePlace(@Nullable GoalAnchor other) {
            return other != null
                    && frame.equals(other.frame)
                    && localFeet.distanceToSqr(other.localFeet) <= SEARCH_GOAL_TOLERANCE_SQR;
        }
    }

    private static boolean sameDestination(
            BlockPos expectedTarget,
            @Nullable Entity expectedEntity,
            SpaceFrame expectedFrame,
            Vec3 expectedLocalGoal,
            @Nullable GoalAnchor expectedAnchor,
            BlockPos actualTarget,
            @Nullable Entity actualEntity,
            SpaceFrame actualFrame,
            Vec3 actualWorldGoal,
            @Nullable GoalAnchor actualAnchor) {
        if (expectedEntity != actualEntity || !expectedFrame.equals(actualFrame)) return false;
        if (expectedAnchor != null || actualAnchor != null)
            return expectedAnchor != null && expectedAnchor.samePlace(actualAnchor);
        if (actualEntity != null)
            return expectedLocalGoal.distanceToSqr(actualFrame.toLocal(actualWorldGoal)) <= SEARCH_GOAL_TOLERANCE_SQR;
        return expectedTarget.equals(actualTarget)
                && expectedLocalGoal.distanceToSqr(actualFrame.toLocal(actualWorldGoal)) <= SEARCH_GOAL_TOLERANCE_SQR;
    }

    private static boolean sameStart(SpaceFrame startFrame, Vec3 startLocal, Vec3 currentWorld) {
        return startLocal.distanceToSqr(startFrame.toLocal(currentWorld)) <= SEARCH_ORIGIN_TOLERANCE_SQR;
    }

    public GolemSpaceNavigation(Mob mob, Level level, PathNavigation nativeNavigation, boolean flying) {
        super(mob, level);
        this.nativeNavigation = nativeNavigation;
        this.flying = flying;
    }

    @Override
    protected PathFinder createPathFinder(int maxVisitedNodes) {
        nodeEvaluator = new WalkNodeEvaluator();
        return new PathFinder(nodeEvaluator, maxVisitedNodes);
    }

    @Override
    protected Vec3 getTempMobPos() {
        return mob.position();
    }

    @Override
    protected boolean canUpdatePath() {
        return true;
    }

    @Override
    protected @Nullable Path createPath(
            Set<BlockPos> targets, int regionOffset, boolean offsetUpward, int accuracy, float followRange) {
        BlockPos target = targets.stream()
                .min(Comparator.comparingDouble(
                        pos -> mob.position().distanceToSqr(LevelSpaces.worldCenter(level, pos))))
                .orElse(null);
        if (target == null) return null;
        return createPathTo(
                target,
                LevelSpaces.worldCenter(level, target),
                LevelSpaces.frameOf(level, target),
                null,
                accuracy,
                followRange);
    }

    @Override
    public @Nullable Path createPath(Entity entity, int accuracy) {
        if (!entity.isAlive()) return null;
        return createPathTo(
                BlockPos.containing(entity.position()),
                entity.position(),
                LevelSpaces.trackedFrame(entity),
                entity,
                accuracy,
                (float) mob.getAttributeValue(Attributes.FOLLOW_RANGE));
    }

    @Override
    public boolean moveTo(Entity entity, double speed) {
        SpaceFrame frame = LevelSpaces.trackedFrame(mob);
        if (!frame.isWorld()
                && entity == nativeGoalEntity
                && frame.equals(nativeGoalFrame)
                && frame.equals(LevelSpaces.trackedFrame(entity))
                && path != null
                && !(path instanceof SpacePath)
                && !path.isDone()
                && entity.isAlive()
                && frame.toLocal(entity.position()).distanceToSqr(nativeGoalLocal) <= NATIVE_GOAL_LOCAL_TOLERANCE_SQR) {
            return true;
        }
        Path route = createPath(entity, frame.isWorld() ? 0 : 1);
        boolean accepted = moveTo(route, speed);
        if (accepted
                && route != null
                && !(route instanceof SpacePath)
                && !frame.isWorld()
                && frame.equals(LevelSpaces.trackedFrame(entity))) {
            nativeGoalEntity = entity;
            nativeGoalFrame = frame;
            nativeGoalLocal = frame.toLocal(entity.position());
            nativeProgressLocal = frame.toLocal(mob.position());
            nativeProgressNode = route.getNextNodeIndex();
            nativeProgressTick = level.getGameTime();
        }
        return accepted;
    }

    private void clearNativeTracking() {
        nativeGoalEntity = null;
        nativeGoalFrame = null;
    }

    private void tickNativeProgress() {
        if (nativeGoalEntity == null) return;
        SpaceFrame frame = LevelSpaces.trackedFrame(mob);
        if (!frame.equals(nativeGoalFrame)
                || !nativeGoalEntity.isAlive()
                || !frame.equals(LevelSpaces.trackedFrame(nativeGoalEntity))) {
            clearNativeTracking();
            return;
        }
        if (path == null || path.isDone()) {
            if (mob.distanceToSqr(nativeGoalEntity) > 3.5) {
                rejectStalledNativeRoute();
            } else {
                clearNativeTracking();
            }
            return;
        }
        Vec3 local = frame.toLocal(mob.position());
        int node = path.getNextNodeIndex();
        if ((mob.onGround() && local.subtract(nativeProgressLocal).horizontalDistanceSqr() >= NATIVE_PROGRESS_LOCAL_SQR)
                || node > nativeProgressNode) {
            nativeProgressLocal = local;
            nativeProgressNode = node;
            nativeProgressTick = level.getGameTime();
            return;
        }
        if (level.getGameTime() - nativeProgressTick <= NATIVE_STUCK_TICKS) return;
        rejectStalledNativeRoute();
    }

    private void rejectStalledNativeRoute() {
        if (nativeGoalEntity == null) return;
        nativeBlockedEntity = nativeGoalEntity.getUUID();
        nativeBlockedUntil = level.getGameTime() + NATIVE_FALLBACK_TICKS;
        nativeNavigation.stop();
        path = null;
        clearNativeTracking();
        holdPosition();
    }

    private @Nullable Path createPathTo(
            BlockPos target,
            Vec3 worldTarget,
            SpaceFrame targetFrame,
            @Nullable Entity targetEntity,
            int accuracy,
            float followRange) {
        return createPathTo(target, worldTarget, targetFrame, targetEntity, null, accuracy, followRange);
    }

    public boolean moveToFrame(SpaceFrame frame, Vec3 localFeet, double speed) {
        GoalAnchor anchor = new GoalAnchor(frame, localFeet);
        if (path instanceof SpacePath current
                && !current.isDone()
                && current.anchor != null
                && current.anchor.samePlace(anchor)
                && valid(current, flying || mob.onGround())) {
            return true;
        }
        Vec3 goalWorld = anchor.worldFeet();
        BlockPos key = BlockPos.containing(goalWorld);
        Path candidate = createPathTo(
                key, goalWorld, frame, null, anchor, 1, (float) mob.getAttributeValue(Attributes.FOLLOW_RANGE));
        return candidate != null && moveTo(candidate, speed);
    }

    private @Nullable Path createPathTo(
            BlockPos target,
            Vec3 worldTarget,
            SpaceFrame targetFrame,
            @Nullable Entity targetEntity,
            @Nullable GoalAnchor anchor,
            int accuracy,
            float followRange) {
        var sourceFrame = LevelSpaces.trackedFrame(mob);
        boolean sameFrame = sourceFrame.equals(targetFrame);
        boolean ordinaryWorld = sourceFrame.isWorld()
                && targetFrame.isWorld()
                && LevelSpaces.framesTouching(level, new AABB(mob.position(), worldTarget).inflate(2.0)).stream()
                        .allMatch(frame -> frame.isWorld());
        boolean nativeRecovery = targetEntity != null
                && targetEntity.getUUID().equals(nativeBlockedEntity)
                && (level.getGameTime() < nativeBlockedUntil
                        || path instanceof SpacePath current
                                && current.targetEntity == targetEntity
                                && !current.isDone());
        boolean canUseNative =
                anchor == null && sameFrame && (!sourceFrame.isWorld() || ordinaryWorld) && !nativeRecovery;
        if (canUseNative) {
            Vec3 start = mob.position();
            long now = level.getGameTime();
            boolean customPending = pendingSearch != null
                    && pendingSearch.matches(target, targetEntity, targetFrame, start, worldTarget, anchor);
            boolean customCompleted = finishedSearch != null
                    && finishedSearch.matches(target, targetEntity, targetFrame, start, worldTarget, anchor, now);
            if (!customPending && !customCompleted) {
                Path nativePath = targetEntity != null
                        ? nativeNavigation.createPath(targetEntity, accuracy)
                        : nativeNavigation.createPath(target, accuracy);
                if (ordinaryWorld) return nativePath;
                if (nativePath != null) {
                    double reachSqr = targetEntity != null ? 3.5 : Math.max(1.5, accuracy * accuracy + 0.5);
                    Vec3 endpoint = pathEndWorld(level, nativePath);
                    if (endpoint.distanceToSqr(worldTarget) <= reachSqr) {
                        return nativePath;
                    }
                }
            }
        }
        if (path instanceof SpacePath current
                && !current.isDone()
                && (anchor == null
                        ? current.anchor == null && current.getTarget().equals(target)
                        : current.anchor != null && current.anchor.samePlace(anchor))
                && current.targetEntity == targetEntity
                && valid(current, flying || mob.onGround())) {
            return current;
        }
        return findPath(target, worldTarget, targetFrame, targetEntity, anchor, accuracy, followRange);
    }

    public boolean hasPendingSearch() {
        return pendingSearch != null;
    }

    public boolean hasReadySearch() {
        return finishedSearch != null
                && finishedSearch.result != null
                && level.getGameTime() <= finishedSearch.expires();
    }

    @Override
    public @Nullable BlockPos getTargetPos() {
        return path == null ? null : path.getTarget();
    }

    @Override
    public boolean moveTo(@Nullable Path route, double speed) {
        if (route == null) {
            stop();
            return false;
        }
        double walkingSpeed = flying ? speed : Math.min(speed, 1.0);
        speedModifier = walkingSpeed;
        if (route != path) {
            clearAwaitingJump();
            clearNativeTracking();
            path = route;
            routeAge = 0;
            stalled = 0;
            progressNode = -1;
            bestDistance = Double.POSITIVE_INFINITY;
        }
        if (route instanceof SpacePath) {
            nativeNavigation.stop();
            return !route.isDone();
        }
        return nativeNavigation.moveTo(route, walkingSpeed);
    }

    @Override
    public void tick() {
        tickPendingSearch();
        if (!(path instanceof SpacePath route)) {
            nativeNavigation.tick();
            path = nativeNavigation.getPath();
            tickNativeProgress();
            return;
        }
        if (route.isDone()) {
            holdPosition();
            return;
        }
        routeAge++;
        boolean checkCollision = routeAge % VALIDATE_EVERY == 0 && (flying || mob.onGround());
        if (!valid(route, checkCollision)) {
            int rejectedNode = route.getNextNodeIndex();
            if (!flying
                    && rejectedNode < route.points.size()
                    && route.jumpEdge(rejectedNode)
                    && rejectedNode > 0
                    && mob.getY() < route.points.get(rejectedNode - 1).worldFeet().y - 0.9) {
                avoided = route.points.get(rejectedNode);
                avoidedTarget = route.getTarget();
                avoidUntil = level.getGameTime() + 160;
            }
            BlockPos target = route.getTarget();
            finishedSearch = null;
            stop();
            Path replanned = route.anchor != null
                    ? createPathTo(
                            BlockPos.containing(route.anchor.worldFeet()),
                            route.anchor.worldFeet(),
                            route.anchor.frame(),
                            null,
                            route.anchor,
                            1,
                            (float) mob.getAttributeValue(Attributes.FOLLOW_RANGE))
                    : route.targetEntity == null ? createPath(target, 1) : createPath(route.targetEntity, 1);
            moveTo(replanned, speedModifier);
            return;
        }
        Vec3 next = route.points.get(route.getNextNodeIndex()).worldFeet();
        if (mob.position().distanceToSqr(next) < 0.12) {
            route.advance();
            if (route.isDone()) {
                holdPosition();
                return;
            }
            next = route.points.get(route.getNextNodeIndex()).worldFeet();
        }
        double remaining = mob.position().distanceToSqr(next);
        if (progressNode != route.getNextNodeIndex() || remaining < bestDistance - 0.01) {
            progressNode = route.getNextNodeIndex();
            bestDistance = remaining;
            stalled = 0;
        } else if (++stalled > 40) {
            recordRecentFailedAscent(route, route.getNextNodeIndex());
            avoided = route.points.get(route.getNextNodeIndex());
            avoidedTarget = route.getTarget();
            avoidUntil = level.getGameTime() + 100;
            stop();
            return;
        }
        double horizontalDistanceSqr = mob.position().subtract(next).horizontalDistanceSqr();
        int node = route.getNextNodeIndex();
        boolean needsJump = route.jumpEdge(node);
        boolean stagedJump = needsJump
                && node > 0
                && shouldStageJump(
                        flying,
                        route.points.get(node - 1).frame(),
                        route.points.get(node).frame());
        var frame = LevelSpaces.trackedFrame(mob);
        double walkingSpeed = !flying && !frame.isWorld() && frame.directionToWorld(new Vec3(0, 1, 0)).y < 0.98
                ? speedModifier * 0.65
                : speedModifier;
        Vec3 launch = stagedJump ? jumpTakeoff(route, node).worldFeet() : next;
        if (awaitingJumpLift == route && awaitingJumpNode == node) {
            if (hasJumpLift(mob.position(), launch, mob.getDeltaMovement().y)) {
                clearAwaitingJump();
            } else {
                long waiting = level.getGameTime() - awaitingJumpSince;
                if (waiting >= 5 || mob.getY() < launch.y - 0.18) {
                    recordFailedAscent(route, node);
                    avoided = route.points.get(node);
                    avoidedTarget = route.getTarget();
                    avoidUntil = level.getGameTime() + 100;
                    stop();
                    return;
                }
                if (waiting >= 2 && mob.onGround()) mob.getJumpControl().jump();
                mob.getMoveControl().setWantedPosition(launch.x, launch.y, launch.z, Math.min(walkingSpeed, 0.25));
                return;
            }
        } else if (awaitingJumpLift != null) {
            clearAwaitingJump();
        }
        boolean readyToLaunch = !stagedJump || nearCrossFrameTakeoff(mob.position(), launch, next);
        if (stagedJump && mob.onGround() && !readyToLaunch) {
            mob.getMoveControl().setWantedPosition(launch.x, launch.y, launch.z, walkingSpeed);
            return;
        }
        if (!flying
                && mob.onGround()
                && needsJump
                && readyToLaunch
                && horizontalDistanceSqr > MIN_JUMP_FORWARD_DISTANCE_SQR
                && (!stagedJump || horizontalDistanceSqr <= JUMP_APPROACH_DISTANCE_SQR)) {
            mob.getJumpControl().jump();
            if (stagedJump) {
                awaitingJumpLift = route;
                awaitingJumpNode = node;
                awaitingJumpSince = level.getGameTime();
                recentJumpRoute = route;
                recentJumpNode = node;
                recentJumpTick = level.getGameTime();
                mob.getMoveControl().setWantedPosition(launch.x, launch.y, launch.z, Math.min(walkingSpeed, 0.35));
                return;
            }
        }
        if (stagedJump
                && !mob.onGround()
                && recentJumpRoute == route
                && recentJumpNode == node
                && isMovingDeckStairAscent(
                        route.points.get(node - 1).frame(),
                        route.points.get(node).frame(),
                        launch,
                        next)) {
            Vec3 original = mob.getDeltaMovement();
            Vec3 assisted =
                    movingStairAirAssist(mob.position(), original, launch, next, level.getGameTime() - recentJumpTick);
            if (assisted != original) {
                mob.setDeltaMovement(assisted);
            }
        }
        double speed = stagedJump ? speedModifier : walkingSpeed;
        mob.getMoveControl().setWantedPosition(next.x, next.y, next.z, speed);
    }

    static boolean isMovingDeckStairAscent(SpaceFrame departure, SpaceFrame landing, Vec3 takeoff, Vec3 target) {
        double rise = target.y - takeoff.y;
        return !departure.isWorld() && departure.equals(landing) && rise >= 0.75 && rise <= 1.0 + JUMP_RISE_EPSILON;
    }

    static Vec3 movingStairAirAssist(Vec3 feet, Vec3 velocity, Vec3 takeoff, Vec3 landing, long elapsedTicks) {
        if (elapsedTicks < 2 || elapsedTicks > 9) return velocity;
        double climbed = feet.y - takeoff.y;
        if (climbed < 0.90 || climbed > 1.40) return velocity;
        double dx = landing.x - feet.x;
        double dz = landing.z - feet.z;
        double distance = Math.hypot(dx, dz);
        if (distance < 0.50 || distance > 1.40) return velocity;
        double speedSqr = velocity.x * velocity.x + velocity.z * velocity.z;
        if (speedSqr >= 0.30 * 0.30) return velocity;
        double unitX = dx / distance;
        double unitZ = dz / distance;
        double forward = velocity.x * unitX + velocity.z * unitZ;
        double requested = Math.min(0.22, distance * 0.30);
        double additional = Math.min(0.09, requested - forward);
        if (additional <= 0.001) return velocity;
        return velocity.add(unitX * additional, 0, unitZ * additional);
    }

    static boolean shouldStageJump(boolean flying, SpaceFrame departure, SpaceFrame landing) {
        return !flying && (!departure.equals(landing) || !departure.isWorld());
    }

    static boolean nearCrossFrameTakeoff(Vec3 position, Vec3 takeoff, Vec3 landing) {
        if (Math.abs(position.y - takeoff.y) > 0.50) return false;
        Vec3 direction = new Vec3(landing.x - takeoff.x, 0, landing.z - takeoff.z);
        Vec3 delta = new Vec3(position.x - takeoff.x, 0, position.z - takeoff.z);
        if (delta.lengthSqr() <= CROSS_FRAME_TAKEOFF_RADIUS_SQR) return true;
        double length = direction.length();
        if (length < 0.001) return false;
        double ahead = delta.dot(direction) / length;
        double sidewaysSqr = delta.lengthSqr() - ahead * ahead;
        return ahead >= 0 && ahead <= 0.28 && sidewaysSqr <= CROSS_FRAME_TAKEOFF_RADIUS_SQR;
    }

    private GolemPathGeometry.Surface jumpTakeoff(SpacePath route, int node) {
        if (route.takeoffNode == node && route.cachedTakeoff != null) return route.cachedTakeoff;
        GolemPathGeometry.Surface source = route.points.get(node - 1);
        GolemPathGeometry.Surface landing = route.points.get(node);
        Vec3 from = source.worldFeet();
        Vec3 to = landing.worldFeet();
        double dx = to.x - from.x;
        double dz = to.z - from.z;
        double horizontal = Math.hypot(dx, dz);
        GolemPathGeometry.Surface takeoff = source;
        if (horizontal > 0.90) {
            for (double advance = 0.20; advance <= Math.min(0.80, horizontal - 0.40); advance += 0.20) {
                double x = from.x + dx / horizontal * advance;
                double z = from.z + dz / horizontal * advance;
                GolemPathGeometry.Surface candidate =
                        GolemPathGeometry.surface(level, mob, x, z, from.y - 0.85, from.y + 0.85);
                if (candidate == null || !candidate.frame().equals(source.frame())) break;
                if (!GolemPathGeometry.safeJumpLanding(level, mob, candidate)) break;
                Vec3 at = candidate.worldFeet();
                if (!edgeClear(from, at) || !jumpClear(at, to, route.jumpHeight)) break;
                takeoff = candidate;
            }
        }
        route.takeoffNode = node;
        route.cachedTakeoff = takeoff;
        return takeoff;
    }

    static boolean headOnMovingStairJump(SpaceFrame departure, SpaceFrame landing, Vec3 from, Vec3 to) {
        if (departure.isWorld() || !departure.equals(landing) || to.y - from.y < 0.65) return true;
        Vec3 localFrom = departure.toLocal(from);
        Vec3 localTo = departure.toLocal(to);
        double dx = Math.abs(localTo.x - localFrom.x);
        double dz = Math.abs(localTo.z - localFrom.z);
        double forward = Math.max(dx, dz);
        double lateral = Math.min(dx, dz);
        if (forward <= 0.40 || lateral > Math.max(0.15, forward * 0.28)) return false;
        double crossingAxis = dx >= dz ? localTo.z : localTo.x;
        double fraction = crossingAxis - Math.floor(crossingAxis);
        return Math.abs(fraction - 0.5) <= 0.30;
    }

    static boolean safeElevatedExit(SpaceFrame departure, SpaceFrame landing, Vec3 from, Vec3 to) {
        if (departure.isWorld() || !landing.isWorld() || departure.equals(landing)) return true;
        double rise = to.y - from.y;
        return rise < 0.45 || from.subtract(to).horizontalDistanceSqr() <= 0.82 * 0.82;
    }

    static double crossFrameJumpPenalty(Vec3 from, Vec3 to) {
        double gapSqr = from.subtract(to).horizontalDistanceSqr();
        return 0.5 + 2.25 * gapSqr + 0.75 * Math.max(0.0, to.y - from.y);
    }

    @Override
    public void recomputePath() {
        if (path instanceof SpacePath route) {
            BlockPos target = route.getTarget();
            path = null;
            Path replanned = route.anchor != null
                    ? createPathTo(
                            BlockPos.containing(route.anchor.worldFeet()),
                            route.anchor.worldFeet(),
                            route.anchor.frame(),
                            null,
                            route.anchor,
                            1,
                            (float) mob.getAttributeValue(Attributes.FOLLOW_RANGE))
                    : route.targetEntity == null ? createPath(target, 1) : createPath(route.targetEntity, 1);
            moveTo(replanned, speedModifier);
        } else {
            nativeNavigation.recomputePath();
        }
    }

    @Override
    public void stop() {
        clearAwaitingJump();
        recentJumpRoute = null;
        recentJumpNode = -1;
        super.stop();
        nativeNavigation.stop();
        clearNativeTracking();
        holdPosition();
    }

    private void holdPosition() {
        mob.getMoveControl().setWantedPosition(mob.getX(), mob.getY(), mob.getZ(), 0.0);
    }

    private boolean valid(SpacePath route, boolean checkCollision) {
        int node = route.getNextNodeIndex();
        Vec3 previous = node == 0 ? mob.position() : route.points.get(node - 1).worldFeet();
        Vec3 deviation = mob.position().subtract(previous);
        if (deviation.horizontalDistanceSqr() > 2.25 * 2.25 || Math.abs(deviation.y) > 3.0) return false;
        for (int i = node; i < Math.min(route.points.size(), node + 3); i++) {
            Vec3 next = route.points.get(i).worldFeet();
            Vec3 delta = next.subtract(previous);
            if (flying
                    ? delta.lengthSqr() > 3.0
                    : delta.horizontalDistanceSqr() > MAX_VALID_EDGE_HORIZONTAL_SQR
                            || delta.y > route.jumpHeight + 0.01
                            || delta.y < -Math.min(3, mob.getMaxFallDistance()) - 0.01) return false;
            if (checkCollision && i == route.getNextNodeIndex()) {
                Vec3 takeoff = i == 0 ? previous : route.points.get(i - 1).worldFeet();
                boolean clear = route.jumpEdge(i)
                        ? headOnMovingStairJump(
                                        route.points.get(i - 1).frame(),
                                        route.points.get(i).frame(),
                                        takeoff,
                                        next)
                                && safeElevatedExit(
                                        route.points.get(i - 1).frame(),
                                        route.points.get(i).frame(),
                                        takeoff,
                                        next)
                                && jumpClear(takeoff, next, route.jumpHeight)
                                && GolemPathGeometry.safeJumpLanding(level, mob, route.points.get(i))
                        : edgeClear(takeoff, next);
                boolean frameTransition = i > 0
                        && !route.points
                                .get(i - 1)
                                .frame()
                                .equals(route.points.get(i).frame());
                if (!clear || frameTransition && !GolemPathGeometry.safeJumpLanding(level, mob, route.points.get(i))) {
                    if (!clear) recordFailedAscent(route, i);
                    return false;
                }
            }
            previous = next;
        }
        Vec3 endpoint = route.points.getLast().worldFeet();
        Vec3 goal = route.anchor != null
                ? route.anchor.worldFeet()
                : route.targetEntity == null
                        ? LevelSpaces.worldCenter(level, route.getTarget())
                        : route.targetEntity.position();
        if (route.targetEntity != null
                && (!route.targetEntity.isAlive()
                        || !LevelSpaces.trackedFrame(route.targetEntity).equals(route.targetFrame))) return false;
        if (endpoint.distanceToSqr(goal) > route.reachSqr) return false;
        return true;
    }

    static Vec3 pathEndWorld(Level level, Path candidate) {
        Node end = candidate.getEndNode();
        if (end == null) return Vec3.ZERO;
        return candidate instanceof SpacePath route
                ? route.points.getLast().worldFeet()
                : LevelSpaces.worldCenter(level, end.asBlockPos());
    }

    private @Nullable SpacePath findPath(
            BlockPos target,
            Vec3 goal,
            SpaceFrame targetFrame,
            @Nullable Entity targetEntity,
            @Nullable GoalAnchor anchor,
            int accuracy,
            float range) {
        Vec3 start = mob.position();
        long now = level.getGameTime();
        if (finishedSearch != null) {
            if (finishedSearch.matches(target, targetEntity, targetFrame, start, goal, anchor, now)) {
                return finishedSearch.result;
            }
            if (finishedSearch.result != null
                    && path != finishedSearch.result
                    && now <= finishedSearch.completedTick + CLAIM_READY_ROUTE_TICKS
                    && sameStart(finishedSearch.startFrame, finishedSearch.startLocal, start)) {
                if (level instanceof ServerLevel server) GolemPathSearchBudget.markDeferred(server, mob.getUUID());
                return null;
            }
        }
        if (pendingSearch != null) {
            if (pendingSearch.matches(target, targetEntity, targetFrame, start, goal, anchor)) {
                if (level instanceof ServerLevel server) GolemPathSearchBudget.markDeferred(server, mob.getUUID());
                return null;
            }
            if (now - pendingSearch.lastRequestedTick <= ABANDON_SEARCH_AFTER_TICKS) {
                if (level instanceof ServerLevel server) GolemPathSearchBudget.markDeferred(server, mob.getUUID());
                return null;
            }
            pendingSearch = null;
        }
        finishedSearch = null;
        if (level instanceof ServerLevel
                && target.equals(failedTarget)
                && (targetEntity == null
                        ? failedEntity == null
                        : targetEntity.getUUID().equals(failedEntity))
                && targetFrame.equals(failedFrame)
                && now < retryAfter
                && start.distanceToSqr(failedStart) < 0.04
                && goal.distanceToSqr(failedGoal) < 0.04) return null;
        if (start.distanceToSqr(goal) > range * range) return null;
        GolemPathGeometry.Surface first = flying
                ? new GolemPathGeometry.Surface(WorldFrame.INSTANCE, start)
                : GolemPathGeometry.surface(level, mob, start.x, start.z, start.y - 1.0, start.y + 0.1);
        if (first == null && !flying) {
            first = GolemPathGeometry.startingSurface(
                    level, mob, start.x, start.z, start.y - 1.0, start.y + mob.maxUpStep() + 0.1);
        }
        if (first == null && !flying && mob.onGround()) {
            for (int dx = -1; dx <= 1; dx++) {
                for (int dz = -1; dz <= 1; dz++) {
                    if (dx == 0 && dz == 0) continue;
                    GolemPathGeometry.Surface recovery = GolemPathGeometry.startingSurface(
                            level,
                            mob,
                            start.x + dx * 0.25,
                            start.z + dz * 0.25,
                            start.y - 1.0,
                            start.y + mob.maxUpStep() + 0.1);
                    if (recovery != null
                            && (first == null
                                    || recovery.worldFeet().distanceToSqr(goal)
                                            < first.worldFeet().distanceToSqr(goal))) first = recovery;
                }
            }
        }
        if (first == null) {
            failedTarget = target.immutable();
            failedEntity = targetEntity == null ? null : targetEntity.getUUID();
            failedFrame = targetFrame;
            failedStart = start;
            failedGoal = goal;
            retryAfter = now + 20;
            return null;
        }
        SearchJob job = new SearchJob(
                first, target.immutable(), targetFrame, targetEntity, anchor, start, goal, accuracy, range, now);
        if (!(level instanceof ServerLevel server)) {
            while (!job.finished) job.advance(Long.MAX_VALUE);
            return job.result;
        }
        pendingSearch = job;
        GolemPathSearchBudget.markDeferred(server, mob.getUUID());
        return null;
    }

    private void tickPendingSearch() {
        if (pendingSearch == null || !(level instanceof ServerLevel server)) return;
        SearchJob job = pendingSearch;
        if (level.getGameTime() - job.lastRequestedTick > ABANDON_SEARCH_AFTER_TICKS) {
            pendingSearch = null;
            return;
        }
        Vec3 now = mob.position();
        if (job.targetEntity != null
                && (!job.targetEntity.isAlive()
                        || !LevelSpaces.trackedFrame(job.targetEntity).equals(job.targetFrame))) {
            pendingSearch = null;
            return;
        }
        Vec3 currentGoal = job.currentGoal();
        boolean movedLocally = !sameStart(job.startFrame, job.startLocal, now);
        boolean changedDestination = !sameDestination(
                job.target,
                job.targetEntity,
                job.targetFrame,
                job.goalLocal,
                job.anchor,
                job.target,
                job.targetEntity,
                job.targetFrame,
                currentGoal,
                job.anchor);
        double sourceDrift = job.startFrame.toWorld(job.startLocal).distanceToSqr(job.start);
        double goalDrift = job.targetFrame.toWorld(job.goalLocal).distanceToSqr(job.goal);
        if (movedLocally
                || changedDestination
                || invalidatedByTransformDrift(job.startFrame, job.targetFrame, sourceDrift, goalDrift)) {
            pendingSearch = null;
            return;
        }
        if (!GolemPathSearchBudget.tryAcquire(server, mob.getUUID())) return;
        long allotted = GolemPathSearchBudget.availableNanos(server);
        if (allotted <= 0) return;
        long begun = System.nanoTime();
        job.advance(begun + allotted);
        long spent = System.nanoTime() - begun;
        GolemPathSearchBudget.recordWork(server, spent);
        if (!job.finished) return;
        pendingSearch = null;
        finishedSearch = new SearchOutcome(
                job.target,
                job.targetEntity,
                job.targetFrame,
                job.anchor,
                job.startFrame,
                job.startLocal,
                job.goalLocal,
                job.result,
                level.getGameTime(),
                level.getGameTime() + RESULT_TTL_TICKS);
        if (job.result == null) {
            failedTarget = job.target;
            failedEntity = job.targetEntity == null ? null : job.targetEntity.getUUID();
            failedFrame = job.targetFrame;
            failedStart = job.start;
            failedGoal = job.goal;
            retryAfter = level.getGameTime() + 40;
        }
    }

    private record SearchOutcome(
            BlockPos target,
            @Nullable Entity targetEntity,
            SpaceFrame targetFrame,
            @Nullable GoalAnchor anchor,
            SpaceFrame startFrame,
            Vec3 startLocal,
            Vec3 goalLocal,
            @Nullable SpacePath result,
            long completedTick,
            long expires) {
        boolean matches(
                BlockPos requested,
                @Nullable Entity entity,
                SpaceFrame frame,
                Vec3 currentStart,
                Vec3 currentGoal,
                @Nullable GoalAnchor newAnchor,
                long now) {
            return now <= expires
                    && sameDestination(
                            target,
                            targetEntity,
                            targetFrame,
                            goalLocal,
                            anchor,
                            requested,
                            entity,
                            frame,
                            currentGoal,
                            newAnchor)
                    && sameStart(startFrame, startLocal, currentStart);
        }
    }

    private final class SearchJob {
        private final GolemPathGeometry.Surface first;
        private final BlockPos target;
        private final SpaceFrame targetFrame;
        private final @Nullable Entity targetEntity;
        private final @Nullable GoalAnchor anchor;
        private final SpaceFrame startFrame;
        private final Vec3 startLocal;
        private final Vec3 goalLocal;
        private final Vec3 start;
        private final Vec3 goal;
        private final int accuracy;
        private final float range;
        private long lastRequestedTick;
        private final List<SearchVariant> variants = new ArrayList<>();
        private int variantIndex;
        private @Nullable SearchVariant active;
        private @Nullable SpacePath result;
        private boolean finished;

        SearchJob(
                GolemPathGeometry.Surface first,
                BlockPos target,
                SpaceFrame targetFrame,
                @Nullable Entity targetEntity,
                @Nullable GoalAnchor anchor,
                Vec3 start,
                Vec3 goal,
                int accuracy,
                float range,
                long requestedTick) {
            this.first = first;
            this.target = target;
            this.targetFrame = targetFrame;
            this.targetEntity = targetEntity;
            this.anchor = anchor;
            this.startFrame = LevelSpaces.trackedFrame(mob);
            this.startLocal = startFrame.toLocal(start);
            this.goalLocal = targetFrame.toLocal(goal);
            this.start = start;
            this.goal = goal;
            this.accuracy = accuracy;
            this.range = range;
            this.lastRequestedTick = requestedTick;
            boolean sameDeck = !first.frame().isWorld() && first.frame().equals(targetFrame);
            double jump = 1.0;
            if (!flying && accuracy != 0) {
                Vec3 up = first.frame().directionToWorld(new Vec3(0, 1, 0));
                jump = !first.frame().equals(targetFrame)
                        ? 1.20
                        : !first.frame().isWorld() && up.y > 0.5 ? 1.0 + Math.min(0.35, up.horizontalDistance()) : 1.0;
            }
            if (sameDeck) variants.add(new SearchVariant(GRID, 1.0, true));
            if (sameDeck && jump > 1.01) variants.add(new SearchVariant(GRID, jump, true));
            if (sameDeck && !flying && accuracy != 0) variants.add(new SearchVariant(GRID / 2, jump, true));
            variants.add(new SearchVariant(GRID, 1.0, false));
            if (!flying && accuracy != 0) {
                if (jump > 1.01) variants.add(new SearchVariant(GRID, jump, false));
                if (!sameDeck && !first.frame().isWorld()) variants.add(new SearchVariant(GRID / 2, jump, true));
                variants.add(new SearchVariant(GRID / 2, jump, false));
            }
        }

        double reachSqr() {
            return anchor != null ? 0.75 * 0.75 : Math.max(1.0, accuracy * accuracy + 0.5);
        }

        Vec3 currentGoal() {
            return anchor != null
                    ? anchor.worldFeet()
                    : targetEntity != null ? targetEntity.position() : targetFrame.toWorld(goalLocal);
        }

        boolean matches(
                BlockPos requested,
                @Nullable Entity entity,
                SpaceFrame frame,
                Vec3 currentStart,
                Vec3 currentGoal,
                @Nullable GoalAnchor requestedAnchor) {
            boolean match = sameDestination(
                            target,
                            targetEntity,
                            targetFrame,
                            goalLocal,
                            anchor,
                            requested,
                            entity,
                            frame,
                            currentGoal,
                            requestedAnchor)
                    && sameStart(startFrame, startLocal, currentStart);
            if (match) lastRequestedTick = level.getGameTime();
            return match;
        }

        void advance(long deadline) {
            while (!finished && System.nanoTime() < deadline) {
                if (active == null) {
                    if (variantIndex >= variants.size()) {
                        finished = true;
                        return;
                    }
                    active = variants.get(variantIndex++);
                }
                active.advanceOne();
                if (active.found != null) {
                    result = active.found;
                    finished = true;
                } else if (active.finished) {
                    active = null;
                }
            }
        }

        private final class SearchVariant {
            private final double grid;
            private final double jumpHeight;
            private final boolean localGrid;
            private final int limit;
            private final int dyCount;
            private final int width;
            private final PriorityQueue<Step> open =
                    new PriorityQueue<>(Comparator.comparingDouble(step -> step.cost + 1.5 * step.estimate));
            private final Map<BlockPos, Double> best = new HashMap<>();
            private final Map<SurfaceQuery, Optional<GolemPathGeometry.Surface>> surfaces = new HashMap<>();
            private @Nullable Step expanding;
            private @Nullable SpacePath found;
            private boolean finished;
            private int neighborIndex;
            private int visited;

            SearchVariant(double grid, double jumpHeight, boolean localGrid) {
                this.grid = grid;
                this.jumpHeight = jumpHeight;
                this.localGrid = localGrid;
                this.limit = grid == GRID ? 2 : 4;
                this.dyCount = flying ? 3 : 1;
                this.width = 2 * limit + 1;
                Step root = new Step(first, null, 0, first.worldFeet().distanceTo(currentGoal()), false);
                open.add(root);
                best.put(key(localGrid ? first.localFeet() : first.worldFeet(), grid), 0.0);
            }

            void advanceOne() {
                if (expanding == null) {
                    int max = grid == GRID ? MAX_VISITED : MAX_VISITED / 4;
                    if (open.isEmpty() || visited >= max) {
                        finished = true;
                        return;
                    }
                    Step step = open.remove();
                    visited++;
                    Vec3 from = step.surface.worldFeet();
                    BlockPos fromKey = key(localGrid ? first.frame().toLocal(from) : from, grid);
                    if (step.cost > best.getOrDefault(fromKey, Double.POSITIVE_INFINITY)) return;
                    if (from.distanceToSqr(currentGoal()) <= reachSqr()) {
                        List<GolemPathGeometry.Surface> points = new ArrayList<>();
                        List<Boolean> jumpEdges = new ArrayList<>();
                        for (Step cursor = step; cursor != null; cursor = cursor.previous) {
                            points.add(cursor.surface);
                            jumpEdges.add(cursor.jumpFromPrevious);
                        }
                        Collections.reverse(points);
                        Collections.reverse(jumpEdges);
                        found = new SpacePath(
                                points, jumpEdges, target, targetFrame, targetEntity, anchor, reachSqr(), jumpHeight);
                        return;
                    }
                    expanding = step;
                    neighborIndex = 0;
                    return;
                }
                int total = width * width * dyCount;
                if (neighborIndex >= total) {
                    expanding = null;
                    return;
                }
                int index = neighborIndex++;
                int dx = index / (width * dyCount) - limit;
                int dz = (index / dyCount) % width - limit;
                int dy = flying ? index % dyCount - 1 : 0;
                if (Math.abs(dx) == limit && Math.abs(dz) == limit) return;
                if (flying && (Math.abs(dx) > 1 || Math.abs(dz) > 1)) return;
                if (dx == 0 && dz == 0 && dy == 0) return;
                Vec3 from = expanding.surface.worldFeet();
                double spacing = flying ? GRID : grid;
                Vec3 offset = localGrid
                        ? first.frame().toWorld(first.frame().toLocal(from).add(dx * spacing, 0, dz * spacing))
                        : from.add(dx * spacing, 0, dz * spacing);
                GolemPathGeometry.Surface surface = flying
                        ? new GolemPathGeometry.Surface(
                                WorldFrame.INSTANCE, new Vec3(offset.x, from.y + dy * spacing, offset.z))
                        : surface(
                                surfaces,
                                offset.x,
                                offset.z,
                                from.y - Math.min(3, mob.getMaxFallDistance()),
                                from.y + Math.max(jumpHeight, mob.maxUpStep()) + SURFACE_RAY_MARGIN);
                if (surface == null) return;
                if (!flying
                        && !expanding.surface.frame().equals(surface.frame())
                        && !GolemPathGeometry.safeJumpLanding(level, mob, surface)) return;
                Vec3 to = surface.worldFeet();
                if (avoided != null
                        && target.equals(avoidedTarget)
                        && level.getGameTime() < avoidUntil
                        && surface.frame().equals(avoided.frame())
                        && surface.localFeet().distanceToSqr(avoided.localFeet()) < 0.09) return;
                if (!flying && !allowableJumpRise(to.y - from.y, Math.max(jumpHeight, mob.maxUpStep()))) return;
                if (to.distanceToSqr(startFrame.toWorld(startLocal)) > range * range) return;
                double walkingCost = expanding.cost + from.distanceTo(to);
                BlockPos node = key(localGrid ? first.frame().toLocal(to) : to, grid);
                if (walkingCost >= best.getOrDefault(node, Double.POSITIVE_INFINITY)) return;
                boolean supported = edgeClear(from, to, surfaces);
                boolean leap = !supported
                        && !flying
                        && headOnMovingStairJump(expanding.surface.frame(), surface.frame(), from, to)
                        && safeElevatedExit(expanding.surface.frame(), surface.frame(), from, to)
                        && jumpClear(from, to, jumpHeight)
                        && GolemPathGeometry.safeJumpLanding(level, mob, surface);
                if (!supported && !leap) return;
                if (leap && to.y - from.y >= 0.65 && recentlyFailedAscent(surface)) return;
                double cost = walkingCost
                        + (leap
                                ? expanding.surface.frame().equals(surface.frame())
                                        ? 0.5
                                        : crossFrameJumpPenalty(from, to)
                                : 0.0);
                if (cost >= best.getOrDefault(node, Double.POSITIVE_INFINITY)) return;
                best.put(node, cost);
                open.add(new Step(surface, expanding, cost, to.distanceTo(currentGoal()), leap));
            }
        }
    }

    private GolemPathGeometry.@Nullable Surface surface(
            Map<SurfaceQuery, Optional<GolemPathGeometry.Surface>> cache,
            double x,
            double z,
            double minY,
            double maxY) {
        return cache.computeIfAbsent(
                        new SurfaceQuery(x, z, minY, maxY),
                        ignored -> Optional.ofNullable(GolemPathGeometry.surface(level, mob, x, z, minY, maxY)))
                .orElse(null);
    }

    private boolean edgeClear(Vec3 from, Vec3 to) {
        return edgeClear(from, to, new HashMap<>());
    }

    boolean jumpClear(Vec3 from, Vec3 to) {
        return jumpClear(from, to, 1.0);
    }

    private boolean jumpClear(Vec3 from, Vec3 to, double jumpHeight) {
        double horizontal = from.subtract(to).horizontalDistanceSqr();
        if (horizontal <= 0.40 * 0.40
                || horizontal > 1.55 * 1.55
                || !allowableJumpRise(to.y - from.y, jumpHeight)
                || to.y - from.y < -1) return false;
        for (int i = 1; i < 8; i++) {
            double t = (double) i / 8;
            double height =
                    Math.min(jumpHeight + 0.2, (to.y - from.y) * t + (jumpHeight - 0.3) * Math.sin(Math.PI * t));
            Vec3 point = new Vec3(from.x + (to.x - from.x) * t, from.y + height + 0.001, from.z + (to.z - from.z) * t);
            if (!GolemPathGeometry.clear(level, mob, GolemPathGeometry.body(mob, point))) return false;
        }
        return true;
    }

    private boolean edgeClear(Vec3 from, Vec3 to, Map<SurfaceQuery, Optional<GolemPathGeometry.Surface>> cache) {
        int samples = Math.max(1, (int) Math.ceil(from.distanceTo(to) / 0.2));
        double previousFeetY = from.y;
        for (int i = 1; i <= samples; i++) {
            Vec3 point = from.lerp(to, (double) i / samples);
            if (!flying) {
                var surface = surface(
                        cache,
                        point.x,
                        point.z,
                        Math.min(from.y, to.y) - 0.1,
                        Math.max(from.y, to.y) + mob.maxUpStep());
                if (surface == null) return false;
                point = surface.worldFeet();
                if (point.y - previousFeetY > mob.maxUpStep() + 0.05) return false;
                previousFeetY = point.y;
            }
            double half = mob.getBbWidth() / 2.0;
            if (!GolemPathGeometry.clear(
                    level,
                    mob,
                    new AABB(
                            point.x - half,
                            point.y + 1.0E-4,
                            point.z - half,
                            point.x + half,
                            point.y + mob.getBbHeight(),
                            point.z + half))) return false;
        }
        return true;
    }

    private static BlockPos key(Vec3 pos, double grid) {
        return BlockPos.containing(pos.x / grid, pos.y / grid, pos.z / grid);
    }

    private record SurfaceQuery(double x, double z, double minY, double maxY) {}

    private record Step(
            GolemPathGeometry.Surface surface,
            @Nullable Step previous,
            double cost,
            double estimate,
            boolean jumpFromPrevious) {}

    private static final class SpacePath extends Path {
        private final List<GolemPathGeometry.Surface> points;
        private final List<Boolean> jumpEdges;
        private final SpaceFrame targetFrame;
        private final @Nullable Entity targetEntity;
        private final @Nullable GoalAnchor anchor;
        private final double reachSqr;
        private final double jumpHeight;
        private int takeoffNode = -1;
        private GolemPathGeometry.@Nullable Surface cachedTakeoff;

        private SpacePath(
                List<GolemPathGeometry.Surface> points,
                List<Boolean> jumpEdges,
                BlockPos target,
                SpaceFrame targetFrame,
                @Nullable Entity targetEntity,
                @Nullable GoalAnchor anchor,
                double reachSqr,
                double jumpHeight) {
            super(
                    points.stream()
                            .map(point -> {
                                BlockPos pos = BlockPos.containing(point.worldFeet());
                                return new Node(pos.getX(), pos.getY(), pos.getZ());
                            })
                            .toList(),
                    target,
                    true);
            this.points = points;
            this.jumpEdges = jumpEdges;
            this.targetFrame = targetFrame;
            this.targetEntity = targetEntity;
            this.anchor = anchor;
            this.reachSqr = reachSqr;
            this.jumpHeight = jumpHeight;
        }

        private boolean jumpEdge(int index) {
            return jumpEdges.get(index);
        }
    }
}

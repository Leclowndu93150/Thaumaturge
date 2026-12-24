package com.leclowndu93150.thaumaturge.content.golem.ai;

import com.leclowndu93150.thaumaturge.content.golem.EntityThaumaturgeGolem;
import com.leclowndu93150.thaumaturge.content.world.space.LevelSpaces;
import com.leclowndu93150.thaumaturge.content.world.space.SpaceFrame;
import java.util.EnumSet;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.util.DefaultRandomPos;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

public final class ReturnHomeGoal extends Goal {
    private static final int FIRST_CHECK = 10;
    private static final int CHECK_INTERVAL = 15;
    private static final double ARRIVED_HORIZONTAL_SQR = 0.20 * 0.20;
    private static final double ARRIVED_VERTICAL_TOLERANCE = 0.70;
    private static final double CENTER_APPROACH_SQR = 1.15 * 1.15;
    private static final double CENTER_APPROACH_SPEED = 0.45;
    private static final int STEP_RANGE = 16;
    private static final int STEP_HEIGHT = 7;

    private final EntityThaumaturgeGolem golem;
    private int wait = FIRST_CHECK;
    private @Nullable Vec3 heading;
    private @Nullable SpaceFrame homeFrame;
    private Vec3 homeLocal = Vec3.ZERO;
    private @Nullable SpaceFrame intermediateFrame;
    private Vec3 intermediateLocal = Vec3.ZERO;
    private boolean centering;

    public ReturnHomeGoal(EntityThaumaturgeGolem golem) {
        this.golem = golem;
        setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.JUMP));
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public boolean canUse() {
        if (golem.getTask() != null || golem.recentlyFinishedTask()) return false;
        var hands = golem.hands();
        if (hands != null && hands.contents().stream().anyMatch(stack -> !stack.isEmpty())) return false;
        if (golem.getNavigation() instanceof GolemSpaceNavigation space && space.hasPendingSearch()) return false;
        if (wait > 0) {
            wait--;
            return false;
        }
        wait = CHECK_INTERVAL;
        homeFrame = LevelSpaces.frameOf(golem.level(), golem.getRestrictCenter());
        homeLocal = Vec3.atBottomCenterOf(golem.getRestrictCenter());
        Vec3 homeWorld = homeFrame.toWorld(homeLocal);
        double awaySqr = golem.position().distanceToSqr(homeWorld);
        if (arrivedAtHome(golem.position(), homeWorld, LevelSpaces.trackedFrame(golem), homeFrame)) return false;
        double directRange = Math.max(3.0, golem.getAttributeValue(Attributes.FOLLOW_RANGE) * 0.90);
        heading = awaySqr > directRange * directRange
                ? DefaultRandomPos.getPosTowards(golem, STEP_RANGE, STEP_HEIGHT, homeWorld, Math.PI / 2.0)
                : null;
        intermediateFrame = null;
        centering = false;
        if (heading != null && !LevelSpaces.trackedFrame(golem).isWorld()) {
            var surface = GolemPathGeometry.surface(
                    golem.level(), golem, heading.x, heading.z, heading.y - 1.0, heading.y + golem.maxUpStep() + 0.2);
            if (surface != null && !surface.frame().isWorld()) {
                intermediateFrame = surface.frame();
                intermediateLocal = surface.localFeet();
            }
        }
        return true;
    }

    static boolean arrivedAtHome(Vec3 position, Vec3 home, SpaceFrame current, SpaceFrame destination) {
        if (!current.equals(destination) || Math.abs(position.y - home.y) > ARRIVED_VERTICAL_TOLERANCE) return false;
        double dx = position.x - home.x;
        double dz = position.z - home.z;
        return dx * dx + dz * dz <= ARRIVED_HORIZONTAL_SQR;
    }

    private boolean arrived() {
        return homeFrame != null
                && arrivedAtHome(golem.position(), worldHome(), LevelSpaces.trackedFrame(golem), homeFrame);
    }

    private boolean canCenter() {
        if (homeFrame == null || !homeFrame.equals(LevelSpaces.trackedFrame(golem)) || !golem.onGround()) return false;
        Vec3 start = golem.position();
        Vec3 destination = worldHome();
        if (start.distanceToSqr(destination) > CENTER_APPROACH_SQR
                || Math.abs(start.y - destination.y) > ARRIVED_VERTICAL_TOLERANCE) return false;
        for (int step = 1; step <= 4; step++) {
            Vec3 sample = start.lerp(destination, step * 0.25);
            var surface = GolemPathGeometry.surface(
                    golem.level(), golem, sample.x, sample.z, sample.y - 0.55, sample.y + 0.55);
            if (surface == null
                    || !surface.frame().equals(homeFrame)
                    || Math.abs(surface.worldFeet().y - sample.y) > 0.35
                    || !GolemPathGeometry.safeJumpLanding(golem.level(), golem, surface)) return false;
        }
        return true;
    }

    private boolean steerToCenter() {
        if (!canCenter()) return false;
        if (!centering) {
            golem.getNavigation().stop();
            centering = true;
        }
        Vec3 destination = worldHome();
        golem.getMoveControl().setWantedPosition(destination.x, destination.y, destination.z, CENTER_APPROACH_SPEED);
        return true;
    }

    private Vec3 worldHome() {
        SpaceFrame frame = LevelSpaces.frameOf(golem.level(), golem.getRestrictCenter());
        return frame.toWorld(Vec3.atBottomCenterOf(golem.getRestrictCenter()));
    }

    private void issueRoute() {
        if (intermediateFrame != null && golem.getNavigation() instanceof GolemSpaceNavigation spaces) {
            spaces.moveToFrame(intermediateFrame, intermediateLocal, golem.getGolemMoveSpeed());
        } else if (heading != null) {
            golem.getNavigation().moveTo(heading.x, heading.y, heading.z, golem.getGolemMoveSpeed());
        } else if (homeFrame != null
                && !homeFrame.isWorld()
                && golem.getNavigation() instanceof GolemSpaceNavigation spaces) {
            spaces.moveToFrame(homeFrame, homeLocal, golem.getGolemMoveSpeed());
        } else {
            golem.getNavigation().moveTo(worldHome().x, worldHome().y, worldHome().z, golem.getGolemMoveSpeed());
        }
    }

    @Override
    public void start() {
        if (!steerToCenter()) issueRoute();
    }

    @Override
    public boolean canContinueToUse() {
        boolean waitingOnRoute = golem.getNavigation() instanceof GolemSpaceNavigation space
                && (space.hasPendingSearch() || space.hasReadySearch());
        return golem.getTask() == null
                && !arrived()
                && (centering
                        || canCenter()
                        || waitingOnRoute
                        || !golem.getNavigation().isDone());
    }

    @Override
    public void tick() {
        if (steerToCenter()) return;
        centering = false;
        if (golem.getNavigation().isDone()) issueRoute();
    }

    @Override
    public void stop() {
        centering = false;
        wait = CHECK_INTERVAL;
        golem.getNavigation().stop();
    }
}

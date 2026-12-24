package com.leclowndu93150.thaumaturge.client.screen.casters.focal;

import com.leclowndu93150.thaumaturge.content.spell.manipulator.BlockEntityFocalManipulator;
import java.util.Optional;

public final class InscriptionProgress {
    private static final int STALL_TICKS = 60;

    private float remaining;
    private float done;
    private int idleTicks;

    public void tick(Optional<BlockEntityFocalManipulator> table) {
        float left = table.map(BlockEntityFocalManipulator::vis).orElse(0.0F);
        idleTicks = left > 0.0F && left == remaining ? idleTicks + 1 : 0;
        remaining = left;
        done = table.map(BlockEntityFocalManipulator::progress).orElse(0.0F);
    }

    public boolean busy() {
        return remaining > 0.0F;
    }

    public boolean stalled() {
        return idleTicks >= STALL_TICKS;
    }

    public float done() {
        return done;
    }
}

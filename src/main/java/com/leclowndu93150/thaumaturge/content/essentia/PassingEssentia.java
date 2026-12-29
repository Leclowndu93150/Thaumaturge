package com.leclowndu93150.thaumaturge.content.essentia;

import com.leclowndu93150.thaumaturge.api.aspect.IAspect;
import java.util.Objects;
import net.minecraft.resources.ResourceKey;
import org.jspecify.annotations.Nullable;

final class PassingEssentia {
    private static final int LINGER_TICKS = 40;
    private static final int MIN_SHOWN_TICKS = 20;

    private @Nullable ResourceKey<IAspect> shown;
    private int shownTicks;
    private int idleTicks;

    @Nullable
    ResourceKey<IAspect> shown() {
        return shown;
    }

    boolean show(@Nullable ResourceKey<IAspect> aspect) {
        boolean changed = !Objects.equals(shown, aspect);
        shown = aspect;
        shownTicks = 0;
        return changed;
    }

    boolean pass(@Nullable ResourceKey<IAspect> aspect) {
        idleTicks = 0;
        boolean holding = shown != null && shownTicks < MIN_SHOWN_TICKS;
        return aspect != null && !holding && !aspect.equals(shown) && show(aspect);
    }

    boolean tick() {
        if (shown == null) {
            return false;
        }
        shownTicks++;
        return ++idleTicks > LINGER_TICKS && show(null);
    }
}

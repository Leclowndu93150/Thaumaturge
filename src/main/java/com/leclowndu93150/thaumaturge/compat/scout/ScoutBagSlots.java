package com.leclowndu93150.thaumaturge.compat.scout;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import org.jspecify.annotations.Nullable;

public final class ScoutBagSlots {
    private static final Method SLOT_LOOKUP = findSlotLookup();

    private ScoutBagSlots() {}

    public static @Nullable Slot find(Player player, int slotId) {
        if (SLOT_LOOKUP == null) {
            return null;
        }
        try {
            Object slot = SLOT_LOOKUP.invoke(null, player, slotId);
            return slot instanceof Slot found ? found : null;
        } catch (IllegalAccessException | InvocationTargetException | IllegalArgumentException exception) {
            return null;
        }
    }

    private static @Nullable Method findSlotLookup() {
        try {
            Class<?> bag = Class.forName("pm.c7.scout.bag.Bag", false, ScoutBagSlots.class.getClassLoader());
            return bag.getMethod("slot", Player.class, int.class);
        } catch (ClassNotFoundException | NoSuchMethodException | LinkageError exception) {
            return null;
        }
    }
}

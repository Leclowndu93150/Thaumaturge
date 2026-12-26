package com.leclowndu93150.thaumaturge.compat.scout;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import org.jspecify.annotations.Nullable;
import pm.c7.scout.bag.Bag;

public final class ScoutBagSlots {
    private ScoutBagSlots() {}

    public static @Nullable Slot find(Player player, int slotId) {
        return Bag.slot(player, slotId);
    }
}

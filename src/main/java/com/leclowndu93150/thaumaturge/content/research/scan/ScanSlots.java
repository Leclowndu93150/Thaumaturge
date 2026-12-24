package com.leclowndu93150.thaumaturge.content.research.scan;

import com.leclowndu93150.thaumaturge.TTIds;
import com.leclowndu93150.thaumaturge.compat.scout.ScoutBagSlots;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.neoforged.fml.ModList;
import org.jspecify.annotations.Nullable;

public final class ScanSlots {
    private ScanSlots() {}

    public static @Nullable Slot find(Player player, int slotId) {
        AbstractContainerMenu menu = player.containerMenu;
        if (slotId >= 0 && slotId < menu.slots.size()) {
            return menu.getSlot(slotId);
        }
        return ModList.get().isLoaded(TTIds.SCOUT) ? ScoutBagSlots.find(player, slotId) : null;
    }
}

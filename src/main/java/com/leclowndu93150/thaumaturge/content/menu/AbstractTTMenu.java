package com.leclowndu93150.thaumaturge.content.menu;

import java.util.function.Predicate;
import java.util.function.ToIntFunction;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;

public abstract class AbstractTTMenu extends AbstractContainerMenu {
    protected static final int NO_PREFERRED_SLOT = -1;

    protected AbstractTTMenu(@Nullable MenuType<?> type, int containerId) {
        super(type, containerId);
    }

    protected final ItemStack quickMoveBetween(int index, int machineSlots, Predicate<ItemStack> machineAccepts) {
        return quickMoveBetween(index, machineSlots, machineAccepts, stack -> NO_PREFERRED_SLOT);
    }

    protected final ItemStack quickMoveBetween(int index, int machineSlots, Predicate<ItemStack> machineAccepts, ToIntFunction<ItemStack> preferredSlot) {
        Slot slot = slots.get(index);
        if (!slot.hasItem()) {
            return ItemStack.EMPTY;
        }
        ItemStack moved = slot.getItem();
        ItemStack original = moved.copy();
        if (index < machineSlots) {
            if (!moveItemStackTo(moved, machineSlots, slots.size(), true)) {
                return ItemStack.EMPTY;
            }
        } else if (!machineAccepts.test(moved) || !moveIntoMachine(moved, machineSlots, preferredSlot.applyAsInt(moved))) {
            return ItemStack.EMPTY;
        }
        if (moved.isEmpty()) {
            slot.setByPlayer(ItemStack.EMPTY);
        } else {
            slot.setChanged();
        }
        return original;
    }

    private boolean moveIntoMachine(ItemStack moved, int machineSlots, int preferredSlot) {
        boolean preferred = preferredSlot != NO_PREFERRED_SLOT && moveItemStackTo(moved, preferredSlot, preferredSlot + 1, false);
        return moveItemStackTo(moved, 0, machineSlots, false) || preferred;
    }
}

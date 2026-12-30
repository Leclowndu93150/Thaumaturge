package com.leclowndu93150.thaumaturge.content.decor;

import com.leclowndu93150.thaumaturge.TTIds;
import com.leclowndu93150.thaumaturge.registry.TTBlocks;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;

@EventBusSubscriber(modid = TTIds.MODID)
public final class WoodShelves {
    private WoodShelves() {}

    @SubscribeEvent
    public static void onAddBlocks(BlockEntityTypeAddBlocksEvent event) {
        event.modify(BlockEntityType.SHELF, TTBlocks.SHELF_GREATWOOD.get(), TTBlocks.SHELF_SILVERWOOD.get());
    }
}

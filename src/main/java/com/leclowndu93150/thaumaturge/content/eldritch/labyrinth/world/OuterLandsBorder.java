package com.leclowndu93150.thaumaturge.content.eldritch.labyrinth.world;

import com.leclowndu93150.thaumaturge.TTIds;
import com.leclowndu93150.thaumaturge.content.eldritch.OuterLands;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.border.WorldBorder;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

@EventBusSubscriber(modid = TTIds.MODID)
public final class OuterLandsBorder {
    private static final int WIDEST = new WorldBorder().getAbsoluteMaxSize();

    private OuterLandsBorder() {}

    @SubscribeEvent
    public static void onServerStarting(ServerStartingEvent event) {
        ServerLevel outerLands = event.getServer().getLevel(OuterLands.DIMENSION);
        if (outerLands != null) {
            outerLands.getWorldBorder().setAbsoluteMaxSize(WIDEST);
        }
    }
}

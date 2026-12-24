package com.leclowndu93150.thaumaturge.debug;

import com.leclowndu93150.thaumaturge.TTIds;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterGameTestsEvent;

@EventBusSubscriber(modid = TTIds.MODID, bus = EventBusSubscriber.Bus.MOD)
public final class SableGameTests {
    private SableGameTests() {}

    @SubscribeEvent
    public static void register(RegisterGameTestsEvent event) {
        if (ModList.get().isLoaded(TTIds.SABLE)) {
            event.register(GolemNavigationGameTests.class);
        }
    }
}

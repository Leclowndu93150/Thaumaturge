package com.leclowndu93150.thaumaturge.content.research.book;

import com.leclowndu93150.thaumaturge.client.screen.research.ThaumonomiconBrowserScreen;
import com.leclowndu93150.thaumaturge.registry.TTSounds;
import net.minecraft.client.Minecraft;

public final class ThaumonomiconClientOpener {
    private ThaumonomiconClientOpener() {}

    public static void open() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null)
            return;
        mc.player.playSound(TTSounds.PAGE.get(), 1.0F, 1.0F);
        mc.setScreen(ThaumonomiconBrowserScreen.reopen());
    }
}

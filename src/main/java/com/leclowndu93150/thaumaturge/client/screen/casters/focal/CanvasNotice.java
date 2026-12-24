package com.leclowndu93150.thaumaturge.client.screen.casters.focal;

import java.util.List;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;
import org.jspecify.annotations.Nullable;

public final class CanvasNotice {
    private static final int LIFETIME = 80;
    private static final int PAD = 5;
    private static final int LINE_STEP = 10;
    private static final int BOTTOM_GAP = 6;

    private @Nullable Component message;
    private int ticksLeft;

    public void show(Component next) {
        message = next;
        ticksLeft = LIFETIME;
    }

    public void tick() {
        if (ticksLeft > 0) {
            ticksLeft--;
        }
    }

    public void render(GuiGraphicsExtractor graphics, Font font, FocalLayout layout) {
        if (message == null || ticksLeft == 0) {
            return;
        }
        List<FormattedCharSequence> lines = font.split(message, layout.canvasWidth() - PAD * 4);
        int textW = lines.stream().mapToInt(font::width).max().orElse(0);
        int boxW = textW + PAD * 2;
        int boxH = lines.size() * LINE_STEP + PAD * 2 - 1;
        int x = layout.canvasX0() + (layout.canvasWidth() - boxW) / 2;
        int y = layout.bodyY1() - BOTTOM_GAP - boxH;
        FocalDraw.field(graphics, x, y, boxW, boxH);
        for (int index = 0; index < lines.size(); index++) {
            graphics.text(font, lines.get(index), x + PAD, y + PAD + index * LINE_STEP, FocalColors.ERROR, true);
        }
    }
}

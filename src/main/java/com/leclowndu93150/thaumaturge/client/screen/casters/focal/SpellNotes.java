package com.leclowndu93150.thaumaturge.client.screen.casters.focal;

import com.leclowndu93150.thaumaturge.content.spell.SpellText;
import java.util.List;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;

public final class SpellNotes {
    private static final int TEXT_X = 12;
    private static final int TEXT_Y = 1;
    private static final int LINE_STEP = 11;

    private final DraftHost host;

    public SpellNotes(DraftHost host) {
        this.host = host;
    }

    public void render(GuiGraphics graphics, FocalLayout layout, int top, List<Note> notes, int mouseX, int mouseY) {
        if (notes.isEmpty()) {
            return;
        }
        int x = layout.rightX0();
        int start = Math.min(top, layout.bodyY1() - LINE_STEP);
        int room = layout.bodyY1() - start;
        List<List<FormattedCharSequence>> wrapped = notes.stream()
                .map(note -> host.font().split(note.text(), FocalLayout.RIGHT_W - TEXT_X))
                .toList();
        int shown = fitting(wrapped, room);
        int y = start;
        for (int index = 0; index < shown; index++) {
            y = draw(
                    graphics,
                    x,
                    y,
                    wrapped.get(index),
                    notes.get(index).color(),
                    notes.get(index).warning());
        }
        if (shown == notes.size()) {
            return;
        }
        draw(
                graphics,
                x,
                y,
                List.of(SpellText.moreNotes(notes.size() - shown).getVisualOrderText()),
                FocalColors.ERROR,
                true);
        if (FocalDraw.over(mouseX, mouseY, x, start, FocalLayout.RIGHT_W, room)) {
            host.tooltip(notes.stream().map(Note::text).toList(), mouseX, mouseY);
        }
    }

    private static int fitting(List<List<FormattedCharSequence>> wrapped, int room) {
        int used = 0;
        for (int index = 0; index < wrapped.size(); index++) {
            used += wrapped.get(index).size() * LINE_STEP;
            int reserve = index + 1 < wrapped.size() ? LINE_STEP : 0;
            if (used + reserve > room) {
                return index;
            }
        }
        return wrapped.size();
    }

    private int draw(
            GuiGraphics graphics, int x, int top, List<FormattedCharSequence> lines, int color, boolean warning) {
        if (warning) {
            FocalDraw.sprite(graphics, FocalSprites.WARN, x, top, FocalSprites.WARN_SIZE, FocalSprites.WARN_SIZE);
        }
        int y = top;
        for (FormattedCharSequence line : lines) {
            graphics.drawString(host.font(), line, x + TEXT_X, y + TEXT_Y, color, true);
            y += LINE_STEP;
        }
        return y;
    }

    public record Note(Component text, int color, boolean warning) {}
}

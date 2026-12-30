package com.leclowndu93150.thaumaturge.client.item;

import com.leclowndu93150.thaumaturge.TTIds;
import com.leclowndu93150.thaumaturge.api.aspect.AspectIndexAccess;
import com.leclowndu93150.thaumaturge.api.aspect.AspectInstance;
import com.leclowndu93150.thaumaturge.api.aspect.AspectList;
import com.leclowndu93150.thaumaturge.api.capability.PlayerResearchAccess;
import com.leclowndu93150.thaumaturge.api.research.scan.ScanKeys;
import com.leclowndu93150.thaumaturge.api.research.scan.ScanTarget;
import com.leclowndu93150.thaumaturge.api.research.scan.ScanningManager;
import com.leclowndu93150.thaumaturge.client.render.aspect.AspectTagRenderer;
import com.leclowndu93150.thaumaturge.client.screen.TTTooltips;
import com.leclowndu93150.thaumaturge.content.aspect.EntityAspects;
import com.leclowndu93150.thaumaturge.content.item.ThaumometerItem;
import com.leclowndu93150.thaumaturge.content.research.pool.AspectPools;
import com.leclowndu93150.thaumaturge.content.research.scan.ScanSlots;
import com.leclowndu93150.thaumaturge.network.ServerboundScanSlotPayload;
import com.leclowndu93150.thaumaturge.registry.TTSounds;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.ResultSlot;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.ContainerScreenEvent;
import net.neoforged.neoforge.client.event.RenderTooltipEvent;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import org.jspecify.annotations.Nullable;

@EventBusSubscriber(modid = TTIds.MODID, value = Dist.CLIENT)
public final class InventoryScanHandler {
    private static final int SOUND_INTERVAL = 2;
    private static final float SOUND_VOLUME = 0.2F;
    private static final float SOUND_PITCH = 0.45F;
    private static final float SOUND_PITCH_SPREAD = 0.1F;
    private static final int PLAYER_PANEL_X = 26;
    private static final int PLAYER_PANEL_Y = 8;
    private static final int PLAYER_PANEL_WIDTH = 52;
    private static final int PLAYER_PANEL_HEIGHT = 70;
    private static final int CURSOR_TOP_OFFSET = -20;
    private static final int TAG_TOP_OFFSET = -28;
    private static final int TAG_SPACING = 18;
    private static final int PROGRESS_COLOR = 0xFFFFAA00;
    private static final int HINT_COLOR = 0xFFAA00AA;
    private static final int NO_TARGET = Integer.MIN_VALUE;

    private static int target = NO_TARGET;
    private static int ticks;

    private InventoryScanHandler() {}

    @SubscribeEvent
    public static void onScreenRender(ContainerScreenEvent.Render.Foreground event) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        AbstractContainerScreen<?> screen = event.getContainerScreen();
        if (player == null
                || screen instanceof CreativeModeInventoryScreen
                || !(player.containerMenu.getCarried().getItem() instanceof ThaumometerItem)) {
            target = NO_TARGET;
            ticks = 0;
            return;
        }
        int hovered = targetUnderMouse(screen, player, event.getMouseX(), event.getMouseY());
        if (hovered != target) {
            target = hovered;
            ticks = 0;
        }
        GuiGraphics graphics = event.getGuiGraphics();
        graphics.flush();
        graphics.pose().pushPose();
        graphics.pose().translate(0.0F, 0.0F, 300.0F);
        Slot slot = hoveredSlot(player);
        int mouseX = event.getMouseX() - screen.getGuiLeft();
        int mouseY = event.getMouseY() - screen.getGuiTop();
        int top = mouseY + CURSOR_TOP_OFFSET;
        if (ticks > 0) {
            Component progress = TTTooltips.scanning(ticks / (float) ServerboundScanSlotPayload.channelTicks());
            graphics.drawString(
                    minecraft.font, progress, mouseX - minecraft.font.width(progress) / 2, top, PROGRESS_COLOR, true);
            graphics.pose().popPose();
            graphics.flush();
            return;
        }
        if (slot != null) {
            renderKnownAspects(graphics, minecraft, player, slot.getItem(), mouseX, mouseY + TAG_TOP_OFFSET);
        }
        Component hint = studyHint(player, targetAspects(player));
        if (hint != null) {
            graphics.drawString(minecraft.font, hint, mouseX - minecraft.font.width(hint) / 2, top, HINT_COLOR, true);
        }
        graphics.pose().popPose();
        graphics.flush();
    }

    @SubscribeEvent
    public static void onTooltipRender(RenderTooltipEvent.Pre event) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (player != null
                && minecraft.screen instanceof AbstractContainerScreen<?> screen
                && !(screen instanceof CreativeModeInventoryScreen)
                && player.containerMenu.getCarried().getItem() instanceof ThaumometerItem) {
            event.setCanceled(true);
        }
    }

    private static @Nullable Component studyHint(LocalPlayer player, AspectList aspects) {
        for (AspectInstance entry : aspects.entries()) {
            if (!AspectPools.hasDiscoveredComponents(player, entry.aspect())) {
                return AspectPools.missingComponentHint(player, entry.aspect());
            }
        }
        return null;
    }

    private static void renderKnownAspects(
            GuiGraphics graphics, Minecraft minecraft, LocalPlayer player, ItemStack stack, int centreX, int y) {
        if (!PlayerResearchAccess.of(player).knows(ScanKeys.item(stack.getItem()))) {
            return;
        }
        AspectList aspects = AspectIndexAccess.index().of(stack);
        if (aspects.isEmpty()) {
            return;
        }
        int x = centreX - (aspects.entries().size() * TAG_SPACING - (TAG_SPACING - AspectTagRenderer.TAG_SIZE)) / 2;
        for (AspectInstance entry : aspects.entries()) {
            AspectTagRenderer.render(graphics, minecraft.font, x, y, entry.aspect(), entry.amount());
            x += TAG_SPACING;
        }
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (player == null
                || target == NO_TARGET
                || !(minecraft.screen instanceof AbstractContainerScreen<?>)
                || !(player.containerMenu.getCarried().getItem() instanceof ThaumometerItem)) {
            target = NO_TARGET;
            ticks = 0;
            return;
        }
        ScanTarget scanned = resolveTarget(player);
        if (scanned == null
                || !ScanningManager.isStillScannable(player, scanned)
                || studyHint(player, targetAspects(player)) != null) {
            ticks = 0;
            return;
        }
        ticks++;
        if (ticks % SOUND_INTERVAL == 0) {
            minecraft
                    .getSoundManager()
                    .play(SimpleSoundInstance.forUI(
                            TTSounds.CAMERA_TICKS.get(),
                            SOUND_PITCH + player.getRandom().nextFloat() * SOUND_PITCH_SPREAD,
                            SOUND_VOLUME));
        }
        if (ticks >= ServerboundScanSlotPayload.channelTicks()) {
            PacketDistributor.sendToServer(new ServerboundScanSlotPayload(target));
            ticks = 0;
        }
    }

    @SubscribeEvent
    public static void onItemTooltip(ItemTooltipEvent event) {
        if (event.getItemStack().getItem() instanceof ThaumometerItem) {
            event.getToolTip().add(TTTooltips.inventoryScanHint());
        }
    }

    private static int targetUnderMouse(AbstractContainerScreen<?> screen, LocalPlayer player, int mouseX, int mouseY) {
        if (screen instanceof InventoryScreen && overPlayerPanel(screen, mouseX, mouseY)) {
            return ServerboundScanSlotPayload.SELF;
        }
        Slot slot = screen.getSlotUnderMouse();
        if (slot == null
                || !slot.hasItem()
                || !slot.mayPickup(player)
                || slot instanceof ResultSlot
                || !isScannable(player, slot)) {
            return NO_TARGET;
        }
        return slot.index;
    }

    private static boolean isScannable(LocalPlayer player, Slot slot) {
        Slot resolved = ScanSlots.find(player, slot.index);
        return resolved != null && ItemStack.isSameItemSameComponents(resolved.getItem(), slot.getItem());
    }

    private static boolean overPlayerPanel(AbstractContainerScreen<?> screen, int mouseX, int mouseY) {
        int left = screen.getGuiLeft() + PLAYER_PANEL_X;
        int top = screen.getGuiTop() + PLAYER_PANEL_Y;
        return mouseX >= left
                && mouseX < left + PLAYER_PANEL_WIDTH
                && mouseY >= top
                && mouseY < top + PLAYER_PANEL_HEIGHT;
    }

    private static @Nullable Slot hoveredSlot(LocalPlayer player) {
        if (target == NO_TARGET || target == ServerboundScanSlotPayload.SELF) {
            return null;
        }
        Slot slot = ScanSlots.find(player, target);
        return slot != null && slot.hasItem() ? slot : null;
    }

    private static AspectList targetAspects(LocalPlayer player) {
        if (target == ServerboundScanSlotPayload.SELF) {
            return EntityAspects.of(player);
        }
        Slot slot = hoveredSlot(player);
        return slot == null ? AspectList.EMPTY : AspectIndexAccess.index().of(slot.getItem());
    }

    private static @Nullable ScanTarget resolveTarget(LocalPlayer player) {
        if (target == ServerboundScanSlotPayload.SELF) {
            return ScanTarget.entity(player);
        }
        Slot slot = hoveredSlot(player);
        return slot == null ? null : ScanTarget.stack(slot.getItem());
    }
}

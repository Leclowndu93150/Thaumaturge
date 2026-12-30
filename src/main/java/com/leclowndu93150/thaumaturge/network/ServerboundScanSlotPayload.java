package com.leclowndu93150.thaumaturge.network;

import com.leclowndu93150.thaumaturge.TTIds;
import com.leclowndu93150.thaumaturge.api.research.scan.ScanTarget;
import com.leclowndu93150.thaumaturge.api.research.scan.ScanningManager;
import com.leclowndu93150.thaumaturge.config.ThaumaturgeServerConfig;
import com.leclowndu93150.thaumaturge.content.item.ThaumometerItem;
import com.leclowndu93150.thaumaturge.content.research.scan.ScanSlots;
import com.leclowndu93150.thaumaturge.registry.TTAttachments;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ResultSlot;
import net.minecraft.world.inventory.Slot;
import net.neoforged.neoforge.network.handling.IPayloadContext;

public record ServerboundScanSlotPayload(int slot) implements CustomPacketPayload {
    public static final int SELF = -1;
    private static final int CHANNEL_TICKS = 25;
    private static final int INSTANT_TICKS = 1;
    private static final int LATENCY_ALLOWANCE_TICKS = 5;

    public static final Type<ServerboundScanSlotPayload> TYPE = new Type<>(TTIds.rl("scan_slot"));

    public static final StreamCodec<RegistryFriendlyByteBuf, ServerboundScanSlotPayload> STREAM_CODEC =
            StreamCodec.composite(
                    ByteBufCodecs.VAR_INT, ServerboundScanSlotPayload::slot, ServerboundScanSlotPayload::new);

    public static int channelTicks() {
        return ThaumaturgeServerConfig.instantScanning() ? INSTANT_TICKS : CHANNEL_TICKS;
    }

    public static void handle(ServerboundScanSlotPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            if (!(context.player() instanceof ServerPlayer player)) {
                return;
            }
            AbstractContainerMenu menu = player.containerMenu;
            long now = player.level().getGameTime();
            if (!(menu.getCarried().getItem() instanceof ThaumometerItem)
                    || now - player.getData(TTAttachments.SLOT_SCAN_TIME) < channelTicks() - LATENCY_ALLOWANCE_TICKS) {
                return;
            }
            player.setData(TTAttachments.SLOT_SCAN_TIME, now);
            if (payload.slot() == SELF) {
                ScanningManager.scan(player, ScanTarget.entity(player));
                return;
            }
            Slot slot = ScanSlots.find(player, payload.slot());
            if (slot != null && slot.hasItem() && slot.mayPickup(player) && !(slot instanceof ResultSlot)) {
                ScanningManager.scan(player, ScanTarget.stack(slot.getItem()));
            }
        });
    }

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}

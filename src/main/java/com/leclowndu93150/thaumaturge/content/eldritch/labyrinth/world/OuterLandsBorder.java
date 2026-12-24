package com.leclowndu93150.thaumaturge.content.eldritch.labyrinth.world;

import com.leclowndu93150.thaumaturge.TTIds;
import com.leclowndu93150.thaumaturge.content.eldritch.OuterLands;
import net.minecraft.network.protocol.game.ClientboundInitializeBorderPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.border.BorderChangeListener;
import net.minecraft.world.level.border.WorldBorder;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

@EventBusSubscriber(modid = TTIds.MODID)
public final class OuterLandsBorder implements BorderChangeListener {
    private static final int WIDEST = new WorldBorder().getAbsoluteMaxSize();

    private final ServerLevel outerLands;

    private OuterLandsBorder(ServerLevel outerLands) {
        this.outerLands = outerLands;
    }

    @SubscribeEvent
    public static void onServerStarting(ServerStartingEvent event) {
        ServerLevel outerLands = event.getServer().getLevel(OuterLands.DIMENSION);
        if (outerLands == null) {
            return;
        }
        OuterLandsBorder border = new OuterLandsBorder(outerLands);
        outerLands.getWorldBorder().setAbsoluteMaxSize(WIDEST);
        border.reopen();
        event.getServer().overworld().getWorldBorder().addListener(border);
    }

    @SubscribeEvent
    public static void onLogin(PlayerEvent.PlayerLoggedInEvent event) {
        show(event.getEntity());
    }

    @SubscribeEvent
    public static void onChangedDimension(PlayerEvent.PlayerChangedDimensionEvent event) {
        show(event.getEntity());
    }

    @SubscribeEvent
    public static void onRespawn(PlayerEvent.PlayerRespawnEvent event) {
        show(event.getEntity());
    }

    private static void show(Player player) {
        if (player instanceof ServerPlayer viewer && viewer.level().dimension() == OuterLands.DIMENSION) {
            viewer.connection.send(
                    new ClientboundInitializeBorderPacket(viewer.level().getWorldBorder()));
        }
    }

    private void reopen() {
        outerLands.getWorldBorder().applySettings(WorldBorder.DEFAULT_SETTINGS);
        outerLands.players().forEach(OuterLandsBorder::show);
    }

    @Override
    public void onBorderSizeSet(WorldBorder border, double size) {
        reopen();
    }

    @Override
    public void onBorderSizeLerping(WorldBorder border, double from, double to, long duration) {
        reopen();
    }

    @Override
    public void onBorderCenterSet(WorldBorder border, double x, double z) {
        reopen();
    }

    @Override
    public void onBorderSetWarningTime(WorldBorder border, int time) {
        reopen();
    }

    @Override
    public void onBorderSetWarningBlocks(WorldBorder border, int blocks) {
        reopen();
    }

    @Override
    public void onBorderSetDamagePerBlock(WorldBorder border, double damage) {
        reopen();
    }

    @Override
    public void onBorderSetDamageSafeZOne(WorldBorder border, double distance) {
        reopen();
    }
}

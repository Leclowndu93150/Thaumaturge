package com.leclowndu93150.thaumaturge.content.research.book;

import com.leclowndu93150.thaumaturge.TTIds;
import com.leclowndu93150.thaumaturge.content.research.ResearchManager;
import com.leclowndu93150.thaumaturge.network.ClientboundOpenThaumonomiconPayload;
import com.leclowndu93150.thaumaturge.registry.TTItems;
import com.leclowndu93150.thaumaturge.registry.TTSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.LecternBlock;
import net.minecraft.world.level.block.entity.LecternBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.network.PacketDistributor;

@EventBusSubscriber(modid = TTIds.MODID)
public final class ThaumonomiconLectern {
    private static final String PAGE_KEY = "Page";

    private ThaumonomiconLectern() {}

    public static boolean displays(LecternBlockEntity lectern) {
        return lectern.getBook().is(TTItems.THAUMONOMICON.get());
    }

    public static CompoundTag writeUpdate(
            LecternBlockEntity lectern, CompoundTag tag, HolderLookup.Provider registries) {
        if (displays(lectern)) {
            return tag.merge(lectern.saveCustomOnly(registries));
        }
        tag.putInt(PAGE_KEY, 0);
        return tag;
    }

    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        Level level = event.getLevel();
        BlockPos pos = event.getPos();
        BlockState state = level.getBlockState(pos);
        if (!state.hasProperty(LecternBlock.HAS_BOOK)
                || !state.getValue(LecternBlock.HAS_BOOK)
                || !(level.getBlockEntity(pos) instanceof LecternBlockEntity lectern)
                || !displays(lectern)) {
            return;
        }
        boolean sneaking = event.getEntity().isSecondaryUseActive();
        if (sneaking && !event.getItemStack().isEmpty()) {
            return;
        }
        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.SUCCESS);
        if (event.getEntity() instanceof ServerPlayer player) {
            if (sneaking) {
                takeBook(player, level, pos, state, lectern);
            } else {
                read(player, level, pos);
            }
        }
    }

    private static void read(ServerPlayer player, Level level, BlockPos pos) {
        ResearchManager.complete(player, TTIds.rl("gotthaumonomicon"));
        player.awardStat(Stats.INTERACT_WITH_LECTERN);
        level.playSound(null, pos, TTSounds.PAGE.get(), SoundSource.BLOCKS, 1.0F, 1.0F);
        PacketDistributor.sendToPlayer(player, ClientboundOpenThaumonomiconPayload.INSTANCE);
    }

    private static void takeBook(
            ServerPlayer player, Level level, BlockPos pos, BlockState state, LecternBlockEntity lectern) {
        if (!player.mayBuild()) {
            return;
        }
        ItemStack book = lectern.getBook().copy();
        lectern.setBook(ItemStack.EMPTY);
        LecternBlock.resetBookState(player, level, pos, state, false);
        if (!player.getInventory().add(book)) {
            player.drop(book, false);
        }
    }
}

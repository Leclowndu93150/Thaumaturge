package com.leclowndu93150.thaumaturge.content.equipment;

import com.leclowndu93150.thaumaturge.TTIds;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Ghast;
import net.minecraft.world.level.block.LevelEvent;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityMountEvent;
import net.neoforged.neoforge.event.entity.living.MobEffectEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

@EventBusSubscriber(modid = TTIds.MODID)
public final class FortressMaskEvents {
    private static final int DOUSE_INTERVAL = 20;
    private static final int DOUSE_RANGE = 3;
    private static final float DOUSE_VOLUME = 0.5F;
    private static final float DOUSE_PITCH = 1.8F;
    private static final int SLOW_FALL_TICKS = 400;

    private FortressMaskEvents() {}

    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (event.getEntity() instanceof ServerPlayer player
                && player.tickCount % DOUSE_INTERVAL == 0
                && !player.isSpectator()
                && FortressArmorItem.wearsMask(player, FortressArmorItem.GHAST_MASK)) {
            douse(player.serverLevel(), player);
        }
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onDismount(EntityMountEvent event) {
        if (event.isDismounting()
                && !event.getLevel().isClientSide()
                && isGhast(event.getEntityBeingMounted())
                && event.getEntityMounting() instanceof LivingEntity rider
                && FortressArmorItem.wearsMask(rider, FortressArmorItem.GHAST_MASK)) {
            rider.addEffect(new MobEffectInstance(MobEffects.SLOW_FALLING, SLOW_FALL_TICKS));
        }
    }

    @SubscribeEvent
    public static void onEffectApplicable(MobEffectEvent.Applicable event) {
        LivingEntity wearer = event.getEntity();
        MobEffectInstance wither = event.getEffectInstance();
        if (!wither.is(MobEffects.WITHER) || !FortressArmorItem.wearsMask(wearer, FortressArmorItem.WITHER_MASK)) {
            return;
        }
        event.setResult(MobEffectEvent.Applicable.Result.DO_NOT_APPLY);
        if (!wearer.level().isClientSide()) {
            wearer.addEffect(
                    new MobEffectInstance(MobEffects.DAMAGE_BOOST, wither.getDuration(), wither.getAmplifier()));
        }
    }

    private static void douse(ServerLevel level, ServerPlayer player) {
        if (player.isOnFire() && !player.isInLava()) {
            player.clearFire();
            level.playSound(
                    null,
                    player.blockPosition(),
                    SoundEvents.GENERIC_EXTINGUISH_FIRE,
                    SoundSource.PLAYERS,
                    DOUSE_VOLUME,
                    DOUSE_PITCH);
        }
        BlockPos center = player.blockPosition();
        for (BlockPos pos : BlockPos.betweenClosed(
                center.offset(-DOUSE_RANGE, -DOUSE_RANGE, -DOUSE_RANGE),
                center.offset(DOUSE_RANGE, DOUSE_RANGE, DOUSE_RANGE))) {
            if (level.getBlockState(pos).is(BlockTags.FIRE) && level.mayInteract(player, pos)) {
                level.removeBlock(pos.immutable(), false);
                level.levelEvent(null, LevelEvent.SOUND_EXTINGUISH_FIRE, pos.immutable(), 0);
            }
        }
    }

    private static boolean isGhast(Entity mount) {
        return mount instanceof Ghast;
    }
}

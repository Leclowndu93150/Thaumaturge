package com.leclowndu93150.thaumaturge.content.equipment;

import java.util.Optional;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.behavior.BehaviorUtils;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.monster.hoglin.Hoglin;
import net.minecraft.world.entity.monster.piglin.AbstractPiglin;
import net.minecraft.world.entity.monster.piglin.PiglinBrute;
import net.minecraft.world.entity.player.Player;

public final class PiglinMask {
    private static final double THEFT_RANGE = 16.0;
    private static final long ANGER_TICKS = 600L;
    private static final double HOGLIN_FEAR_RANGE = 8.0;

    private PiglinMask() {}

    public static Optional<? extends LivingEntity> bruteTarget(
            AbstractPiglin brute, Optional<? extends LivingEntity> found) {
        if (found.isEmpty() || !isWornBy(found.get()) || isAngryAt(brute, found.get())) {
            return found;
        }
        return brute.getBrain().getMemory(MemoryModuleType.NEAREST_VISIBLE_NEMESIS);
    }

    public static void angerBrutes(Player thief, boolean onlyWitnesses) {
        if (!isWornBy(thief)) {
            return;
        }
        for (PiglinBrute brute : thief.level()
                .getEntitiesOfClass(PiglinBrute.class, thief.getBoundingBox().inflate(THEFT_RANGE))) {
            if (!onlyWitnesses || BehaviorUtils.canSee(brute, thief)) {
                brute.getBrain().setMemoryWithExpiry(MemoryModuleType.ANGRY_AT, thief.getUUID(), ANGER_TICKS);
            }
        }
    }

    public static Optional<BlockPos> hoglinRepellent(ServerLevel level, Hoglin hoglin, Optional<BlockPos> found) {
        Player wearer = level.getNearestPlayer(
                hoglin.getX(),
                hoglin.getY(),
                hoglin.getZ(),
                HOGLIN_FEAR_RANGE,
                entity -> entity instanceof Player player && !player.isSpectator() && isWornBy(player));
        return wearer == null ? found : Optional.of(wearer.blockPosition());
    }

    private static boolean isWornBy(LivingEntity wearer) {
        return FortressArmorItem.wearsMask(wearer, FortressArmorItem.PIGLIN_MASK);
    }

    private static boolean isAngryAt(AbstractPiglin brute, LivingEntity target) {
        return brute.getBrain()
                .getMemory(MemoryModuleType.ANGRY_AT)
                .filter(target.getUUID()::equals)
                .isPresent();
    }
}

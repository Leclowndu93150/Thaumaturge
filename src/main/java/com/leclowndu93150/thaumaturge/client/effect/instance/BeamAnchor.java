package com.leclowndu93150.thaumaturge.client.effect.instance;

import com.leclowndu93150.thaumaturge.api.spell.cast.SpellTarget;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.Nullable;

public final class BeamAnchor {
    private BeamAnchor() {}

    public static @Nullable LivingEntity find(int entityId) {
        ClientLevel level = Minecraft.getInstance().level;
        if (level == null) {
            return null;
        }
        Entity entity = level.getEntity(entityId);
        if (entity instanceof LivingEntity living && living.isAlive()) {
            return living;
        }
        return null;
    }

    public static Vec3 castPoint(LivingEntity caster, float partialTick) {
        return SpellTarget.visualWandOrigin(
                caster.getEyePosition(partialTick), caster.getViewYRot(partialTick), handSide(caster));
    }

    private static HumanoidArm handSide(LivingEntity caster) {
        HumanoidArm main = caster.getMainArm();
        return caster.isUsingItem() && caster.getUsedItemHand() == InteractionHand.OFF_HAND ? main.getOpposite() : main;
    }
}

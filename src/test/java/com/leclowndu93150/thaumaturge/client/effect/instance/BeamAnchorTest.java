package com.leclowndu93150.thaumaturge.client.effect.instance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.junit.jupiter.api.Test;

class BeamAnchorTest {
    private static final float PARTIAL_TICK = 0.5F;

    @Test
    void castPointUsesTheCorrectMainHandSideAndViewOrigin() {
        LivingEntity caster = caster(HumanoidArm.RIGHT, false, InteractionHand.MAIN_HAND);

        Vec3 point = BeamAnchor.castPoint(caster, PARTIAL_TICK);

        assertEquals(9.55, point.x, 1.0E-6);
        assertEquals(65.77, point.y, 1.0E-6);
        assertEquals(-1.5, point.z, 1.0E-6);
    }

    @Test
    void offhandUseMovesTheAnchorToTheOppositeSide() {
        LivingEntity caster = caster(HumanoidArm.LEFT, true, InteractionHand.OFF_HAND);

        Vec3 point = BeamAnchor.castPoint(caster, PARTIAL_TICK);

        assertEquals(9.55, point.x, 1.0E-6);
        assertEquals(-1.5, point.z, 1.0E-6);
    }

    private static LivingEntity caster(HumanoidArm mainArm, boolean usingItem, InteractionHand usedHand) {
        LivingEntity caster = mock(LivingEntity.class);
        when(caster.getEyePosition(PARTIAL_TICK)).thenReturn(new Vec3(10.0, 65.62, -2.0));
        when(caster.getViewYRot(PARTIAL_TICK)).thenReturn(0.0F);
        when(caster.getMainArm()).thenReturn(mainArm);
        when(caster.isUsingItem()).thenReturn(usingItem);
        when(caster.getUsedItemHand()).thenReturn(usedHand);
        return caster;
    }
}

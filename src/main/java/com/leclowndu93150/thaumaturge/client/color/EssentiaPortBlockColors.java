package com.leclowndu93150.thaumaturge.client.color;

import com.leclowndu93150.thaumaturge.TTIds;
import com.leclowndu93150.thaumaturge.api.aspect.IAspect;
import com.leclowndu93150.thaumaturge.content.essentia.BlockEntityEssentiaPort;
import com.leclowndu93150.thaumaturge.registry.TTBlocks;
import java.util.List;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.util.ARGB;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterColorHandlersEvent;

@EventBusSubscriber(modid = TTIds.MODID, value = Dist.CLIENT)
public final class EssentiaPortBlockColors {
    public static final int IDLE_GLASS = 0xFF64829F;

    private EssentiaPortBlockColors() {}

    @SubscribeEvent
    public static void onRegisterBlockColors(RegisterColorHandlersEvent.BlockTintSources event) {
        event.register(List.of(new WindowTint()), TTBlocks.ESSENTIA_INPUT.get(), TTBlocks.ESSENTIA_OUTPUT.get());
    }

    private static final class WindowTint implements BlockTintSource {
        @Override
        public int color(BlockState state) {
            return IDLE_GLASS;
        }

        @Override
        public int colorInWorld(BlockState state, BlockAndTintGetter level, BlockPos pos) {
            Holder<IAspect> passing = level.getBlockEntity(pos) instanceof BlockEntityEssentiaPort port ? port.passingEssentia() : null;
            return passing == null ? IDLE_GLASS : ARGB.opaque(passing.value().color());
        }
    }
}

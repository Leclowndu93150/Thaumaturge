package com.leclowndu93150.thaumaturge.compat.jade;

import com.leclowndu93150.thaumaturge.content.essentia.advancedfurnace.BlockEntityAdvancedAlchemicalFurnace;
import com.leclowndu93150.thaumaturge.content.essentia.thaumatorium.BlockEntityThaumatorium;
import com.leclowndu93150.thaumaturge.content.golem.EntityThaumaturgeGolem;
import com.leclowndu93150.thaumaturge.content.golem.press.BlockEntityGolemBuilder;
import com.leclowndu93150.thaumaturge.content.infernalfurnace.BlockEntityInfernalFurnace;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaCommonRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;

@WailaPlugin
public final class ThaumaturgeJadePlugin implements IWailaPlugin {
    @Override
    public void register(IWailaCommonRegistration registration) {
        registration.registerBlockDataProvider(BlockDetailsDataProvider.INSTANCE, Block.class);
        registration.registerEntityDataProvider(GolemDataProvider.INSTANCE, EntityThaumaturgeGolem.class);
    }

    @Override
    public void registerClient(IWailaClientRegistration registration) {
        JadeConfig.register(registration);
        MachineIconProvider.register(registration);
        registration.addRayTraceCallback((hit, accessor, original) -> accessor instanceof BlockAccessor block ? controllerOf(registration, block) : accessor);
        registration.registerBlockComponent(NodeComponentProvider.INSTANCE, Block.class);
        registration.registerBlockComponent(BlockDetailsComponentProvider.INSTANCE, Block.class);
        registration.registerEntityComponent(GolemComponentProvider.INSTANCE, EntityThaumaturgeGolem.class);
    }

    private static BlockAccessor controllerOf(IWailaClientRegistration registration, BlockAccessor accessor) {
        BlockEntity controller = JadeBlockProviderHolder.resolve(accessor);
        if (controller == null || controller == accessor.getBlockEntity() || !representsWhole(controller)) {
            return accessor;
        }
        return registration.blockAccessor().from(accessor).hit(accessor.getHitResult().withPosition(controller.getBlockPos())).blockState(controller.getBlockState()).blockEntity(controller).build();
    }

    private static boolean representsWhole(BlockEntity controller) {
        return controller instanceof BlockEntityGolemBuilder || controller instanceof BlockEntityThaumatorium || controller instanceof BlockEntityInfernalFurnace
                || controller instanceof BlockEntityAdvancedAlchemicalFurnace furnace && furnace.isAssembled();
    }
}

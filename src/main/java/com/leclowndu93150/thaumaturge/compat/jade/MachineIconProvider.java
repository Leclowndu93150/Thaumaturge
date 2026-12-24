package com.leclowndu93150.thaumaturge.compat.jade;

import com.leclowndu93150.thaumaturge.TTIds;
import com.leclowndu93150.thaumaturge.content.golem.press.BlockGolemBuilder;
import com.leclowndu93150.thaumaturge.registry.TTItems;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.ItemStack;
import org.jspecify.annotations.Nullable;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.config.IPluginConfig;
import snownee.jade.api.ui.Element;
import snownee.jade.api.ui.JadeUI;

enum MachineIconProvider implements IBlockComponentProvider {
    INSTANCE;

    private static final Identifier UID = TTIds.rl("machine_icon");

    static void register(IWailaClientRegistration registration) {
        registration.registerBlockIcon(INSTANCE, BlockGolemBuilder.class);
    }

    @Override
    public Identifier getUid() {
        return UID;
    }

    @Override
    public @Nullable Element getIcon(BlockAccessor accessor, IPluginConfig config, @Nullable Element currentIcon) {
        return JadeUI.item(new ItemStack(TTItems.GOLEM_BUILDER.get()));
    }

    @Override
    public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig config) {}
}

package com.leclowndu93150.thaumaturge.content.equipment;

import com.leclowndu93150.thaumaturge.api.items.IWarpingGear;
import com.leclowndu93150.thaumaturge.registry.TTDataComponents;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;

public final class FortressArmorItem extends Item implements IWarpingGear {
    public static final int NO_MASK = -1;
    public static final int PIGLIN_MASK = 3;
    public static final int GHAST_MASK = 4;
    public static final int WITHER_MASK = 5;

    private static final int WITHER_MASK_WARP = 1;

    private static final List<String> MASK_KEYS = List.of("item.thaumaturge.fortress_helm.mask.0", "item.thaumaturge.fortress_helm.mask.1", "item.thaumaturge.fortress_helm.mask.2",
            "item.thaumaturge.fortress_helm.mask.3", "item.thaumaturge.fortress_helm.mask.4", "item.thaumaturge.fortress_helm.mask.5");

    public FortressArmorItem(Properties properties) {
        super(properties);
    }

    public static boolean hasGoggles(ItemStack stack) {
        return stack.has(TTDataComponents.GOGGLES_UPGRADE.get());
    }

    public static int countWorn(ItemStack... armor) {
        int worn = 0;
        for (ItemStack stack : armor) {
            worn += stack.getItem() instanceof FortressArmorItem ? 1 : 0;
        }
        return worn;
    }

    public static int mask(ItemStack stack) {
        return stack.getOrDefault(TTDataComponents.FORTRESS_MASK.get(), NO_MASK);
    }

    public static boolean wearsMask(LivingEntity wearer, int mask) {
        ItemStack head = wearer.getItemBySlot(EquipmentSlot.HEAD);
        return head.getItem() instanceof FortressArmorItem && mask(head) == mask;
    }

    @Override
    public int warp(ItemStack stack, LivingEntity wearer) {
        return mask(stack) == WITHER_MASK ? WITHER_MASK_WARP : 0;
    }

    @Override
    public boolean makesPiglinsNeutral(ItemStack stack, LivingEntity wearer) {
        return mask(stack) == PIGLIN_MASK;
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag flag) {
        if (hasGoggles(stack)) {
            builder.accept(Component.translatable("item.thaumaturge.goggles_revealing").withStyle(ChatFormatting.DARK_PURPLE));
        }
        int mask = mask(stack);
        if (mask >= 0 && mask < MASK_KEYS.size()) {
            builder.accept(Component.translatable(MASK_KEYS.get(mask)).withStyle(ChatFormatting.GOLD));
        }
        super.appendHoverText(stack, context, display, builder, flag);
    }
}

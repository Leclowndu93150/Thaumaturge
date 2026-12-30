package com.leclowndu93150.thaumaturge.content.equipment;

import com.leclowndu93150.thaumaturge.api.items.IWarpingGear;
import com.leclowndu93150.thaumaturge.registry.TTDataComponents;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

public final class FortressArmorItem extends ArmorItem implements IWarpingGear {
    public static final int NO_MASK = -1;
    public static final int PIGLIN_MASK = 3;
    public static final int GHAST_MASK = 4;
    public static final int WITHER_MASK = 5;

    private static final int WITHER_MASK_WARP = 1;

    public FortressArmorItem(Holder<ArmorMaterial> material, ArmorItem.Type type, Properties properties) {
        super(material, type, properties);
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
        Integer mask = stack.get(TTDataComponents.FORTRESS_MASK.get());
        return mask == null ? NO_MASK : mask;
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
    public void appendHoverText(
            ItemStack stack, Item.TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        if (hasGoggles(stack)) {
            tooltip.add(
                    Component.translatable("item.thaumaturge.goggles_revealing").withStyle(ChatFormatting.DARK_PURPLE));
        }
        int mask = mask(stack);
        if (mask != NO_MASK) {
            tooltip.add(Component.translatable("item.thaumaturge.fortress_helm.mask." + mask)
                    .withStyle(ChatFormatting.GOLD));
        }
        super.appendHoverText(stack, context, tooltip, flag);
    }
}

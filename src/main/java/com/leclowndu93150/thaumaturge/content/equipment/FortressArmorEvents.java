package com.leclowndu93150.thaumaturge.content.equipment;

import com.leclowndu93150.thaumaturge.TTIds;
import com.leclowndu93150.thaumaturge.registry.TTDamageTypeTags;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingEquipmentChangeEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;

@EventBusSubscriber(modid = TTIds.MODID)
public final class FortressArmorEvents {
    private static final ResourceLocation SET_ARMOR_ID = TTIds.rl("fortress_set_armor");
    private static final ResourceLocation SET_TOUGHNESS_ID = TTIds.rl("fortress_set_toughness");
    private static final EquipmentSlot[] SET_SLOTS = {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS};
    private static final float MAGIC_ABSORB_DIVISOR = 35.0F;
    private static final float FIRE_ABSORB_DIVISOR = 20.0F;
    private static final float FROST_AND_LIGHTNING_ABSORB_DIVISOR = 40.0F;
    private static final int MASK_ANGRY_GHOST = 1;
    private static final int MASK_SIPPING_FIEND = 2;
    private static final float WITHER_CHANCE_DIVISOR = 10.0F;
    private static final int WITHER_TICKS = 80;
    private static final float LIFESTEAL_CHANCE_DIVISOR = 12.0F;

    private FortressArmorEvents() {}

    @SubscribeEvent
    public static void onEquipmentChange(LivingEquipmentChangeEvent event) {
        if (!event.getSlot().isArmor()) {
            return;
        }
        LivingEntity wearer = event.getEntity();
        int pieces = 0;
        int maskedPieces = 0;
        for (EquipmentSlot slot : SET_SLOTS) {
            ItemStack piece = wearer.getItemBySlot(slot);
            if (piece.getItem() instanceof FortressArmorItem) {
                pieces++;
                if (FortressArmorItem.mask(piece) != FortressArmorItem.NO_MASK) {
                    maskedPieces++;
                }
            }
        }
        applyBonus(wearer, wearer.getAttribute(Attributes.ARMOR), SET_ARMOR_ID, pieces * (1 + maskedPieces));
        applyBonus(wearer, wearer.getAttribute(Attributes.ARMOR_TOUGHNESS), SET_TOUGHNESS_ID, pieces);
    }

    private static void applyBonus(LivingEntity wearer, AttributeInstance attribute, ResourceLocation id, int amount) {
        if (attribute == null) {
            return;
        }
        attribute.removeModifier(id);
        if (amount > 0) {
            attribute.addTransientModifier(new AttributeModifier(id, amount, AttributeModifier.Operation.ADD_VALUE));
        }
    }

    @SubscribeEvent
    public static void onIncomingDamage(LivingIncomingDamageEvent event) {
        absorbSpecialDamage(event, event.getEntity());
        if (event.getEntity() instanceof Player victim) {
            angryGhostRetaliation(event, victim);
        }
        sippingFiendLifesteal(event);
    }

    private static void absorbSpecialDamage(LivingIncomingDamageEvent event, LivingEntity victim) {
        boolean magic = event.getSource().is(DamageTypeTags.WITCH_RESISTANT_TO);
        boolean fire = event.getSource().is(DamageTypeTags.IS_FIRE);
        if (!magic && !fire && !event.getSource().is(TTDamageTypeTags.FROST_AND_LIGHTNING)) {
            return;
        }
        float fortressDefense = 0.0F;
        float robeDefense = 0.0F;
        for (EquipmentSlot slot : EquipmentSlot.values()) {
            if (!slot.isArmor()) {
                continue;
            }
            ItemStack piece = victim.getItemBySlot(slot);
            if (piece.getItem() instanceof FortressArmorItem) {
                fortressDefense += TTMaterials.ARMOR_FORTRESS.value().defense().get(armorType(slot));
            } else if (piece.getItem() instanceof VoidRobeArmorItem) {
                robeDefense += TTMaterials.ARMOR_VOID_ROBE.value().defense().get(armorType(slot));
            }
        }
        float ratio = 0.0F;
        if (magic) {
            ratio = (fortressDefense + robeDefense) / MAGIC_ABSORB_DIVISOR;
        } else {
            ratio = fortressDefense / (fire ? FIRE_ABSORB_DIVISOR : FROST_AND_LIGHTNING_ABSORB_DIVISOR);
        }
        if (ratio > 0.0F) {
            event.setAmount(event.getAmount() * Math.max(0.0F, 1.0F - ratio));
        }
    }

    private static void angryGhostRetaliation(LivingIncomingDamageEvent event, Player victim) {
        if (!(attackerOf(event.getSource()) instanceof LivingEntity attacker)) {
            return;
        }
        ItemStack helm = victim.getItemBySlot(EquipmentSlot.HEAD);
        if (helm.getItem() instanceof FortressArmorItem
                && FortressArmorItem.mask(helm) == MASK_ANGRY_GHOST
                && victim.getRandom().nextFloat() < event.getAmount() / WITHER_CHANCE_DIVISOR) {
            attacker.addEffect(new MobEffectInstance(MobEffects.WITHER, WITHER_TICKS));
        }
    }

    private static void sippingFiendLifesteal(LivingIncomingDamageEvent event) {
        if (!(event.getSource().getEntity() instanceof Player leecher)) {
            return;
        }
        ItemStack helm = leecher.getItemBySlot(EquipmentSlot.HEAD);
        if (helm.getItem() instanceof FortressArmorItem
                && FortressArmorItem.mask(helm) == MASK_SIPPING_FIEND
                && leecher.getRandom().nextFloat() < event.getAmount() / LIFESTEAL_CHANCE_DIVISOR) {
            leecher.heal(1.0F);
        }
    }

    private static ArmorItem.Type armorType(EquipmentSlot slot) {
        return switch (slot) {
            case HEAD -> ArmorItem.Type.HELMET;
            case CHEST -> ArmorItem.Type.CHESTPLATE;
            case LEGS -> ArmorItem.Type.LEGGINGS;
            default -> ArmorItem.Type.BOOTS;
        };
    }

    static Entity attackerOf(DamageSource source) {
        Entity attacker = source.getEntity();
        return attacker != null ? attacker : source.getDirectEntity();
    }
}

package com.leclowndu93150.thaumaturge.content.recipe.dust;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.Set;
import net.minecraft.util.context.ContextKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.functions.LootItemConditionalFunction;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

public final class ReplacedBlockFunction extends LootItemConditionalFunction {
    public static final MapCodec<ReplacedBlockFunction> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> commonFields(instance).apply(instance, ReplacedBlockFunction::new));

    private ReplacedBlockFunction(List<LootItemCondition> conditions) {
        super(conditions);
    }

    public static LootItemConditionalFunction.Builder<?> replacedBlock() {
        return simpleBuilder(ReplacedBlockFunction::new);
    }

    @Override
    public MapCodec<ReplacedBlockFunction> codec() {
        return MAP_CODEC;
    }

    @Override
    public Set<ContextKey<?>> getReferencedContextParams() {
        return Set.of(LootContextParams.BLOCK_ENTITY);
    }

    @Override
    protected ItemStack run(ItemStack stack, LootContext context) {
        if (!(context.getOptionalParameter(LootContextParams.BLOCK_ENTITY) instanceof ReplacedBlockHolder holder)) {
            return stack;
        }
        Item item = holder.replacedBlock().getBlock().asItem();
        return item == Items.AIR ? stack : new ItemStack(item, stack.getCount());
    }
}

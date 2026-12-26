package com.leclowndu93150.thaumaturge.content.aspect;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;

import com.leclowndu93150.thaumaturge.api.aspect.AspectList;
import com.leclowndu93150.thaumaturge.api.aspect.IAspect;
import com.leclowndu93150.thaumaturge.api.aspect.IAspectIndex;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import net.minecraft.core.Holder;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import org.junit.jupiter.api.Test;

class RecipeAspectDerivationTest {
    private static final Holder<IAspect> TERRA = Holder.direct(mock(IAspect.class));

    private static IAspectIndex index(Map<Item, Integer> amounts) {
        return new IAspectIndex() {
            @Override
            public AspectList of(Item item) {
                Integer amount = amounts.get(item);
                return amount == null ? AspectList.EMPTY : AspectList.EMPTY.add(TERRA, amount);
            }

            @Override
            public AspectList of(ItemStack stack) {
                return of(stack.getItem());
            }
        };
    }

    private static Item cheapest(List<Item> items, IAspectIndex index) {
        return RecipeAspectDerivation.cheapest(Ingredient.of(items.toArray(Item[]::new)), index)
                .getItem();
    }

    private static Item representative(List<Item> items) {
        return RecipeAspectDerivation.representativeStack(Ingredient.of(items.toArray(Item[]::new)))
                .getItem();
    }

    @Test
    void theOrderOfAnIngredientsItemsChangesNothing() {
        List<Item> pool = List.of(
                Items.DIRT, Items.COARSE_DIRT, Items.ROOTED_DIRT, Items.POTATO, Items.CARROT, Items.STONE, Items.SAND);
        Random random = new Random(0);
        for (int trial = 0; trial < 200; trial++) {
            Map<Item, Integer> amounts = new HashMap<>();
            for (Item item : pool) {
                if (random.nextInt(3) > 0) {
                    amounts.put(item, 1 + random.nextInt(4));
                }
            }
            IAspectIndex index = index(amounts);
            List<Item> items = new ArrayList<>(pool.subList(0, 2 + random.nextInt(pool.size() - 1)));
            Item expected = cheapest(items, index);
            Item representative = representative(items);
            Collections.shuffle(items, random);
            assertEquals(expected, cheapest(items, index));
            assertEquals(representative, representative(items));
        }
    }

    @Test
    void anItemWithoutAspectsIsPassedOver() {
        IAspectIndex index = index(Map.of(Items.POTATO, 15));
        assertEquals(Items.POTATO, cheapest(List.of(Items.CARROT, Items.POTATO), index));
    }

    @Test
    void aTieGoesToTheLowerId() {
        IAspectIndex index = index(Map.of(Items.DIRT, 5, Items.COARSE_DIRT, 5));
        assertEquals(Items.COARSE_DIRT, cheapest(List.of(Items.DIRT, Items.COARSE_DIRT), index));
    }
}

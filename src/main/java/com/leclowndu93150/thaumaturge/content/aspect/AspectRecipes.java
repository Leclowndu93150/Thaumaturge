package com.leclowndu93150.thaumaturge.content.aspect;

import com.leclowndu93150.thaumaturge.config.ThaumaturgeServerConfig;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;

final class AspectRecipes {
    private AspectRecipes() {}

    static List<RecipeHolder<?>> usable(RecipeManager recipes) {
        Set<ResourceLocation> ignored = ignoredTypes();
        return recipes.getRecipes().stream()
                .<RecipeHolder<?>>map(holder -> holder)
                .filter(holder -> !isIgnored(holder.value(), ignored))
                .toList();
    }

    static Set<ResourceLocation> ignoredTypes() {
        return ThaumaturgeServerConfig.ignoredAspectRecipeTypes().stream()
                .map(ResourceLocation::parse)
                .collect(Collectors.toUnmodifiableSet());
    }

    private static boolean isIgnored(Recipe<?> recipe, Set<ResourceLocation> ignored) {
        return !ignored.isEmpty()
                && (ignored.contains(BuiltInRegistries.RECIPE_TYPE.getKey(recipe.getType()))
                        || ignored.contains(BuiltInRegistries.RECIPE_SERIALIZER.getKey(recipe.getSerializer())));
    }
}

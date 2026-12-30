package com.leclowndu93150.thaumaturge.content.infusion;

import com.leclowndu93150.thaumaturge.api.aspect.AspectList;
import com.leclowndu93150.thaumaturge.api.recipe.ResearchGate;
import com.leclowndu93150.thaumaturge.registry.TTRecipeTypes;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.PlacementInfo;
import net.minecraft.world.item.crafting.RecipeBookCategories;
import net.minecraft.world.item.crafting.RecipeBookCategory;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.TransmuteRecipe;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.item.crafting.display.SlotDisplay;
import net.minecraft.world.level.Level;

public final class InfusionRecipe implements InfusionJobRecipe {
    public static final MapCodec<InfusionRecipe> MAP_CODEC = RecordCodecBuilder
            .<InfusionRecipe>mapCodec(i -> i.group(Ingredient.CODEC.fieldOf("catalyst").forGetter(r -> r.catalyst), Ingredient.CODEC.listOf(1, 64).fieldOf("components").forGetter(r -> r.components),
                    AspectList.NON_EMPTY_CODEC.fieldOf("aspects").forGetter(r -> r.aspects), Codec.intRange(0, 100).optionalFieldOf("instability", 0).forGetter(r -> r.instability),
                    ItemStackTemplate.CODEC.optionalFieldOf("result").forGetter(r -> r.output.fixed()), DataComponentPatch.CODEC.optionalFieldOf("catalyst_patch").forGetter(r -> r.output.patch()),
                    Codec.BOOL.optionalFieldOf("keep_components", false).forGetter(r -> r.output.keepsComponents()), ResearchGate.CODEC.optionalFieldOf("research").forGetter(r -> r.research))
                    .apply(i, InfusionRecipe::new))
            .validate(recipe -> recipe.output.fixed().isPresent() == recipe.output.patch().isPresent()
                    ? DataResult.error(() -> "Infusion recipe needs exactly one of result or catalyst_patch")
                    : DataResult.success(recipe));

    public static final StreamCodec<RegistryFriendlyByteBuf, InfusionRecipe> STREAM_CODEC = StreamCodec.composite(Ingredient.CONTENTS_STREAM_CODEC, r -> r.catalyst,
            Ingredient.CONTENTS_STREAM_CODEC.apply(ByteBufCodecs.list()), r -> r.components, AspectList.STREAM_CODEC, r -> r.aspects, ByteBufCodecs.VAR_INT, r -> r.instability,
            ByteBufCodecs.optional(ItemStackTemplate.STREAM_CODEC), r -> r.output.fixed(), ByteBufCodecs.optional(DataComponentPatch.STREAM_CODEC), r -> r.output.patch(), ByteBufCodecs.BOOL,
            r -> r.output.keepsComponents(), ByteBufCodecs.optional(ResearchGate.STREAM_CODEC), r -> r.research, InfusionRecipe::new);

    public static final RecipeSerializer<InfusionRecipe> SERIALIZER = new RecipeSerializer<>(MAP_CODEC, STREAM_CODEC);

    private final Ingredient catalyst;
    private final List<Ingredient> components;
    private final AspectList aspects;
    private final int instability;
    private final Output output;
    private final Optional<ResearchGate> research;

    public InfusionRecipe(Ingredient catalyst, List<Ingredient> components, AspectList aspects, int instability, Optional<ItemStackTemplate> result, Optional<DataComponentPatch> catalystPatch, boolean keepsComponents, Optional<ResearchGate> research) {
        this.catalyst = catalyst;
        this.components = List.copyOf(components);
        this.aspects = aspects;
        this.instability = instability;
        this.output = new Output(result, catalystPatch, keepsComponents);
        this.research = research;
    }

    @Override
    public boolean matches(InfusionInput input, Level level) {
        if (!catalyst.test(input.catalyst())) {
            return false;
        }
        return matchComponents(input.components()) != null;
    }

    @Override
    public Ingredient catalyst() {
        return catalyst;
    }

    @Override
    public List<Ingredient> components() {
        return components;
    }

    @Override
    public AspectList aspects() {
        return aspects;
    }

    @Override
    public int instability() {
        return instability;
    }

    @Override
    public ItemStack resultItem() {
        return output.produce(() -> catalyst.items().findFirst().map(ItemStack::new).orElse(ItemStack.EMPTY));
    }

    @Override
    public Optional<ResearchGate> researchGate() {
        return research;
    }

    @Override
    public List<RecipeDisplay> display() {
        ItemStack out = resultItem();
        SlotDisplay resultDisplay = out.isEmpty() ? SlotDisplay.Empty.INSTANCE : new SlotDisplay.ItemStackSlotDisplay(ItemStackTemplate.fromNonEmptyStack(out));
        return List.of(new InfusionRecipeDisplay(catalyst.display(), components.stream().map(Ingredient::display).map(d -> (SlotDisplay) d).toList(), aspects, instability, resultDisplay));
    }

    public boolean patchesCatalyst() {
        return output.patch().isPresent();
    }

    @Override
    public boolean setsDamage() {
        return output.sets(DataComponents.DAMAGE);
    }

    @Override
    public ItemStack assemble(InfusionInput input) {
        return output.produce(() -> input.catalyst().copyWithCount(1));
    }

    @Override
    public RecipeSerializer<InfusionRecipe> getSerializer() {
        return SERIALIZER;
    }

    @Override
    public RecipeType<InfusionRecipe> getType() {
        return TTRecipeTypes.INFUSION.get();
    }

    @Override
    public String group() {
        return "";
    }

    @Override
    public boolean showNotification() {
        return false;
    }

    @Override
    public RecipeBookCategory recipeBookCategory() {
        return RecipeBookCategories.CRAFTING_MISC;
    }

    @Override
    public PlacementInfo placementInfo() {
        return PlacementInfo.NOT_PLACEABLE;
    }

    @Override
    public boolean isSpecial() {
        return true;
    }

    private record Output(Optional<ItemStackTemplate> fixed, Optional<DataComponentPatch> patch, boolean keepsComponents) {
        private ItemStack produce(Supplier<ItemStack> base) {
            return fixed.map(result -> keepsComponents ? TransmuteRecipe.createWithOriginalComponents(result, base.get()) : result.create()).orElseGet(() -> {
                ItemStack stack = base.get();
                patch.ifPresent(stack::applyComponents);
                return stack;
            });
        }

        private boolean sets(DataComponentType<?> type) {
            return patch.or(() -> fixed.map(ItemStackTemplate::components)).stream().flatMap(components -> components.entrySet().stream()).anyMatch(entry -> entry.getKey() == type);
        }
    }
}

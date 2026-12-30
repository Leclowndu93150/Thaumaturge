package com.leclowndu93150.thaumaturge.client.screen;

import com.leclowndu93150.thaumaturge.TTIds;
import com.leclowndu93150.thaumaturge.api.aspect.AspectComponents;
import com.leclowndu93150.thaumaturge.api.aspect.AspectKnowledgeAccess;
import com.leclowndu93150.thaumaturge.api.aspect.IAspect;
import com.leclowndu93150.thaumaturge.api.capability.KnowledgeType;
import com.leclowndu93150.thaumaturge.api.research.CategoryComponents;
import com.leclowndu93150.thaumaturge.api.research.IResearchCategory;
import com.leclowndu93150.thaumaturge.api.research.IResearchEntry;
import com.leclowndu93150.thaumaturge.config.ThaumaturgeClientConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public final class TTTooltips {
    private static final String SCANNED_ASPECT_PREFIX = "scanned/aspect/";

    private TTTooltips() {}

    public static Component categoryName(ResourceKey<IResearchCategory> key) {
        return CategoryComponents.name(key);
    }

    public static Component categoryPercent(ResourceKey<IResearchCategory> key, int percent) {
        return Component.translatable(
                "tooltip.thaumaturge.research_category.percent", CategoryComponents.name(key), percent);
    }

    public static Component knowledgeLabel(KnowledgeType type, ResourceKey<IResearchCategory> category) {
        return Component.translatable(
                "tooltip.thaumaturge.knowledge.entry",
                Component.translatable(type.translationKey()),
                CategoryComponents.name(category));
    }

    public static Component need(String which) {
        return Component.translatable("gui.thaumaturge.thaumonomicon.need." + which);
    }

    public static Component cardUnknown() {
        return Component.translatable("tooltip.thaumaturge.research.unknown_item");
    }

    public static Component noInkLine0() {
        return Component.translatable("gui.thaumaturge.research_table.no_ink.0");
    }

    public static Component noInkLine1() {
        return Component.translatable("gui.thaumaturge.research_table.no_ink.1");
    }

    public static Component noPaperLine0() {
        return Component.translatable("gui.thaumaturge.research_table.no_paper.0");
    }

    public static Component returnLabel() {
        return Component.translatable("gui.thaumaturge.thaumonomicon.back");
    }

    public static Component beginResearch() {
        return Component.translatable("tooltip.thaumaturge.research.not_begun").withStyle(ChatFormatting.GREEN);
    }

    public static Component researchStage(int stage, int total) {
        return Component.translatable("tooltip.thaumaturge.research.stage")
                .append(Component.literal(" "))
                .append(Component.translatable("tooltip.thaumaturge.research.stage_short", stage, total))
                .withStyle(ChatFormatting.AQUA);
    }

    public static Component researchMissing() {
        return Component.translatable("tooltip.thaumaturge.research.missing").withStyle(ChatFormatting.RED);
    }

    public static Component researchNew() {
        return Component.translatable("tooltip.thaumaturge.research.new_research")
                .withStyle(ChatFormatting.GOLD);
    }

    public static Component pageNew() {
        return Component.translatable("tooltip.thaumaturge.research.new_page").withStyle(ChatFormatting.GREEN);
    }

    public static MutableComponent entryNameGold(Component name) {
        return Component.empty().append(name).withStyle(ChatFormatting.GOLD);
    }

    public static List<Component> entryHover(
            Component name,
            EntryStatus status,
            int currentStage,
            int totalStages,
            List<Component> missingParents,
            boolean hasNewResearch,
            boolean hasNewPage) {
        List<Component> lines = new ArrayList<>();
        lines.add(entryNameGold(name));
        switch (status) {
            case CAN_UNLOCK -> {
                if (currentStage > 0) {
                    lines.add(researchStage(currentStage, totalStages));
                } else {
                    lines.add(beginResearch());
                }
            }
            case MISSING_PREREQ -> {
                lines.add(researchMissing());
                for (Component parent : missingParents) {
                    lines.add(Component.literal(" - ").append(parent).withStyle(ChatFormatting.YELLOW));
                }
            }
            case COMPLETE -> {}
        }
        if (hasNewResearch) lines.add(researchNew());
        if (hasNewPage) lines.add(pageNew());
        return lines;
    }

    public static Component prereqEntryName(ResourceLocation id) {
        String path = id.getPath();
        if (path.startsWith(SCANNED_ASPECT_PREFIX)) {
            String[] parts = path.substring(SCANNED_ASPECT_PREFIX.length()).split("/");
            return parts.length < 2
                    ? Component.translatable("aspect." + TTIds.MODID + "." + parts[0])
                    : Component.translatable("aspect." + parts[0] + "." + parts[1]);
        }
        return entryNameKey(id)
                .map(Component::translatable)
                .orElseGet(() -> Component.translatableWithFallback(
                        "research." + id.getNamespace() + "." + path + ".title", "?"));
    }

    private static Optional<String> entryNameKey(ResourceLocation id) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null) {
            return Optional.empty();
        }
        return player.registryAccess()
                .lookup(IResearchEntry.REGISTRY_KEY)
                .flatMap(lookup -> lookup.get(ResourceKey.create(IResearchEntry.REGISTRY_KEY, id)))
                .map(holder -> holder.value().nameKey());
    }

    public enum EntryStatus {
        CAN_UNLOCK,
        MISSING_PREREQ,
        COMPLETE
    }

    public static Component scanning(float progress) {
        int dots = Mth.clamp((int) (progress * 3) + 1, 1, 3);
        return Component.translatable("gui.thaumaturge.scan.scanning")
                .append(".".repeat(dots))
                .withStyle(ChatFormatting.GOLD);
    }

    public static MutableComponent aspectName(Holder<IAspect> aspect) {
        MutableComponent name = AspectComponents.name(aspect);
        if (!ThaumaturgeClientConfig.showAspectMeanings() || !AspectKnowledgeAccess.isKnown(aspect)) {
            return name;
        }
        MutableComponent meaning = AspectComponents.description(aspect);
        boolean translated =
                meaning.getContents() instanceof TranslatableContents contents && I18n.exists(contents.getKey());
        return translated && !meaning.getString().equalsIgnoreCase(name.getString())
                ? Component.translatable("tooltip.thaumaturge.aspect.meaning", name, meaning)
                : name;
    }

    public static Component inventoryScanHint() {
        return Component.translatable("tooltip.thaumaturge.thaumometer.inventory_scan")
                .withStyle(ChatFormatting.DARK_AQUA);
    }

    public static List<Component> workbenchVisAvailable(boolean insufficient) {
        List<Component> lines = new ArrayList<>();
        lines.add(Component.translatable("gui.thaumaturge.arcane_workbench.vis_available.tooltip.title")
                .withStyle(ChatFormatting.AQUA));
        lines.add(Component.translatable("gui.thaumaturge.arcane_workbench.vis_available.tooltip")
                .withStyle(ChatFormatting.GRAY));
        if (insufficient) {
            lines.add(Component.translatable("gui.thaumaturge.arcane_workbench.vis_available.tooltip.short")
                    .withStyle(ChatFormatting.RED));
        }
        return lines;
    }

    public static List<Component> workbenchVisCost() {
        return workbenchVisCostLines();
    }

    public static List<Component> workbenchVisCostDiscounted(int percent) {
        List<Component> lines = workbenchVisCostLines();
        lines.add(Component.translatable("gui.thaumaturge.arcane_workbench.required_vis_discount.tooltip", percent)
                .withStyle(ChatFormatting.GREEN));
        return lines;
    }

    public static List<Component> workbenchVisCostUnfocused(int surchargePercent) {
        List<Component> lines = workbenchVisCostLines();
        lines.add(
                Component.translatable("gui.thaumaturge.arcane_workbench.required_vis_crude.tooltip", surchargePercent)
                        .withStyle(ChatFormatting.GOLD));
        return lines;
    }

    public static List<Component> workbenchWandPayment(int visPerCrystal) {
        return List.of(
                Component.translatable("gui.thaumaturge.arcane_workbench.wand_pay.tooltip.title")
                        .withStyle(ChatFormatting.AQUA),
                Component.translatable("gui.thaumaturge.arcane_workbench.wand_pay.tooltip", visPerCrystal)
                        .withStyle(ChatFormatting.GRAY));
    }

    public static Component workbenchCrystalNeeded(int visPerCrystal) {
        return Component.translatable("gui.thaumaturge.arcane_workbench.crystal_needed.tooltip", visPerCrystal)
                .withStyle(ChatFormatting.GRAY);
    }

    private static List<Component> workbenchVisCostLines() {
        List<Component> lines = new ArrayList<>();
        lines.add(Component.translatable("gui.thaumaturge.arcane_workbench.required_vis.tooltip.title")
                .withStyle(ChatFormatting.AQUA));
        lines.add(Component.translatable("gui.thaumaturge.arcane_workbench.required_vis.tooltip")
                .withStyle(ChatFormatting.GRAY));
        return lines;
    }
}

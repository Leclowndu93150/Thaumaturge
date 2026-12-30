package com.leclowndu93150.thaumaturge.data.lang;

import com.leclowndu93150.thaumaturge.TTIds;
import com.leclowndu93150.thaumaturge.api.golems.GolemTrait;
import com.leclowndu93150.thaumaturge.api.golems.parts.GolemMaterial;
import com.leclowndu93150.thaumaturge.api.golems.parts.GolemPart;
import com.leclowndu93150.thaumaturge.data.labyrinth.LabyrinthEncounterBootstrap;
import com.leclowndu93150.thaumaturge.data.trim.TTTrimBootstrap;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.data.LanguageProvider;

public final class TTEnglishProvider extends LanguageProvider {
    public TTEnglishProvider(PackOutput output) {
        super(output, TTIds.MODID, "en_us");
    }

    @Override
    protected void addTranslations() {
        add("itemGroup.thaumaturge", "Thaumaturge");

        addJade();
        add("jade.thaumaturge.essentia.combined", "Essentia: %s %s/%s");

        aspect("aer", "Aer", "Air", "air");
        aspect("terra", "Terra", "Earth", "earth");
        aspect("ignis", "Ignis", "Fire", "fire");
        aspect("aqua", "Aqua", "Water", "water");
        aspect("ordo", "Ordo", "Order, Regularity, Purity", "order");
        aspect("perditio", "Perditio", "Entropy, Chaos, Destruction", "broken things");

        aspect("vacuos", "Vacuos", "Void", "empty things");
        aspect("lux", "Lux", "Light", "light");
        aspect("motus", "Motus", "Motion, Animation", "things that move");
        aspect("gelum", "Gelum", "Ice, Frost, Cold", "cold things");
        aspect("vitreus", "Vitreus", "Crystal, Glass, Clear", "crystals");
        aspect("metallum", "Metallum", "Metal", "metals");
        aspect("victus", "Victus", "Life", "the sources of life");
        aspect("mortuus", "Mortuus", "Death", "the nature of death");
        aspect("potentia", "Potentia", "Energy, Power", "energy");
        aspect("permutatio", "Permutatio", "Exchange, Barter", "trading and bartering");
        aspect("praecantatio", "Praecantatio", "Structured Magic, Spells, Enchantment", "magical things");
        aspect("auram", "Auram", "Aura, Vis", "the aura");
        aspect("alkimia", "Alkimia", "Alchemy, Chemistry", "alchemy");
        aspect("vitium", "Vitium", "Taint, Change, Mutation", "taint and flux");
        aspect("tenebrae", "Tenebrae", "Darkness", "darkness");
        aspect("alienis", "Alienis", "Alien, Strange, The Eldritch", "things from beyond this world");
        aspect("volatus", "Volatus", "Flight", "flight");
        aspect("herba", "Herba", "Plant", "plants");
        aspect("instrumentum", "Instrumentum", "Tool, Instrument", "tools");
        aspect("fabrico", "Fabrico", "Craft", "crafting");
        aspect("machina", "Machina", "Mechanism, Machine", "mechanical things");
        aspect("vinculum", "Vinculum", "Trap, Imprison", "things that entrap");
        aspect("spiritus", "Spiritus", "Soul", "spirits");
        aspect("cognitio", "Cognitio", "Mind, Memory, Cognition", "the mind");
        aspect("sensus", "Sensus", "Senses", "perception");
        aspect("aversio", "Aversio", "Aversion, Conflict", "conflict");
        aspect("praemunio", "Praemunio", "Fortify, Protect, Ward", "protective things");
        aspect("desiderium", "Desiderium", "Wish, Desire, Yearning, Want", "valuable things");
        aspect("exanimis", "Exanimis", "Undead", "the nature of undeath");
        aspect("bestia", "Bestia", "Beast", "beast");
        aspect("humanus", "Humanus", "Man", "man");

        researchCategory("basics", "Thaumaturgy");
        researchCategory("auromancy", "Auromancy");
        researchCategory("alchemy", "Alchemy");
        researchCategory("artifice", "Artifice");
        researchCategory("infusion", "Infusion");
        researchCategory("golemancy", "Golemancy");
        researchCategory("eldritch", "Eldritch");

        card("study", "Study: %s");
        card("analyze", "Analyze: %s");
        card("balance", "Balance");
        card("ponder", "Ponder");
        card("inspired", "Inspired");
        card("notation", "Notation");
        card("rethink", "Rethink");
        card("reject", "Reject: %s");
        card("experimentation", "Experimentation");

        add("resourcePack.thaumaturge.programmer_art.name", "Thaumaturge Programmer Art");
        add("knowledge_type.thaumaturge.theory", "Theory");
        add("knowledge_type.thaumaturge.observation", "Observation");
        add("tooltip.thaumaturge.knowledge.entry", "%1$s: %2$s");
        add("tooltip.thaumaturge.research_category.percent", "%1$s (%2$s%%)");
        add("gui.thaumaturge.thaumonomicon.need.obtain", "Items that will be consumed");
        add("gui.thaumaturge.thaumonomicon.need.craft", "Items that need to be crafted");
        add("gui.thaumaturge.thaumonomicon.need.research", "Things that need to be discovered");
        add("gui.thaumaturge.thaumonomicon.need.know", "Knowledge that must be used");
        add("tooltip.thaumaturge.research.stage", "Current stage:");
        add(
                "gui.thaumaturge.thaumonomicon.knowledge_none",
                "You have not accumulated any knowledge yet. Scan the world with a thaumometer or perform research at a table.");
        add("tooltip.thaumaturge.research.stage_short", "%1$s / %2$s");
        add("tooltip.thaumaturge.research.not_begun", "You have not yet begun this research");
        add("tooltip.thaumaturge.research.missing", "Missing required research:");
        add("tooltip.thaumaturge.research.new_research", "Newly discovered research");
        add("tooltip.thaumaturge.research.new_page", "New page added");
        add("gui.thaumaturge.thaumonomicon.search", "Search");
        add("treePack.thaumaturge.name", "Thaumaturge");
        add("pack.thaumaturge.dynamic_trees", "Thaumaturge Dynamic Trees");
        add("pack.thaumaturge.christmas", "Thaumaturge Christmas");
        add("gui.thaumaturge.thaumonomicon.search_more", "...too many results found. Refine your search");
        add("gui.thaumaturge.research_table.no_ink.0", "You have run out of ink!");
        add("gui.thaumaturge.research_table.no_ink.1", "Refill your scribing tools.");
        add("gui.thaumaturge.research_table.no_paper.0", "You have run out of paper!");
        add("tooltip.thaumaturge.research.unknown_item", "Unknown item");
        add("gui.thaumaturge.thaumonomicon.warp_warning", " Warping level: %s");
        add("tooltip.thaumaturge.amount", "%s x%s");
        add("tooltip.thaumaturge.aspect.meaning", "%s (%s)");
        add("tooltip.thaumaturge.amount_needed", "%s %s/%s");
        add("gui.thaumaturge.fraction", "%s/%s");
        add("gui.thaumaturge.percent", "%s%%");
        add("gui.thaumaturge.fluid_amount", "%s mB");
        add("gui.thaumaturge.thaumonomicon.warp_level.1", "Mostly Harmless");
        add("gui.thaumaturge.thaumonomicon.warp_level.2", "Minor");
        add("gui.thaumaturge.thaumonomicon.warp_level.3", "Moderate");
        add("gui.thaumaturge.thaumonomicon.warp_level.4", "Dangerous");
        add("gui.thaumaturge.thaumonomicon.warp_level.5", "Taboo");
        add("gui.thaumaturge.recipe.instability", "Instability: ");
        add("gui.thaumaturge.recipe.instability.0", "Negligible");
        add("gui.thaumaturge.recipe.instability.1", "Minor");
        add("gui.thaumaturge.recipe.instability.2", "Moderate");
        add("gui.thaumaturge.recipe.instability.3", "High");
        add("gui.thaumaturge.recipe.instability.4", "Very High");
        add("gui.thaumaturge.recipe.instability.5", "Dangerous");
        add("gui.thaumaturge.thaumonomicon.back", "Back");
        add("gui.thaumaturge.thaumonomicon.return_to_map", "Back to Research Map");
        add("gui.thaumaturge.thaumonomicon.return_control", "Return");
        add("gui.thaumaturge.thaumonomicon.return_control.description", "Close the insert or return to the map.");
        add("gui.thaumaturge.recipe.unknown", "You cannot craft this yet");
        add("gui.thaumaturge.recipe_type.workbench", "Workbench");
        add("gui.thaumaturge.recipe_type.workbench_shapeless", "Workbench (Shapeless)");
        add("gui.thaumaturge.recipe_type.arcane", "Arcane Workbench");
        add("gui.thaumaturge.recipe_type.arcane_shapeless", "Arcane Workbench (Shapeless)");
        add("gui.thaumaturge.recipe_type.crucible", "Crucible");
        add("gui.thaumaturge.recipe_type.smithing", "Smithing Table");
        add("trim_material.thaumaturge.brass", "Brass Material");
        add("trim_material.thaumaturge.thaumium", "Thaumium Material");
        add("trim_material.thaumaturge.void_metal", "Void Metal Material");
        add(TTTrimBootstrap.CRYSTAL_DESCRIPTION_KEY, "Vis Crystal Material");
        add("trim_pattern.thaumaturge.arcane", "Arcane Armor Trim");
        add("trim_pattern.thaumaturge.occult", "Occult Armor Trim");
        add("item.thaumaturge.arcane_armor_trim_smithing_template", "Arcane Armor Trim");
        add("item.thaumaturge.occult_armor_trim_smithing_template", "Occult Armor Trim");
        add("gui.thaumaturge.recipe_type.infusion", "Arcane Infusion");
        add("gui.thaumaturge.recipe_type.infusion_enchantment", "Infusion Enchantment");
        add("tooltip.thaumaturge.charge", "Vis: %s / %s");
        add("tooltip.thaumaturge.runic_charge", "Runic shield +%s");
        add("tooltip.thaumaturge.infusion_stabiliser", "Infusion Stabilizer");
        add("gui.thaumaturge.recipe_type.runic_augment", "Runic Augmentation");
        add("gui.thaumaturge.thaumonomicon.preview.all_layers", "All layers");
        add("gui.thaumaturge.thaumonomicon.preview.layers", "Layers 1-%s / %s");
        add("gui.thaumaturge.thaumonomicon.preview.previous_layer", "Show fewer layers");
        add("gui.thaumaturge.thaumonomicon.preview.next_layer", "Show more layers");
        add("gui.thaumaturge.recipe_type.construct", "Mystical Construct");
        add("gui.thaumaturge.recipe.vis_cost", "Vis Cost");
        add("gui.thaumaturge.research_table.title", "Research Table");
        add("gui.thaumaturge.deconstruction_table.title", "Deconstruction Table");
        add("block.thaumaturge.deconstruction_table", "Deconstruction Table");
        add("item.thaumaturge.research_note", "Research Notes");
        add("item.thaumaturge.research_note.complete", "Discovery!");
        add("tooltip.thaumaturge.research_note.theory", "Theory: %s");
        add(
                "gui.thaumaturge.thaumonomicon.note_click",
                "Click to obtain research notes (requires paper and scribing tools)");
        add("tooltip.thaumaturge.research_note.table", "Complete these notes at a research table");
        add("tooltip.thaumaturge.research_note.use", "Right-click to learn this theory");
        add("message.thaumaturge.research_note.learned", "You have completed your research on %s!");
        add(
                "message.thaumaturge.research_note.missing_tools",
                "Writing a research note takes scribing tools with ink and a sheet of paper");
        add("message.thaumaturge.research.aspect_discovered", "You have discovered the aspect %s!");
        add("message.thaumaturge.research.discovery_error", "To understand this you need to study %1$s.");
        add("gui.thaumaturge.thaumonomicon.research_cost", "Required research points:");
        add("gui.thaumaturge.research_table.copy", "Duplicate these research notes");
        add("gui.thaumaturge.deconstruction_table.collect", "Click to collect this research point");
        add("gui.thaumaturge.research_table.combine", "Combine the two aspects into their compound");
        add("gui.thaumaturge.research_table.helper", "Aspect combination reference");
        add("message.thaumaturge.device.not_understood", "You do not yet understand how this device works.");
        add("message.thaumaturge.infusion.research_locked", "This infusion needs the research \"%s\" first.");
        add("gui.thaumaturge.research_table.select", "Drag an aspect here to combine it");
        add("gui.thaumaturge.research_table.page_prev", "Previous page");
        add("gui.thaumaturge.research_table.page_next", "Next page");
        add("gui.thaumaturge.research_table.slot_tools", "Place scribing tools here");
        add("gui.thaumaturge.research_table.slot_note", "Place research notes here");
        add("research.thaumaturge.research_expertise.title", "Research Expertise");
        add(
                "research.thaumaturge.research_expertise.stage.1",
                "There must be a more efficient way to work through my research notes. If I complete another theory I am sure I can find ways to recover some of the research points I expend.");
        add(
                "research.thaumaturge.research_expertise.stage.2",
                "My studies are paying off. When I make a mistake on a research note and erase an aspect, I now get the point back about one time in four, so false starts cost me less.");
        add("research.thaumaturge.research_mastery.title", "Research Mastery");
        add(
                "research.thaumaturge.research_mastery.stage.1",
                "My expertise has grown, but true mastery of the research process still eludes me. More theory work should get me there, though I fear what prolonged exposure to these mysteries is doing to my mind.");
        add(
                "research.thaumaturge.research_mastery.stage.2",
                "I understand the craft of research far better now. Erasing an aspect from a note returns the point half the time, and now and then an aspect I place costs me nothing at all.<BR>I can also shift-click a compound aspect at the research table to combine its two components into it in one step.");
        add("research.thaumaturge.research_duplication.title", "Research Duplication");
        add(
                "research.thaumaturge.research_duplication.stage.1",
                "A completed discovery holds its pattern permanently. Surely I could copy one onto fresh paper for a colleague, given enough research points and one more theory to work out the method.");
        add(
                "research.thaumaturge.research_duplication.stage.2",
                "Once a research note is complete, the research table now offers to duplicate it. Each copy needs a sheet of paper, some ink and the note's aspects, and every further copy of the same note costs a little more than the last.<BR>A copied note teaches its theory to anyone who has not learned it yet, so I can share my discoveries with other thaumaturges.");
        add("research.thaumaturge.deconstructor.title", "Deconstruction Table");
        add(
                "research.thaumaturge.deconstructor.stage.1",
                "Breaking things apart to see what makes them tick has always come naturally to me. A purpose-built table should let me reduce objects to their base essences and salvage research points from the wreckage.");
        add(
                "research.thaumaturge.deconstructor.stage.2",
                "The Deconstruction Table breaks down any item with aspects that I place inside. Every couple of seconds it consumes the item and reduces its aspects to their primal roots. Items rich in aspects almost always leave a primal behind, while poor ones often leave nothing.<BR>When an aspect appears above the table, I click it to add that primal to my research pool. The table waits until I do.");
        add("gui.thaumaturge.research_table.inspiration", "Inspiration: %s");
        add("gui.thaumaturge.research_table.draw", "Draw");
        add("gui.thaumaturge.research_table.play", "Play");
        add("gui.thaumaturge.research_table.complete", "Complete Research");
        add("gui.thaumaturge.arcane_workbench.vis_available", "%s available");
        add("gui.thaumaturge.arcane_workbench.required_vis", "%s vis");
        add("gui.thaumaturge.arcane_workbench.required_vis_discount", "%s vis (%s%% discount)");
        add("gui.thaumaturge.arcane_workbench.required_vis_crude", "%s vis (unfocused)");
        add(
                "gui.thaumaturge.arcane_workbench.wand_pay.tooltip",
                "Primal vis the wand will contribute in place of crystals (%s per crystal)");
        add(
                "gui.thaumaturge.arcane_workbench.crystal_needed.tooltip",
                "Needs a vis crystal, or %s vis of this primal from a wand in the wand slot");
        add("gui.thaumaturge.arcane_workbench.vis_available.tooltip.title", "Aura Vis");
        add(
                "gui.thaumaturge.arcane_workbench.vis_available.tooltip",
                "Vis in the aura around this workbench. Crafting drains the vis cost from it");
        add("gui.thaumaturge.arcane_workbench.vis_available.tooltip.short", "Not enough vis here for this craft");
        add("gui.thaumaturge.arcane_workbench.required_vis.tooltip.title", "Vis Cost");
        add(
                "gui.thaumaturge.arcane_workbench.required_vis.tooltip",
                "Drained from the aura when you take the crafted item");
        add(
                "gui.thaumaturge.arcane_workbench.required_vis_discount.tooltip",
                "%s%% cheaper thanks to your wand caps and vis discount gear");
        add(
                "gui.thaumaturge.arcane_workbench.required_vis_crude.tooltip",
                "Unfocused: crystals are paying the primal cost, which raises the vis cost by %s%%. A wand holding enough primal vis in the wand slot focuses the craft");
        add("gui.thaumaturge.arcane_workbench.wand_pay.tooltip.title", "Wand Vis");
        add("button.thaumaturge.create_theory", "Create Theory");
        add("button.thaumaturge.complete_theory", "Complete Theory");
        add("button.thaumaturge.scrap_theory", "Scrap Theory");
        add("block.thaumaturge.research_table", "Research Table");
        add("block.thaumaturge.arcane_workbench", "Arcane Workbench");
        add("block.thaumaturge.arcane_workbench_charger", "Workbench Charger");
        add("block.thaumaturge.crucible", "Crucible");
        add("block.thaumaturge.infernal_furnace", "Infernal Furnace");
        add("block.thaumaturge.alembic", "Arcane Alembic");
        add("block.thaumaturge.bellows", "Arcane Bellows");
        add("block.thaumaturge.smelter_basic", "Essentia Smeltery");
        add("block.thaumaturge.smelter_thaumium", "Thaumium Essentia Smeltery");
        add("block.thaumaturge.smelter_void", "Void Metal Essentia Smeltery");
        add("block.thaumaturge.smelter_aux", "Auxiliary Slurry Pump");
        add("block.thaumaturge.smelter_vent", "Auxiliary Venting Port");
        add("block.thaumaturge.jar_normal", "Warded Jar");
        add("block.thaumaturge.jar_void", "Void Jar");
        add("block.thaumaturge.jar_creative", "Creative Jar");
        add("item.thaumaturge.thaumonomicon", "Thaumonomicon");
        add("item.thaumaturge.thaumonomicon_cheat", "Cheater's Thaumonomicon");
        add("item.thaumaturge.thaumonomicon_sharing", "Thaumonomicon of Sharing");
        add("item.thaumaturge.thaumonomicon_linking", "Thaumonomicon of Binding");
        add("item.thaumaturge.creative_node_placer", "Creative Node Placer");
        add("block.thaumaturge.node_transducer", "Node Transducer");
        add("block.thaumaturge.vis_relay", "Vis Relay");
        add("tooltip.thaumaturge.creative_only", "Creative only");
        add("tooltip.thaumaturge.sharing.bound", "Attuned to %s");
        add("tooltip.thaumaturge.sharing.hint", "Use once to attune, then have your research partner use it");
        add("message.thaumaturge.thaumonomicon.cheat_granted", "The book whispers %s secrets into your mind");
        add(
                "message.thaumaturge.thaumonomicon.sharing_bound",
                "The book attunes to your mind - hand it to your research partner");
        add(
                "message.thaumaturge.thaumonomicon.sharing_self",
                "The book is already attuned to you - it needs another's touch");
        add("message.thaumaturge.thaumonomicon.sharing_linked", "Your knowledge now flows freely between you and %s");
        add("message.thaumaturge.thaumonomicon.sharing_used", "%s has transmitted you all their knowledge");
        add("message.thaumaturge.elemental_sword.whirlwind_on", "The blade's winds stir once more");
        add("message.thaumaturge.elemental_sword.whirlwind_off", "The blade's winds fall still");
        add("tooltip.thaumaturge.elemental_sword.toggle", "Sneak + right-click to toggle the whirlwind");
        add("item.thaumaturge.jar_brace", "Brass Lid Brace");
        add("item.thaumaturge.label", "Label");
        add("item.thaumaturge.marked_label", "Marked Label");
        add("item.thaumaturge.salis_mundus", "Salis Mundus");
        add(
                "tooltip.thaumaturge.salis_mundus.desc",
                "Magical dust that triggers transmutations when applied to certain blocks.");
        add("item.thaumaturge.vis_resonator", "Vis Resonator");
        add("item.thaumaturge.fabric", "Enchanted Fabric");
        add("item.thaumaturge.mirrored_glass", "Mirrored Glass");
        add("item.thaumaturge.filter", "Essentia Filter");
        add("item.thaumaturge.mechanism_simple", "Simple Arcane Mechanism");
        add("item.thaumaturge.mechanism_complex", "Complex Arcane Mechanism");
        add("item.thaumaturge.morphic_resonator", "Morphic Resonator");
        add("item.thaumaturge.bath_salts", "Bath Salts");
        add("item.thaumaturge.sanity_soap", "Sanity Soap");
        add("block.thaumaturge.spa", "Arcane Spa");
        add("block.thaumaturge.purifying_fluid", "Purifying Fluid");
        add("fluid_type.thaumaturge.purifying", "Purifying Fluid");
        add("block.thaumaturge.liquid_death", "Liquid Death");
        add("fluid_type.thaumaturge.liquid_death", "Liquid Death");
        add("item.thaumaturge.liquid_death_bucket", "Liquid Death Bucket");
        add("item.thaumaturge.flux_goo_bucket", "Flux Goo Bucket");
        add("item.thaumaturge.purifying_bucket", "Bucket of Purifying Fluid");
        add("gui.thaumaturge.spa.mix.true", "Mix with ingredient");
        add("gui.thaumaturge.spa.mix.false", "Use just the fluid");
        add("item.thaumaturge.chunk_beef", "Beef Nugget");
        add("item.thaumaturge.chunk_chicken", "Chicken Nugget");
        add("item.thaumaturge.chunk_pork", "Pork Nugget");
        add("item.thaumaturge.chunk_fish", "Fish Nugget");
        add("item.thaumaturge.chunk_rabbit", "Rabbit Nugget");
        add("item.thaumaturge.chunk_mutton", "Mutton Nugget");
        add("item.thaumaturge.triple_meat_treat", "Triple Meat Treat");
        add("attributes.thaumaturge.vis_discount", "Vis Discount");
        add("attributes.thaumaturge.spell_damage", "Spell Damage");
        add("attributes.thaumaturge.spell_cooldown_reduction", "Spell Cooldown Reduction");
        add("subtitles.thaumaturge.jar", "Jar clinks");
        add("subtitles.thaumaturge.zap", "Magic crackles");
        add("subtitles.thaumaturge.creak", "Tube creaks");
        add("subtitles.thaumaturge.key", "Filter clicks");
        add("subtitles.thaumaturge.pump", "Essentia pumps");
        add("subtitles.thaumaturge.squeek", "Valve squeaks");
        add("subtitles.thaumaturge.tool", "Tube clicks");
        add("block.thaumaturge.tube", "Essentia Tube");
        add("block.thaumaturge.tube_valve", "Essentia Valve");
        add("block.thaumaturge.tube_restrict", "Restricted Essentia Tube");
        add("block.thaumaturge.tube_filter", "Essentia Filter Tube");
        add("block.thaumaturge.tube_oneway", "One-Way Essentia Tube");
        add("block.thaumaturge.tube_buffer", "Essentia Buffer");

        add("item.thaumaturge.alumentum", "Alumentum");
        add("block.thaumaturge.nitor_white", "White Nitor");
        add("block.thaumaturge.nitor_orange", "Orange Nitor");
        add("block.thaumaturge.nitor_magenta", "Magenta Nitor");
        add("block.thaumaturge.nitor_light_blue", "Light Blue Nitor");
        add("block.thaumaturge.nitor_yellow", "Yellow Nitor");
        add("block.thaumaturge.nitor_lime", "Lime Nitor");
        add("block.thaumaturge.nitor_pink", "Pink Nitor");
        add("block.thaumaturge.nitor_gray", "Gray Nitor");
        add("block.thaumaturge.nitor_light_gray", "Light Gray Nitor");
        add("block.thaumaturge.nitor_cyan", "Cyan Nitor");
        add("block.thaumaturge.nitor_purple", "Purple Nitor");
        add("block.thaumaturge.nitor_blue", "Blue Nitor");
        add("block.thaumaturge.nitor_brown", "Brown Nitor");
        add("block.thaumaturge.nitor_green", "Green Nitor");
        add("block.thaumaturge.nitor_red", "Red Nitor");
        add("block.thaumaturge.nitor_black", "Black Nitor");

        ResearchTextEn.addAll(this::add);
        CommandTextEn.addAll(this::add);
        SpellTextEn.addAll(this::add);
        SpellResearchTextEn.addAll(this::add);
        LoreBookTextEn.addAll(this::add);

        add("key.thaumaturge.thaumonomicon", "Open Thaumonomicon");
        add("gui.thaumaturge.entry.advance", "Mark As Read");
        add("gui.thaumaturge.thaumonomicon.stage_complete", "Complete");
        add("gui.thaumaturge.thaumonomicon.stage_completed", "Completed");
        add("gui.thaumaturge.thaumonomicon.stage_hold", "Completing...");
        add("gui.thaumaturge.research.complete", "Research Complete!");
        add("gui.thaumaturge.thaumonomicon.stage_history", "Stage %1$d / %2$d");
        add("gui.thaumaturge.thaumonomicon.previous_stage", "Previous stage");
        add("gui.thaumaturge.thaumonomicon.next_stage", "Next stage");
        add("gui.thaumaturge.thaumonomicon.aspects_title", "Aspects of Essentia");
        add("gui.thaumaturge.thaumonomicon.knowledge_title", "Knowledge Totals");
        add("tooltip.thaumaturge.aspect.primal", "Primal Aspect");
        add("tooltip.thaumaturge.aspect.unknown", "Unknown Aspect");
        add("tooltip.thaumaturge.aspect.unknown.short", "???");
        add("tooltip.thaumaturge.aspect.unknown.desc", "Its nature is not yet understood.");
        add("tooltip.thaumaturge.aspect.composition", "%1$s + %2$s");
        add(
                "message.thaumaturge.research.discovery_error.derive",
                "To understand this you must first derive an aspect of %1$s.");
        add("gui.thaumaturge.thaumonomicon.addendum", "§oAddendum %1$s§r");

        add("jei.thaumaturge.category.arcane_workbench", "Arcane Workbench");
        add("jei.thaumaturge.arcane_workbench.vis_cost", "Vis Cost, drained from the local aura");
        add(
                "jei.thaumaturge.arcane_workbench.vis_cost_wand",
                "A slotted wand focuses the craft: its cap discount applies and it can pay %s vis per required crystal instead of consuming them");
        add("jei.thaumaturge.arcane_workbench.vis_cost_aura", "Paying with crystals instead runs unfocused: %s vis");
        add("jei.thaumaturge.category.crucible", "Crucible");
        add("jei.thaumaturge.category.dust_trigger", "Salis Mundus Trigger");
        add("jei.thaumaturge.category.multiblock_dust_trigger", "Multiblock Trigger");
        add("jei.thaumaturge.category.aspect_composition", "Aspect Composition");
        add("jei.thaumaturge.category.aspect_from_stacks", "Aspect from ItemStack");
        add("jei.thaumaturge.category.infernal_furnace", "Infernal Furnace");
        add(
                "jei.thaumaturge.dust_trigger.usage",
                "Right-click the target block with Salis Mundus to trigger this transmutation.");
        add("jei.thaumaturge.dust_trigger.target.tag", "Any block in tag %1$s");
        add(
                "jei.thaumaturge.dust_trigger.target.multiblock",
                "Right-click any block of the multiblock to trigger this transmutation.");
        add("jei.thaumaturge.research.missing_research", "Missing research: ");
        add("jei.thaumaturge.infernal_furnace.count", "Count: %s");
        add("tooltip.thaumaturge.aspects.header", "Aspects:");
        add("tooltip.thaumaturge.filter.header", "Filter:");

        add("block.thaumaturge.ore_amber", "Amber Bearing Stone");
        add("block.thaumaturge.ore_cinnabar", "Cinnabar Ore");
        add("block.thaumaturge.ore_quartz", "Quartz Ore");
        add("block.thaumaturge.deepslate_ore_amber", "Amber Bearing Deepslate");
        add("block.thaumaturge.deepslate_ore_cinnabar", "Deepslate Cinnabar Ore");
        add("block.thaumaturge.deepslate_ore_quartz", "Deepslate Quartz Ore");

        add("block.thaumaturge.alchemical_construct", "Alchemical Construct");
        add("block.thaumaturge.advanced_alchemical_construct", "Advanced Alchemical Construct");

        add("block.thaumaturge.metal_thaumium", "Thaumium Block");
        add("block.thaumaturge.metal_brass", "Alchemical Brass Block");
        add("block.thaumaturge.metal_void", "Void Metal Block");
        add("block.thaumaturge.amber_block", "Amber Block");

        add("item.thaumaturge.rare_earth", "Rare Earth");

        add("item.thaumaturge.quicksilver", "Quicksilver");
        add("item.thaumaturge.amber", "Amber");
        add("item.thaumaturge.ingot_thaumium", "Thaumium Ingot");
        add("item.thaumaturge.ingot_brass", "Alchemical Brass Ingot");
        add("item.thaumaturge.ingot_void", "Void Metal Ingot");

        add("item.thaumaturge.nugget_quartz", "Quartz Sliver");
        add("item.thaumaturge.nugget_quicksilver", "Quicksilver Drop");
        add("item.thaumaturge.nugget_thaumium", "Thaumium Nugget");
        add("item.thaumaturge.nugget_brass", "Alchemical Brass Nugget");
        add("item.thaumaturge.nugget_void", "Void Metal Nugget");

        add("item.thaumaturge.plate_iron", "Iron Plate");
        add("item.thaumaturge.plate_brass", "Alchemical Brass Plate");
        add("item.thaumaturge.plate_thaumium", "Thaumium Plate");
        add("item.thaumaturge.plate_void", "Void Metal Plate");

        add("item.thaumaturge.cluster_iron", "Native Iron Cluster");
        add("item.thaumaturge.cluster_gold", "Native Gold Cluster");
        add("item.thaumaturge.cluster_copper", "Native Copper Cluster");
        add("item.thaumaturge.cluster_silver", "Native Silver Cluster");
        add("item.thaumaturge.cluster_lead", "Native Lead Cluster");
        add("item.thaumaturge.cluster_tin", "Native Tin Cluster");
        add("item.thaumaturge.raw_cinnabar", "Raw Cinnabar");
        add("item.thaumaturge.cluster_cinnabar", "Native Cinnabar Cluster");
        add("item.thaumaturge.cluster_quartz", "Native Quartz Cluster");

        langBCrystals();
        langBaubles();
        langCStone();
        langDTrees();
        langDynamicTrees();
        langEPlants();
        langMAuraHud();
        langHContainers();
        langTaint();
        langGTools();
        langNScanning();
        langDecor();
        langCasters();
        langEnchantments();
        langGolemancy();
        langEldritch();
        langBosses();
        langConstructs();
        langDecorSweep();
        langOuterLands();
    }

    private void aspect(String tag, String name, String description, String help) {
        add("aspect.thaumaturge." + tag, name);
        add("aspect.thaumaturge." + tag + ".desc", description);
        add("aspect.thaumaturge." + tag + ".help", help);
    }

    private void researchCategory(String path, String name) {
        add("research_category.thaumaturge." + path, name);
    }

    private void card(String path, String name) {
        add("card.thaumaturge." + path + ".name", name);
    }

    private void langBCrystals() {

        add("block.thaumaturge.crystal_aer", "Air Crystal");
        add("block.thaumaturge.crystal_ignis", "Fire Crystal");
        add("block.thaumaturge.crystal_aqua", "Water Crystal");
        add("block.thaumaturge.crystal_terra", "Earth Crystal");
        add("block.thaumaturge.crystal_ordo", "Order Crystal");
        add("block.thaumaturge.crystal_perditio", "Entropy Crystal");
        add("block.thaumaturge.crystal_vitium", "Flux Crystal");
    }

    private void langBaubles() {

        add("item.thaumaturge.amulet_mundane", "Mundane Amulet");
        add("item.thaumaturge.ring_mundane", "Mundane Ring");
        add("item.thaumaturge.girdle_mundane", "Mundane Belt");
        add("item.thaumaturge.ring_apprentice", "Apprentice's Ring");
        add("item.thaumaturge.amulet_fancy", "Fancy Amulet");
        add("item.thaumaturge.ring_fancy", "Fancy Ring");
        add("item.thaumaturge.girdle_fancy", "Fancy Belt");
        add("item.thaumaturge.amulet_vis", "Vis Stone");
        add("item.thaumaturge.amulet_vis_crafted", "Amulet of Vis");
        add("item.thaumaturge.amulet_vis.text", "Recharges armor, baubles, hotbar and offhand items.");
        add("item.thaumaturge.charm_undying", "Charm of Undying");
        add("item.thaumaturge.cloud_ring", "Cloudstepper Ring");
        add("item.thaumaturge.curiosity_band", "Headband of Curiosity");
        add("item.thaumaturge.verdant_charm", "Verdant Heart Charm");
        add("item.thaumaturge.verdant_charm.life.text", "Lifegiver");
        add("item.thaumaturge.verdant_charm.sustain.text", "Sustainer");
        add("item.thaumaturge.voidseer_charm", "Voidseer's Pearl");
        add(
                "item.thaumaturge.voidseer_charm.text",
                "You peer into the inky blackness... you think you see something staring back...");
        add("item.thaumaturge.focus_pouch", "Focus Pouch");
        add("item.thaumaturge.sanity_checker", "Sanity Checker");
        add("item.thaumaturge.curio_arcane", "Arcane Curiosity");
        add("item.thaumaturge.curio_preserved", "Preserved Curiosity");
        add("item.thaumaturge.curio_ancient", "Ancient Curiosity");
        add("item.thaumaturge.curio_eldritch", "Eldritch Curiosity");
        add("item.thaumaturge.curio_knowledge", "Illuminating Curiosity");
        add("item.thaumaturge.curio_twisted", "Twisted Curiosity");
        add("item.thaumaturge.curio_rites", "Crimson Rites");
        add("message.thaumaturge.curio.knowledge_gained", "You have gained some knowledge");
        add("block.thaumaturge.mirror", "Magic Mirror");
        add("block.thaumaturge.mirror_essentia", "Essentia Mirror");
        add("item.thaumaturge.hand_mirror", "Magic Hand Mirror");
        add("message.thaumaturge.hand_mirror.linked", "Link established.");
        add("message.thaumaturge.hand_mirror.missing", "Destination mirror is missing or misplaced. Link broken.");
        add("tooltip.thaumaturge.mirror.linked_to", "Linked to %s,%s,%s in %s");
        add("message.thaumaturge.mirror.already_linked", "That mirror is already linked to a valid destination.");
        add("message.thaumaturge.curio.crimson_rites", "This book contains nothing but crazed ravings.");
        add("item.thaumaturge.creative_flux_sponge", "Creative Flux Sponge");
        add("tooltip.thaumaturge.flux_sponge.drain.0", "Right-click to drain all");
        add("tooltip.thaumaturge.flux_sponge.drain.1", "flux from 9x9 chunk area");
        add("tooltip.thaumaturge.flux_sponge.rifts.0", "Also removes flux rifts");
        add("tooltip.thaumaturge.flux_sponge.rifts.1", "if used while sneaking.");
        add("tooltip.thaumaturge.flux_sponge.creative", "Creative only");
        add("message.thaumaturge.flux_sponge.drained", "%s flux drained from 81 chunks.");
        add("message.thaumaturge.flux_sponge.rifts", "%s flux rifts removed.");
        add("item.thaumaturge.resonator", "Essentia Resonator");
        add("item.thaumaturge.fortress_helm", "Thaumium Fortress Helm");
        add("item.thaumaturge.fortress_chest", "Thaumium Fortress Cuirass");
        add("item.thaumaturge.fortress_legs", "Thaumium Fortress Thigh Guards");
        add("item.thaumaturge.fortress_helm.mask.0", "Grinning Devil");
        add("item.thaumaturge.fortress_helm.mask.1", "Angry Ghost");
        add("item.thaumaturge.fortress_helm.mask.2", "Sipping Fiend");
        add("item.thaumaturge.fortress_helm.mask.3", "Greedy Piglin");
        add("item.thaumaturge.fortress_helm.mask.4", "Weeping Ghast");
        add("item.thaumaturge.fortress_helm.mask.5", "Hollow Wither");
        add("item.thaumaturge.netherite_fortress_helm", "Netherite Fortress Helm");
        add("item.thaumaturge.netherite_fortress_chest", "Netherite Fortress Cuirass");
        add("item.thaumaturge.netherite_fortress_legs", "Netherite Fortress Thigh Guards");
        add("item.thaumaturge.void_robe_helm", "Void Thaumaturge Hood");
        add("item.thaumaturge.void_robe_chest", "Void Thaumaturge Robe");
        add("item.thaumaturge.void_robe_legs", "Void Thaumaturge Leggings");
        add("message.thaumaturge.resonator.contents", "Contains %1$s %2$s essentia");
        add("message.thaumaturge.resonator.suction", "Suction %1$s %2$s");
        add("message.thaumaturge.resonator.untyped", "Untyped");
        add("message.thaumaturge.resonator.condenser_cost", "Cost: %1$s essentia");
        add("message.thaumaturge.resonator.condenser_time", "Time: %1$s ticks (%2$s seconds)");
    }

    private void langCStone() {

        add("block.thaumaturge.stone_arcane", "Arcane Stone");
        add("block.thaumaturge.stone_arcane_brick", "Arcane Stone Brick");
        add("block.thaumaturge.stone_ancient", "Ancient Stone");
        add("block.thaumaturge.stone_ancient_tile", "Ancient Stone Tile");
        add("block.thaumaturge.stone_ancient_rock", "Ancient Rock");
        add("block.thaumaturge.stone_ancient_glyphed", "Glyphed Stone");
        add("block.thaumaturge.stone_ancient_doorway", "Ancient Barrier");
        add("block.thaumaturge.stone_eldritch_tile", "Eldritch Stone Tile");
        add("block.thaumaturge.stone_porous", "Porous Stone");
        add("block.thaumaturge.stairs_arcane", "Arcane Stone Stairs");
        add("block.thaumaturge.stairs_arcane_brick", "Arcane Brick Stairs");
        add("block.thaumaturge.stairs_ancient", "Ancient Stone Stairs");
        add("block.thaumaturge.wall_arcane_stone", "Arcane Stone Wall");
        add("block.thaumaturge.wall_arcane_brick", "Arcane Stone Brick Wall");
        add("block.thaumaturge.stone_arcane_pillar", "Arcane Stone Pillar");
        add("block.thaumaturge.wall_ancient", "Ancient Stone Wall");
        add("block.thaumaturge.stairs_ancient_tile", "Ancient Stone Tile Stairs");
        add("block.thaumaturge.slab_ancient_tile", "Ancient Stone Tile Slab");
        add("block.thaumaturge.wall_ancient_tile", "Ancient Stone Tile Wall");
        add("block.thaumaturge.stairs_ancient_rock", "Ancient Rock Stairs");
        add("block.thaumaturge.slab_ancient_rock", "Ancient Rock Slab");
        add("block.thaumaturge.wall_ancient_rock", "Ancient Rock Wall");
        add("block.thaumaturge.stone_ancient_pillar", "Ancient Stone Pillar");
        add("block.thaumaturge.slab_eldritch_stone", "Eldritch Stone Slab");
        add("block.thaumaturge.wall_eldritch_stone", "Eldritch Stone Wall");
        add("block.thaumaturge.stairs_eldritch_tile", "Eldritch Stone Tile Stairs");
        add("block.thaumaturge.wall_eldritch_tile", "Eldritch Stone Tile Wall");
        add("block.thaumaturge.stairs_eldritch_rock", "Eldritch Rock Stairs");
        add("block.thaumaturge.slab_eldritch_rock", "Eldritch Rock Slab");
        add("block.thaumaturge.wall_eldritch_rock", "Eldritch Rock Wall");
        add("block.thaumaturge.stone_eldritch_pillar", "Eldritch Stone Pillar");
    }

    private void langDTrees() {

        add("block.thaumaturge.sapling_greatwood", "Greatwood Sapling");
        add("block.thaumaturge.sapling_silverwood", "Silverwood Sapling");
        add("block.thaumaturge.log_greatwood", "Greatwood Log");
        add("block.thaumaturge.log_silverwood", "Silverwood Log");
        add("block.thaumaturge.silverwood_node_log", "Silverwood Log");
        add("block.thaumaturge.greatwood", "Greatwood");
        add("block.thaumaturge.silverwood", "Silverwood");
        add("block.thaumaturge.stripped_log_greatwood", "Stripped Greatwood Log");
        add("block.thaumaturge.stripped_log_silverwood", "Stripped Silverwood Log");
        add("block.thaumaturge.stripped_greatwood", "Stripped Greatwood");
        add("block.thaumaturge.stripped_silverwood", "Stripped Silverwood");
        add("block.thaumaturge.leaves_greatwood", "Greatwood Leaves");
        add("block.thaumaturge.leaves_silverwood", "Silverwood Leaves");
        add("block.thaumaturge.plank_greatwood", "Greatwood Planks");
        add("block.thaumaturge.plank_silverwood", "Silverwood Planks");
        add("block.thaumaturge.plank_silverwood_chiseled", "Chiseled Silverwood Planks");
    }

    private void langDynamicTrees() {
        add("block.dynamictrees.greatwood_branch", "Greatwood Tree");
        add("block.dynamictrees.silverwood_branch", "Silverwood Tree");
        add("block.dynamictrees.stripped_greatwood_branch", "Stripped Greatwood Tree");
        add("block.dynamictrees.stripped_silverwood_branch", "Stripped Silverwood Tree");
        add("block.dynamictrees.greatwood_leaves", "Greatwood Leaves");
        add("block.dynamictrees.silverwood_leaves", "Silverwood Leaves");
        add("block.dynamictrees.greatwood_sapling", "Greatwood Sapling");
        add("block.dynamictrees.silverwood_sapling", "Silverwood Sapling");
        add("item.dynamictrees.greatwood_branch", "Greatwood Tree");
        add("item.dynamictrees.silverwood_branch", "Silverwood Tree");
        add("item.dynamictrees.greatwood_seed", "Greatwood Seed");
        add("item.dynamictrees.silverwood_seed", "Silverwood Seed");
        add("species.thaumaturge.greatwood", "Greatwood");
        add("species.thaumaturge.silverwood", "Silverwood");
    }

    private void langEPlants() {

        add("block.thaumaturge.shimmerleaf", "Shimmerleaf");
        add("block.thaumaturge.ethereal_bloom", "Ethereal Bloom");
        add("block.thaumaturge.cinderpearl", "Cinderpearl");
        add("block.thaumaturge.vishroom", "Vishroom");
        add("block.thaumaturge.potted_sapling_greatwood", "Potted Greatwood Sapling");
        add("block.thaumaturge.potted_sapling_silverwood", "Potted Silverwood Sapling");
        add("block.thaumaturge.potted_ethereal_bloom", "Potted Ethereal Bloom");
        add("block.thaumaturge.potted_shimmerleaf", "Potted Shimmerleaf");
        add("block.thaumaturge.potted_cinderpearl", "Potted Cinderpearl");
        add("block.thaumaturge.potted_vishroom", "Potted Vishroom");
        add("block.thaumaturge.grass_ambient", "Ambient Grass Block");
        add("biome.thaumaturge.magical_forest", "Magical Forest");
        add("biome.thaumaturge.magical_forest_caves", "Magical Forest Caves");
        add("biome.thaumaturge.eerie", "Eerie");
        add("biome.thaumaturge.eldritch", "Eldritch");
        add("biome.thaumaturge.tainted_lands", "Tainted Lands");
    }

    private void langMAuraHud() {

        add("item.thaumaturge.goggles_revealing", "Goggles of Revealing");
    }

    private void langHContainers() {

        add("item.thaumaturge.phial.empty", "Glass Phial");
        add("item.thaumaturge.phial.filled", "Phial of %1$s Essentia");
        add("item.thaumaturge.phial.unknown", "Phial of Unknown Essentia");
        add("item.thaumaturge.primordial_pearl.pearl", "Primordial Pearl");
        add("item.thaumaturge.primordial_pearl.nodule", "Primordial Nodule");
        add("item.thaumaturge.primordial_pearl.mote", "Primordial Mote");
    }

    private void langTaint() {

        add("block.thaumaturge.flux_goo", "Flux Goo");
        add("block.thaumaturge.flux_gas", "Flux Gas");
        add("fluid_type.thaumaturge.flux_goo", "Flux Goo");

        add("block.thaumaturge.taint_rock", "Tainted Rock");
        add("block.thaumaturge.taint_soil", "Tainted Soil");
        add("block.thaumaturge.taint_crust", "Tainted Crust");
        add("block.thaumaturge.taint_geyser", "Taint Geyser");
        add("block.thaumaturge.taint_log", "Tainted Log");
        add("block.thaumaturge.taint_feature", "Taint Feature");
        add("block.thaumaturge.taint_fibre", "Taint Fibre");

        add("effect.thaumaturge.vis_exhaust", "Vis Exhaust");
        add("effect.thaumaturge.infectious_vis_exhaust", "Flux Phage");
        add("effect.thaumaturge.flux_taint", "Flux Taint");

        add("death.attack.thaumaturge.taint", "%1$s was tainted");
        add("death.attack.thaumaturge.taint.player", "%1$s was tainted whilst fighting %2$s");
        add("death.attack.thaumaturge.taint.item", "%1$s was tainted by %2$s using %3$s");
        add("death.attack.thaumaturge.tentacle", "%1$s was strangled by tentacles");
        add("death.attack.thaumaturge.tentacle.player", "%1$s was strangled by tentacles whilst fighting %2$s");
        add("death.attack.thaumaturge.tentacle.item", "%1$s was strangled by %2$s using %3$s");
        add("death.attack.thaumaturge.swarm", "%1$s was swarmed");
        add("death.attack.thaumaturge.swarm.player", "%1$s was swarmed whilst fighting %2$s");
        add("death.attack.thaumaturge.swarm.item", "%1$s was swarmed by %2$s using %3$s");
        add("death.attack.thaumaturge.dissolve", "%1$s dissolved");
        add("death.attack.thaumaturge.dissolve.player", "%1$s dissolved whilst fighting %2$s");
        add("death.attack.thaumaturge.dissolve.item", "%1$s was dissolved by %2$s using %3$s");

        add("item.thaumaturge.essentia_crystal", "%s Vis Crystal");
        add("item.thaumaturge.mana_bean", "Mana Bean");
        add("block.thaumaturge.mana_pod", "Mana Pod");
        add("item.thaumaturge.essentia_crystal.unknown", "Unknown Vis Crystal");

        add("entity.thaumaturge.thaumic_slime", "Thaumic Slime");
        add("entity.thaumaturge.taint_seed", "Taint Seed");
        add("entity.thaumaturge.taint_seed_prime", "Greater Taint Seed");
        add("entity.thaumaturge.taint_crawler", "Taint Crawler");
        add("entity.thaumaturge.taint_swarm", "Taint Swarm");
        add("entity.thaumaturge.taint_spore", "Taint Spore");
        add("entity.thaumaturge.taint_spore_swarmer", "Taint Spore Swarmer");
        add("block.thaumaturge.taint_spore_stalk", "Taint Spore Stalk");
        add("entity.thaumaturge.taintacle", "Taintacle");
        add("entity.thaumaturge.taintacle_small", "Lesser Taintacle");
        add("entity.thaumaturge.falling_taint", "Falling Taint");
        add("entity.thaumaturge.bottle_taint", "Bottle of Tainted Goo");
        add("item.thaumaturge.bottle_taint", "Bottle of Taint");
        add("entity.thaumaturge.purifying_splash_potion", "Purifying Splash Potion");
        add("item.thaumaturge.purifying_splash_potion", "Purifying Splash Potion");
        add("item.thaumaturge.tainted_goo", "Tainted Goo");
        add("item.thaumaturge.tainted_egg", "Tainted Egg");
        add("entity.thaumaturge.tainted_egg", "Tainted Egg");
        add("item.thaumaturge.taint_tendril", "Taint Tendril");
        add("entity.thaumaturge.wisp", "Wisp");
        add("entity.thaumaturge.brainy_zombie", "Angry Zombie");
        add("entity.thaumaturge.brainy_drowned", "Angry Drowned");
        add("entity.thaumaturge.brainy_husk", "Angry Husk");
        add("entity.thaumaturge.giant_brainy_zombie", "Furious Zombie");
        add("entity.thaumaturge.firebat", "Firebat");
        add("entity.thaumaturge.mind_spider", "Mind Spider");
        add("item.thaumaturge.brain", "Zombie Brain");

        add("item.thaumaturge.brainy_zombie_spawn_egg", "Angry Zombie Spawn Egg");
        add("item.thaumaturge.giant_brainy_zombie_spawn_egg", "Furious Zombie Spawn Egg");
        add("item.thaumaturge.brainy_drowned_spawn_egg", "Angry Drowned Spawn Egg");
        add("item.thaumaturge.brainy_husk_spawn_egg", "Angry Husk Spawn Egg");
        add("item.thaumaturge.firebat_spawn_egg", "Firebat Spawn Egg");
        add("item.thaumaturge.mind_spider_spawn_egg", "Mind Spider Spawn Egg");
        add("item.thaumaturge.wisp_spawn_egg", "Wisp Spawn Egg");
        add("item.thaumaturge.thaumic_slime_spawn_egg", "Thaumic Slime Spawn Egg");
        add("item.thaumaturge.taint_crawler_spawn_egg", "Taint Crawler Spawn Egg");
        add("item.thaumaturge.taintacle_spawn_egg", "Taintacle Spawn Egg");
        add("item.thaumaturge.taint_swarm_spawn_egg", "Taint Swarm Spawn Egg");
        add("item.thaumaturge.taint_seed_spawn_egg", "Taint Seed Spawn Egg");
        add("item.thaumaturge.taint_seed_prime_spawn_egg", "Greater Taint Seed Spawn Egg");
    }

    private void langGTools() {

        add("item.thaumaturge.thaumometer", "Thaumometer");
        add("item.thaumaturge.scribing_tools", "Scribing Tools");
    }

    private void langNScanning() {

        add("message.thaumaturge.scan.nothing_new", "Nothing new can be learned from this.");
        add("message.thaumaturge.scan.learned", "You have learned something new.");
        add("message.thaumaturge.scan.inventory_too_large", "Inventory too large. Only scanning first 100 items.");
        add("message.thaumaturge.celestial.already_studied", "You have already studied that today.");
        add("message.thaumaturge.celestial.cannot_note", "You are unable to take notes of your studies.");
        add("message.thaumaturge.celestial.studied", "You commit your celestial observations to memory.");
        add(
                "jei.thaumaturge.deconstruction.info",
                "Place any item that carries aspects on the Deconstruction Table and it will slowly break the item down. Each work cycle has a chance to shake loose a single research point of a random primal aspect; the richer the item's aspects, the better the odds. Click the floating aspect to collect it.");

        add("item.thaumaturge.celestial_notes", "Celestial Notes");
        add("item.thaumaturge.celestial_notes.sun.text", "Solar");
        add("item.thaumaturge.celestial_notes.stars_1.text", "Stellar, Northern Quadrant");
        add("item.thaumaturge.celestial_notes.stars_2.text", "Stellar, Southern Quadrant");
        add("item.thaumaturge.celestial_notes.stars_3.text", "Stellar, Western Quadrant");
        add("item.thaumaturge.celestial_notes.stars_4.text", "Stellar, Eastern Quadrant");
        add("item.thaumaturge.celestial_notes.moon_1.text", "Lunar, Full");
        add("item.thaumaturge.celestial_notes.moon_2.text", "Lunar, Waning Gibbous");
        add("item.thaumaturge.celestial_notes.moon_3.text", "Lunar, Third Quarter");
        add("item.thaumaturge.celestial_notes.moon_4.text", "Lunar, Waning Crescent");
        add("item.thaumaturge.celestial_notes.moon_5.text", "Lunar, New");
        add("item.thaumaturge.celestial_notes.moon_6.text", "Lunar, Waxing Crescent");
        add("item.thaumaturge.celestial_notes.moon_7.text", "Lunar, First Quarter");
        add("item.thaumaturge.celestial_notes.moon_8.text", "Lunar, Waxing Gibbous");

        add("card.thaumaturge.curio.name", "Study Curio");
        add(
                "card.thaumaturge.curio.text",
                "While examining a curio often reveals some interesting information it is much better to study it as part of controlled research.");
        add("card.thaumaturge.enchantment.name", "Study Enchantment");
        add(
                "card.thaumaturge.enchantment.text",
                "You study normal enchantment to see how it functions at a fundamental level. You are sure that is shares a lot in common with the enchantment methods used in Infusion and Artifice. You lose 5 experience levels, but will gain 15 to 20 progress in both Infusion and Auromancy. ");
        add("card.thaumaturge.beacon.name", "Aural Influence");
        add(
                "card.thaumaturge.beacon.text",
                "You believe that the beacon interacts in some way with the mystical aura. You carefully study this and while you cannot find anything concrete this time you have been inspired. You regain 2 inspiration, 1 bonus draw and an additional category will gain the full bonus upon completion. ");
        add("card.thaumaturge.dragonegg.name", "Draconic Studies");
        add(
                "card.thaumaturge.dragonegg.text",
                "The aura around the egg swirls with strange and chaotic energies. Occasionally you glimpse strange order in the chaos. ");
        add("card.thaumaturge.concentrate.name", "Concentrate");
        add(
                "card.thaumaturge.concentrate.text",
                "Often much can be learned by concentrating a substance into its purest form. Attempt to concentrate some %1$s essentia. Gain 15 Alchemy and 1 bonus draw. There is also a chance you will gain 1 inspiration.");
        add("card.thaumaturge.reactions.name", "Reactions");
        add(
                "card.thaumaturge.reactions.text",
                "Studying the reactions between two different types of vis should prove beneficial. You should study what happens when %1$s essentia reacts with %2$s essentia. Gain 25 Alchemy. There is also a chance you will gain 1 inspiration.");
        add("card.thaumaturge.synthesis.name", "Synthesis");
        add(
                "card.thaumaturge.synthesis.text",
                "When essentia combines to form more complex forms a number of interesting and intricate reactions take place. You will learn much by combining %1$s essentia with %2$s essentia and then studying the resulting combination. Gain 40 Alchemy. There is also a chance you will gain 1 inspiration.");
        add("card.thaumaturge.measure.name", "Measure");
        add(
                "card.thaumaturge.measure.text",
                "You take some time to make detailed measurements of various types of essentia and the potential vis they contain. Gain 15 Infusion progress and 1 bonus draw.");
        add("card.thaumaturge.channel.name", "Channel %1$s Essentia");
        add(
                "card.thaumaturge.channel.text",
                "You set up a simple experiment to examine what happens when you channel %1$s during infusion. Gain 25 Infusion.");
        add("card.thaumaturge.infuse.name", "Experimental Infusion");
        add(
                "card.thaumaturge.infuse.text",
                "By making assumptions on the results of infusing certain objects with essentia, and then testing those results valuable insight may be gained. You will learn much by combining %1$s essentia with %2$s and then studying the result. Gain %3$s Infusion.");
        add("card.thaumaturge.calibrate.name", "Calibrate");
        add(
                "card.thaumaturge.calibrate.text",
                "You take some time to properly calibrate your instruments and tools. Gain 15 Artifice and a bonus draw.");
        add("card.thaumaturge.mindmatter.name", "Mind over Matter");
        add(
                "card.thaumaturge.mindmatter.text",
                "You carefully examine and take apart some basic components in the hopes of finding new ways to assemble them into more complex creations. Gain %1$s Artifice. ");
        add("card.thaumaturge.tinker.name", "Tinker");
        add(
                "card.thaumaturge.tinker.text",
                "You start tinkering with some devices to find new ways of incorporating them into magical creations. Gain %1$s to %2$s Artifice.");
        add("card.thaumaturge.spellbinding.name", "Spellbinding");
        add(
                "card.thaumaturge.spellbinding.text",
                "You bind various test enchantments to small pieces of leftover crystal. They have no practical purpose, but grant you invaluable knowledge. Lose up to 5 experience levels, but gain 5 Auromancy per level lost.");
        add("card.thaumaturge.awareness.name", "Awareness");
        add(
                "card.thaumaturge.awareness.text",
                "You open yourself to the flows of vis around you. You gain a deeper understanding of how it works and the underlying nature of things, but this leaves you metaphysically vulnerable. Gain 20 Auromancy. There is a chance you gain Eldritch knowledge and Warp. ");
        add("card.thaumaturge.focus.name", "Spiritual Focus");
        add(
                "card.thaumaturge.focus.text",
                "You focus your mind on the magical and spiritual energy around you, hoping to grow more attuned to its ebb and flow. Gain 15 Auromancy and a bonus draw.");
        add("card.thaumaturge.sculpting.name", "Sculpting");
        add(
                "card.thaumaturge.sculpting.text",
                "You can hone your knowledge by creating simple and short-lived animated figurines. Gain 20 Golemancy and a bonus draw.");
        add("card.thaumaturge.scripting.name", "Scripting");
        add(
                "card.thaumaturge.scripting.text",
                "A large part of Golemancy is creating intricate arcane texts to control your creations. By creating some test scripts you can further your understanding. Gain 25 Golemancy. This consumes additional paper and ink from the research table. ");
        add("card.thaumaturge.synergy.name", "Synergy");
        add(
                "card.thaumaturge.synergy.text",
                "At its root, Golemancy is a blend of Alchemy, Artifice and Infusion. Only by fully understanding how these three disciplines interact with each other will you be able to master Golemancy. Lose 15 points divided evenly between Alchemy, Artifice and Infusion to gain 30 Golemancy. An additional category will gain the full bonus upon completion.");
        add("card.thaumaturge.darkwhisper.name", "Dark Whispers");
        add(
                "card.thaumaturge.darkwhisper.text",
                "The brain in a jar has been very talkative lately. It promises you ancient secrets for all your experience. Can you trust it?");
        add("card.thaumaturge.glyph.name", "Study Glyphs");
        add(
                "card.thaumaturge.glyph.text",
                "You study the ancient glyphs. What Eldritch secrets do they hold? You find the ancient language difficult to understand, but now and again some nugget of truth reveals itself to you.");
        add("card.thaumaturge.portal.name", "Voices from Beyond");
        add(
                "card.thaumaturge.portal.text",
                "Bathed in the light of this strange portal you find strange thoughts invading your mind. Most are incomprehensible, but some fill your mind with strange inspirations.");
        add("card.thaumaturge.revelation.name", "Revelation");
        add(
                "card.thaumaturge.revelation.text",
                "Studying the Eldritch is a dangerous pursuit, but the knowledge you can uncover is often worth it. You gain 30 Eldritch progress and 5 to 10 progress in a random category. You will also gain some temporary and normal Warp and an additional category will gain the full bonus upon completion. ");
        add("card.thaumaturge.realization.name", "Sudden Realization");
        add(
                "card.thaumaturge.realization.text",
                "While pondering the nature of the Eldritch you come to a sudden and shocking realization on the true nature of the universe. You gain 15 Eldritch progress and 5 to 10 progress in two random categories. You will also gain some temporary Warp. There is a chance you may gain some normal Warp as well.");
        add("card.thaumaturge.truth.name", "Find Truth");
        add(
                "card.thaumaturge.truth.text",
                "You desperately try and find the truth behind the Eldritch and what it could mean for the world. You gain 10 to 25 Eldritch progress and a bonus draw. You will also gain some temporary Warp.");
        add("card.thaumaturge.celestial.name", "Celestial Studies");
        add(
                "card.thaumaturge.celestial.text",
                "You take some of the celestial notes you have made and compare them for possible correlations with your primary research category. You gain 25 to 50 inspiration toward %1$s. You may gain other things as well...");

        add("research.thaumaturge.flux.warn", "Something seems to be building up in the aura. Something bad.");
        add("research.thaumaturge.warp.warn", "My mind reels from the knowledge I have gained");
        add("research.thaumaturge.oculus.title", "The Oculus");
        add(
                "research.thaumaturge.oculus.stage_0",
                "The whispers have grown into a chorus and at last I understand what they want of me. The obelisks scattered across the world are not monuments - they are doors, and every door has a key.<BR>The strange altars where I first encountered the crimson cult hold a keystone marked with four empty sockets. Four eyes must be seated there, crafted or bargained for, and the sinister energies above the keystone must remain intact.<BR>Before I attempt something this reckless I should set my theories in order.");
        add(
                "research.thaumaturge.oculus.stage_1",
                "It was all so simple. I am amazed the Crimson Cultists never discovered this.<BR>Four Eldritch Eyes seated upon the keystone, then a slow, steady discharge of vis channeled through my wand into the altar. I must hold the channel until the Eye opens. If I wander off or the aura runs dry the working fizzles and the vis is lost, though the eyes stay seated.<BR>A warning to myself: once three eyes are in place the obelisk stirs, and its guardians come looking for whoever is meddling with it.<BR>The eyes are spent in the opening, and a keystone left empty will take four more. Seat them and channel again and the door swings onto somewhere else entirely. An altar already used is not an altar exhausted.<BR>Of course I have no idea what that means. No matter, only fools fear the unknown!");
        add("research.thaumaturge.enter_outer_lands.title", "The Outer Lands");
        add(
                "research.thaumaturge.enter_outer_lands.stage_0",
                "I have stepped through the portal and into somewhere else entirely. The air is still, the stone is old and cut with a purpose I cannot read, and the light comes from nowhere in particular. Whoever built this place has been gone a long time, or so I hope.<BR>I should tread carefully and record everything I find.");
        add("research.thaumaturge.outer_revelations.title", "Outer Revelations");
        add(
                "research.thaumaturge.outer_revelations.stage_0",
                "The crystals growing from the stone here, and the crust that glows along the walls, are not decoration. Scanning them, I sense the same alien quality I have found in ender pearls and the things of the End, only far stronger and far older.<BR>This place was not built by anyone from my world. Whatever its makers wanted from it, they wanted it badly enough to wall it away.");
        add(
                "gui.thaumaturge.altar.ritual_unknown",
                "The keystone hums with power, but its purpose escapes you... for now.");
        add("gui.thaumaturge.labyrinth.unavailable", "The way beyond is sealed. Nothing answers from the other side.");
        add("gui.thaumaturge.labyrinth.disabled", "The labyrinth is disabled in the server configuration.");
        add("gui.thaumaturge.labyrinth.closed", "The way beyond has closed.");
        add(
                "gui.thaumaturge.labyrinth.lock.peaceful",
                "The lock does not stir. Nothing waits beyond while the world is at peace.");
        add("gui.thaumaturge.labyrinth.lock.open", "The lock has already been opened.");
        add("gui.thaumaturge.labyrinth.lock.wrong_key", "This tablet was carved for another labyrinth.");
        add("gui.thaumaturge.reliquary.claimed", "The reliquary yields its contents to you.");
        add("gui.thaumaturge.reliquary.already_claimed", "The reliquary has nothing more for you.");
        add(
                "gui.thaumaturge.reliquary.ineligible",
                "The reliquary does not recognise you. You took no part in the fight.");
        add("gui.thaumaturge.reliquary.warded", "Wards still bind the reliquary.");
        add("gui.thaumaturge.reliquary.reissued", "The reliquary carves you a new tablet.");
        add("tooltip.thaumaturge.runed_tablet.bound", "Bound to labyrinth %s");
        add("gui.thaumaturge.runed_tablet.faint", "The tablet hums faintly.");
        add("gui.thaumaturge.runed_tablet.warm", "The tablet grows warm in your hand.");
        add("gui.thaumaturge.runed_tablet.fierce", "The tablet burns with the lock's call.");
        add("block.thaumaturge.eldritch_reliquary", "Eldritch Reliquary");
        add("gui.thaumaturge.labyrinth.lock.title", "The Lock Awakens");
        add("gui.thaumaturge.labyrinth.lock.subtitle", "Something stirs beyond the door");
        add("gui.thaumaturge.labyrinth.conquered.title", "Labyrinth Conquered");
        add("gui.thaumaturge.labyrinth.conquered.subtitle", "The guardian of this place has fallen");
        add("gui.thaumaturge.labyrinth.hall_protected", "The hall resists your meddling.");
        add("gui.thaumaturge.labyrinth.encounter", "Labyrinth Guardian");
        add(LabyrinthEncounterBootstrap.nameKey(LabyrinthEncounterBootstrap.WARDEN), "The Eldritch Warden");
        add(
                LabyrinthEncounterBootstrap.announceKey(LabyrinthEncounterBootstrap.WARDEN),
                "The Warden rises to bar the way");
        add(LabyrinthEncounterBootstrap.nameKey(LabyrinthEncounterBootstrap.GOLEM), "The Eldritch Golem");
        add(
                LabyrinthEncounterBootstrap.announceKey(LabyrinthEncounterBootstrap.GOLEM),
                "Ancient stone grinds into motion");
        add(LabyrinthEncounterBootstrap.nameKey(LabyrinthEncounterBootstrap.CRIMSON_PORTAL), "The Crimson Portal");
        add(
                LabyrinthEncounterBootstrap.announceKey(LabyrinthEncounterBootstrap.CRIMSON_PORTAL),
                "The Crimson Cult tears open a gate");
        add(LabyrinthEncounterBootstrap.nameKey(LabyrinthEncounterBootstrap.TAINT_SWARM), "The Taint Swarm");
        add(
                LabyrinthEncounterBootstrap.announceKey(LabyrinthEncounterBootstrap.TAINT_SWARM),
                "Writhing taint erupts from below");
        add(LabyrinthEncounterBootstrap.nameKey(LabyrinthEncounterBootstrap.HIEROPHANT), "The Hierophant");
        add(
                LabyrinthEncounterBootstrap.announceKey(LabyrinthEncounterBootstrap.HIEROPHANT),
                "The Hierophant descends to judge you");
        add("gui.thaumaturge.altar.need_eyes", "The keystone needs four Eldritch Eyes before it will answer.");
        add("gui.thaumaturge.altar.no_node", "There is no aura node above the keystone to tear open.");
        add("gui.thaumaturge.altar.already_open", "The way beyond already stands open.");
        add("gui.thaumaturge.altar.ritual_begin", "The keystone drinks from the aura...");
        add("gui.thaumaturge.altar.ritual_broken", "The ritual breaks apart.");
        add("gui.thaumaturge.altar.ritual_complete", "The veil tears open.");
        add("gui.thaumaturge.altar.labyrinth_full", "Nothing answers from beyond. Too many ways already stand open.");
        add("commands.thaumaturge.labyrinth.unknown", "No labyrinth with id %s");
        add("commands.thaumaturge.labyrinth.not_inside", "You are not inside a labyrinth");
        add(
                "commands.thaumaturge.labyrinth.create.failed",
                "The labyrinth could not be created. Check the server log.");
        add("commands.thaumaturge.labyrinth.create.success", "Created labyrinth %s (%sx%s cells, encounter %s)");
        add("commands.thaumaturge.labyrinth.list.header", "%s labyrinths:");
        add("commands.thaumaturge.labyrinth.list.entry", "#%s %sx%s %s, opened from %s %s");
        add(
                "commands.thaumaturge.labyrinth.info",
                "Labyrinth %s (%s): %sx%s cells, phase %s, encounter %s, arrival %s, key room %s, lock %s, boss hall centre %s, %s pending triggers");
        add(
                "commands.thaumaturge.labyrinth.info.encounter",
                "Encounter %s (forced %s): %s bound, %s defeated, scaled for %s; boss hall %s to %s");
        add("commands.thaumaturge.labyrinth.retire.success", "Retired labyrinth %s");
        add("commands.thaumaturge.labyrinth.restamp.success", "Queued %s loaded chunks of labyrinth %s for rebuilding");
        add(
                "commands.thaumaturge.labyrinth.regenerate.success",
                "Rebuilt labyrinth %s with a new layout, generation %s");
        add(
                "commands.thaumaturge.labyrinth.regenerate.failed",
                "The labyrinth could not be rebuilt. Check the server log.");
        add("commands.thaumaturge.labyrinth.portal.success", "Opened a portal into labyrinth %s at %s");
        add("commands.thaumaturge.labyrinth.phase.success", "Labyrinth %s is now %s");
        add("commands.thaumaturge.labyrinth.phase.unknown", "Unknown phase %s");
        add("commands.thaumaturge.labyrinth.encounter.success", "Labyrinth %s will run encounter %s");
        add("commands.thaumaturge.labyrinth.encounter.unknown", "Unknown encounter %s");
    }

    private void langDecor() {

        add("block.thaumaturge.dioptra", "Thaumic Dioptra");
        add("block.thaumaturge.vis_battery", "Vis Battery");
        add("block.thaumaturge.matrix_speed", "Infusion Speed Stone");
        add("block.thaumaturge.matrix_cost", "Infusion Cost Stone");
        add("block.thaumaturge.jar_brain", "Brain in a Jar");
        add("block.thaumaturge.arcane_ear", "Arcane Ear");
        add("block.thaumaturge.arcane_ear_toggle", "Arcane Ear (Toggle)");
        add("block.thaumaturge.lamp_arcane", "Arcane Lamp");
        add("block.thaumaturge.lamp_growth", "Lamp of Growth");
        add("block.thaumaturge.lamp_fertility", "Lamp of Fertility");
        add("block.thaumaturge.centrifuge", "Essentia Centrifuge");
        add("block.thaumaturge.hungry_chest", "Hungry Chest");
        add("block.thaumaturge.everfull_urn", "Everfull Urn");
        add("block.thaumaturge.vis_generator", "Vis Generator");
        add("block.thaumaturge.essentia_input", "Filling Essentia Transfuser");
        add("block.thaumaturge.essentia_output", "Emptying Essentia Transfuser");
        add("block.thaumaturge.condenser", "Flux Condenser");
        add("block.thaumaturge.condenser_lattice", "Flux Condenser Lattice");
        add("block.thaumaturge.condenser_lattice_dirty", "Clogged Flux Condenser Lattice");
        add("block.thaumaturge.stabilizer", "Stabilizer");
        add("block.thaumaturge.redstone_relay", "Redstone Relay");
        add("block.thaumaturge.void_siphon", "Void Siphon");
        add("block.thaumaturge.thaumatorium", "Thaumatorium");
        add("block.thaumaturge.thaumatorium_top", "Thaumatorium");
        add("block.thaumaturge.brain_box", "Mnemonic Matrix");
        add("item.thaumaturge.tallow", "Magic Tallow");
        add("block.thaumaturge.placeholder_obsidian", "Infernal Furnace");
        add("block.thaumaturge.placeholder_nether_bricks", "Infernal Furnace");
        add("item.thaumaturge.warping", "Warping");
        add("effect.thaumaturge.thaumarhia", "Thaumorrhea");
        add("effect.thaumaturge.unnatural_hunger", "Unnatural Hunger");
        add("effect.thaumaturge.sun_scorned", "Sun Scorned");
        add("effect.thaumaturge.death_gaze", "Deadly Gaze");
        add("effect.thaumaturge.blurred_vision", "Blurred Vision");
        add("effect.thaumaturge.warp_ward", "Warp Ward");
        add("warp.thaumaturge.gain.permanent", "You have gained permanent Warp!");
        add("warp.thaumaturge.gain.normal", "You have gained Warp!");
        add("warp.thaumaturge.gain.temporary", "You have gained temporary Warp!");
        add("warp.thaumaturge.lose.permanent", "You have lost permanent Warp!");
        add("warp.thaumaturge.lose.normal", "You have lost Warp!");
        add("warp.thaumaturge.lose.temporary", "You have lost temporary Warp!");
        add("warp.thaumaturge.text.1", "You feel oddly drained.");
        add("warp.thaumaturge.text.2", "A sudden and unnatural hunger consumes you.");
        add("warp.thaumaturge.text.3", "Strange whispers reveal secrets to you.");
        add("warp.thaumaturge.text.4", "Your vision becomes strange and grim.");
        add("warp.thaumaturge.text.5", "The light suddenly becomes overwhelmingly bright and burns your skin.");
        add("warp.thaumaturge.text.6", "A thick fog appears from nowhere. Something stirs in its depths.");
        add("warp.thaumaturge.text.7", "They're everywhere! Run!");
        add("warp.thaumaturge.text.8", "Surely there must be a way to stop these headaches?");
        add("warp.thaumaturge.text.9", "You suddenly feel reluctant to break things.");
        add("warp.thaumaturge.text.10", "Your perception suddenly expands.");
        add("warp.thaumaturge.text.11", "What was that noise? Something is behind you.");
        add("warp.thaumaturge.text.12", "Something is following you.");
        add("warp.thaumaturge.text.13", "Something is watching you. Maybe it is time to stop.");
        add("warp.thaumaturge.text.14", "You have a moment of clarity.");
        add("warp.thaumaturge.text.15", "Your stomach suddenly gurgles very strangely.");
        add("warp.thaumaturge.text.16", "The faint sound of chanting can be heard nearby.");
        add("warp.thaumaturge.text.hunger.1", "Your hunger cannot be satisfied with normal food.");
        add("warp.thaumaturge.text.hunger.2", "Your hunger begins to fade.");
        add(
                "warp.thaumaturge.fluxevent.1",
                "The nearby aura suddenly twists and warps, leaving your thoughts in a shambles.");
        add("warp.thaumaturge.fluxevent.2", "You feel something invading your mind and sapping your will.");
        add("warp.thaumaturge.fluxevent.3", "You feel a sudden release of magical tension nearby.");
        add("entity.thaumaturge.flux_rift", "Flux Rift");
        add("item.thaumaturge.void_seed", "Void Seed");
        add("item.thaumaturge.causality_collapser", "Causality Collapser");
        add("block.thaumaturge.infusion_matrix", "Runic Matrix");
        add("block.thaumaturge.pedestal_arcane", "Arcane Pedestal");
        add("block.thaumaturge.recharge_pedestal", "Recharge Pedestal");
        add("block.thaumaturge.pedestal_ancient", "Ancient Pedestal");
        add("block.thaumaturge.pedestal_eldritch", "Eldritch Pedestal");
        add("block.thaumaturge.pillar_arcane", "Infusion Pillar");
        add("block.thaumaturge.pillar_ancient", "Ancient Infusion Pillar");
        add("block.thaumaturge.pillar_eldritch", "Eldritch Infusion Pillar");
        add("gui.thaumaturge.infusion.instability", "Instability: %s");
        add("gui.thaumaturge.infusion.instability.0", "Negligible");
        add("gui.thaumaturge.infusion.instability.1", "Minor");
        add("gui.thaumaturge.infusion.instability.2", "Moderate");
        add("gui.thaumaturge.infusion.instability.3", "High");
        add("gui.thaumaturge.infusion.instability.4", "Very High");
        add("gui.thaumaturge.infusion.instability.5", "Dangerous");
        add("gui.thaumaturge.infusion.stability.very_stable", "Very Stable");
        add("gui.thaumaturge.infusion.stability.stable", "Stable");
        add("gui.thaumaturge.infusion.stability.unstable", "Unstable");
        add("gui.thaumaturge.infusion.stability.very_unstable", "Dangerously Unstable");
        add("gui.thaumaturge.infusion.stability.gain_amount", "%s gain / cycle");
        add("gui.thaumaturge.infusion.stability.loss_range", "0 to %s loss / cycle");
        add("entity.thaumaturge.causality_collapser", "Causality Collapser");
        add("item.thaumaturge.thaumium_sword", "Thaumium Sword");
        add("item.thaumaturge.thaumium_pickaxe", "Thaumium Pickaxe");
        add("item.thaumaturge.thaumium_axe", "Thaumium Axe");
        add("item.thaumaturge.thaumium_shovel", "Thaumium Shovel");
        add("item.thaumaturge.thaumium_hoe", "Thaumium Hoe");
        add("item.thaumaturge.thaumium_helm", "Thaumium Helm");
        add("item.thaumaturge.thaumium_chest", "Thaumium Chestplate");
        add("item.thaumaturge.thaumium_legs", "Thaumium Greaves");
        add("item.thaumaturge.thaumium_boots", "Thaumium Boots");
        add("item.thaumaturge.void_sword", "Void Sword");
        add("item.thaumaturge.thaumium_shield", "Thaumium Shield");
        add("item.thaumaturge.mirror_shield", "Mirror Shield");
        add("item.thaumaturge.void_shield", "Void Shield");
        add("item.thaumaturge.void_pickaxe", "Void Pickaxe");
        add("item.thaumaturge.void_axe", "Void Axe");
        add("item.thaumaturge.void_shovel", "Void Shovel");
        add("item.thaumaturge.void_hoe", "Void Hoe");
        add("item.thaumaturge.void_helm", "Void Helm");
        add("item.thaumaturge.void_chest", "Void Chestplate");
        add("item.thaumaturge.void_legs", "Void Greaves");
        add("item.thaumaturge.void_boots", "Void Boots");
        add("item.thaumaturge.elemental_sword", "Sword of the Zephyr");
        add("item.thaumaturge.elemental_pickaxe", "Pickaxe of the Core");
        add("item.thaumaturge.elemental_axe", "Axe of the Stream");
        add("item.thaumaturge.elemental_shovel", "Shovel of the Earthmover");
        add("item.thaumaturge.elemental_hoe", "Hoe of Growth");
        add("item.thaumaturge.primal_crusher", "Primal Crusher");
        add("item.thaumaturge.traveller_boots", "Boots of the Traveller");
        add("item.thaumaturge.thaumostatic_harness", "Thaumostatic Harness");
        add("tooltip.thaumaturge.thaumostatic_harness.fuel", "%1$s x %2$s");
        add("item.thaumaturge.cloth_chest", "Apprentice's Robes");
        add("item.thaumaturge.cloth_legs", "Apprentice's Leggings");
        add("item.thaumaturge.cloth_boots", "Apprentice's Boots");

        add("block.thaumaturge.candle_holder_brass", "Brass Candle Holder");
        add("block.thaumaturge.candle_holder_thaumium", "Thaumium Candle Holder");
        add("block.thaumaturge.candle_holder_void", "Void Metal Candle Holder");
        add("block.thaumaturge.candle_white", "White Tallow Candle");
        add("block.thaumaturge.banner_white", "White Banner");
        add("block.thaumaturge.wall_banner_white", "White Banner");
        add("block.thaumaturge.candle_orange", "Orange Tallow Candle");
        add("block.thaumaturge.banner_orange", "Orange Banner");
        add("block.thaumaturge.wall_banner_orange", "Orange Banner");
        add("block.thaumaturge.candle_magenta", "Magenta Tallow Candle");
        add("block.thaumaturge.banner_magenta", "Magenta Banner");
        add("block.thaumaturge.wall_banner_magenta", "Magenta Banner");
        add("block.thaumaturge.candle_light_blue", "Light Blue Tallow Candle");
        add("block.thaumaturge.banner_light_blue", "Light Blue Banner");
        add("block.thaumaturge.wall_banner_light_blue", "Light Blue Banner");
        add("block.thaumaturge.candle_yellow", "Yellow Tallow Candle");
        add("block.thaumaturge.banner_yellow", "Yellow Banner");
        add("block.thaumaturge.wall_banner_yellow", "Yellow Banner");
        add("block.thaumaturge.candle_lime", "Lime Tallow Candle");
        add("block.thaumaturge.banner_lime", "Lime Banner");
        add("block.thaumaturge.wall_banner_lime", "Lime Banner");
        add("block.thaumaturge.candle_pink", "Pink Tallow Candle");
        add("block.thaumaturge.banner_pink", "Pink Banner");
        add("block.thaumaturge.wall_banner_pink", "Pink Banner");
        add("block.thaumaturge.candle_gray", "Gray Tallow Candle");
        add("block.thaumaturge.banner_gray", "Gray Banner");
        add("block.thaumaturge.wall_banner_gray", "Gray Banner");
        add("block.thaumaturge.candle_light_gray", "Light Gray Tallow Candle");
        add("block.thaumaturge.banner_light_gray", "Light Gray Banner");
        add("block.thaumaturge.wall_banner_light_gray", "Light Gray Banner");
        add("block.thaumaturge.candle_cyan", "Cyan Tallow Candle");
        add("block.thaumaturge.banner_cyan", "Cyan Banner");
        add("block.thaumaturge.wall_banner_cyan", "Cyan Banner");
        add("block.thaumaturge.candle_purple", "Purple Tallow Candle");
        add("block.thaumaturge.banner_purple", "Purple Banner");
        add("block.thaumaturge.wall_banner_purple", "Purple Banner");
        add("block.thaumaturge.candle_blue", "Blue Tallow Candle");
        add("block.thaumaturge.banner_blue", "Blue Banner");
        add("block.thaumaturge.wall_banner_blue", "Blue Banner");
        add("block.thaumaturge.candle_brown", "Brown Tallow Candle");
        add("block.thaumaturge.banner_brown", "Brown Banner");
        add("block.thaumaturge.wall_banner_brown", "Brown Banner");
        add("block.thaumaturge.candle_green", "Green Tallow Candle");
        add("block.thaumaturge.banner_green", "Green Banner");
        add("block.thaumaturge.wall_banner_green", "Green Banner");
        add("block.thaumaturge.candle_red", "Red Tallow Candle");
        add("block.thaumaturge.banner_red", "Red Banner");
        add("block.thaumaturge.wall_banner_red", "Red Banner");
        add("block.thaumaturge.candle_black", "Black Tallow Candle");
        add("block.thaumaturge.banner_black", "Black Banner");
        add("block.thaumaturge.wall_banner_black", "Black Banner");
        add("block.thaumaturge.banner_crimson_cult", "Crimson Cult Banner");
        add("block.thaumaturge.wall_banner_crimson_cult", "Crimson Cult Banner");
    }

    private void langCasters() {

        add("key.category.thaumaturge.main", "Thaumaturge");
        add("key.thaumaturge.change_focus", "Change Wand Focus");
        add("key.thaumaturge.misc_toggle", "Misc Wand Toggle");
        add("key.thaumaturge.toggle_hover", "Activate Hover Harness");
        add("item.thaumaturge.wand", "Wand");
        add("item.thaumaturge.wand.named", "%1$s %2$s Wand");
        add("item.thaumaturge.wand.sceptre", "%1$s %2$s Scepter");
        add("item.thaumaturge.wand.staff", "%1$s %2$s Staff");
        add("wand.thaumaturge.cap.iron", "Iron Capped");
        add("wand.thaumaturge.cap.copper", "Copper Capped");
        add("wand.thaumaturge.cap.gold", "Gold Banded");
        add("wand.thaumaturge.cap.silver", "Silver Bossed");
        add("wand.thaumaturge.cap.thaumium", "Thaumium Bossed");
        add("wand.thaumaturge.cap.void", "Void Aspected");
        add("wand.thaumaturge.rod.wood", "Wooden");
        add("wand.thaumaturge.rod.greatwood", "Greatwood");
        add("wand.thaumaturge.rod.silverwood", "Silverwood");
        add("wand.thaumaturge.rod.obsidian", "Obsidian");
        add("wand.thaumaturge.rod.blaze", "Blazing");
        add("wand.thaumaturge.rod.ice", "Icy");
        add("wand.thaumaturge.rod.bone", "Bone");
        add("wand.thaumaturge.rod.reed", "Reed");
        add("wand.thaumaturge.rod.quartz", "Quartz");
        add("wand.thaumaturge.rod.primal", "Primal");
        add("tooltip.thaumaturge.focus_pouch.count", "Holds %1$s/%2$s foci");
        add("gui.thaumaturge.thaumometer.node", "Aura Node");
        add("gui.thaumaturge.thaumometer.node_energized", "Energized Aura Node");
        add("tooltip.thaumaturge.node.type_modifier", "%1$s, %2$s");
        add("nodetype.thaumaturge.normal", "Normal");
        add("nodetype.thaumaturge.unstable", "Unstable");
        add("nodetype.thaumaturge.dark", "Sinister");
        add("nodetype.thaumaturge.tainted", "Tainted");
        add("nodetype.thaumaturge.hungry", "Hungry");
        add("nodetype.thaumaturge.pure", "Pure");
        add("nodemod.thaumaturge.bright", "Bright");
        add("nodemod.thaumaturge.pale", "Pale");
        add("nodemod.thaumaturge.fading", "Fading");
        add("message.thaumaturge.wand.no_aura", "The aura here is too weak to draw upon");
        add(
                "message.thaumaturge.node_jar.no_research",
                "You sense potential in this arrangement, but lack the knowledge to exploit it");
        add(
                "message.thaumaturge.node_jar.structure",
                "The ritual fails - the node must be sealed in glass on all sides and capped with a roof of wooden slabs");
        add(
                "message.thaumaturge.node_jar.vis",
                "The ritual fails - it demands %s vis of each primal aspect from wands in your hotbar");
        add("message.thaumaturge.node_jar.warded", "The ritual cannot remove another player's ward");
        add(
                "message.thaumaturge.salis_mundus.no_research",
                "The dust sparkles with promise, but you lack the knowledge to direct it");
        add("message.thaumaturge.arcane_workbench.staff", "A staff is too unwieldy to use at the workbench");
        add("tooltip.thaumaturge.wand.capacity", "Capacity %s");
        add("tooltip.thaumaturge.wand.discount", "Vis discount: %s%%");
        add("tooltip.thaumaturge.wand.discount.aspects", "Vis discount: %s");
        add("tooltip.thaumaturge.wand.discount.aspect", "%1$s: %2$s%%");
        add("item.thaumaturge.wand_cap_iron", "Iron Cap");
        add("item.thaumaturge.wand_cap_copper", "Copper Cap");
        add("item.thaumaturge.wand_cap_gold", "Gold Cap");
        add("item.thaumaturge.wand_cap_silver_inert", "Inert Silver Cap");
        add("item.thaumaturge.wand_cap_silver", "Charged Silver Cap");
        add("item.thaumaturge.wand_cap_thaumium_inert", "Inert Thaumium Cap");
        add("item.thaumaturge.wand_cap_thaumium", "Charged Thaumium Cap");
        add("item.thaumaturge.wand_cap_void_inert", "Inert Void metal Cap");
        add("item.thaumaturge.wand_cap_void", "Charged Void metal Cap");
        add("item.thaumaturge.wand_rod_greatwood", "Greatwood Rod");
        add("item.thaumaturge.wand_rod_obsidian", "Obsidian Rod");
        add("item.thaumaturge.wand_rod_blaze", "Blazing Rod");
        add("item.thaumaturge.wand_rod_ice", "Icy Rod");
        add("item.thaumaturge.wand_rod_quartz", "Quartz Rod");
        add("item.thaumaturge.wand_rod_bone", "Bone Rod");
        add("item.thaumaturge.wand_rod_reed", "Reed Rod");
        add("item.thaumaturge.wand_rod_silverwood", "Silverwood Rod");
        add("item.thaumaturge.staff_rod_greatwood", "Greatwood Staff Core");
        add("item.thaumaturge.staff_rod_obsidian", "Obsidian Staff Core");
        add("item.thaumaturge.staff_rod_blaze", "Blazing Staff Core");
        add("item.thaumaturge.staff_rod_ice", "Icy Staff Core");
        add("item.thaumaturge.staff_rod_quartz", "Quartz Staff Core");
        add("item.thaumaturge.staff_rod_bone", "Bone Staff Core");
        add("item.thaumaturge.staff_rod_reed", "Reed Staff Core");
        add("item.thaumaturge.staff_rod_silverwood", "Silverwood Staff Core");
        add("item.thaumaturge.staff_rod_primal", "Staff Core of the Primal");
        add("item.thaumaturge.primal_charm", "Primal Charm");
        add("tooltip.thaumaturge.primal_charm.0", "It seems to be leaking");
        add("tooltip.thaumaturge.primal_charm.1", "Six colours chase each other through it");
        add("tooltip.thaumaturge.primal_charm.2", "It hums faintly against your palm");
        add("tooltip.thaumaturge.primal_charm.3", "Warm on one side, cold on the other");
        add("tooltip.thaumaturge.primal_charm.4", "Something inside it wants to be whole");
        add("item.thaumaturge.focus_1", "Blank Lesser Focus");
        add("item.thaumaturge.focus_2", "Blank Advanced Focus");
        add("item.thaumaturge.focus_3", "Blank Greater Focus");
        add("entity.thaumaturge.aspect_orb", "Aspect Orb");
        add("entity.thaumaturge.focus_projectile", "Focus Projectile");
        add("entity.thaumaturge.focus_cloud", "Focus Cloud");
        add("entity.thaumaturge.focus_mine", "Focus Mine");
        add("entity.thaumaturge.spell_bat", "Spellbat");
        add("entity.thaumaturge.special_item", "Special Item");
        add("entity.thaumaturge.following_item", "Following Item");
        add("entity.thaumaturge.thrown_alumentum", "Thrown Alumentum");

        add("block.thaumaturge.node", "Aura Node");
        add("block.thaumaturge.jar_node", "Node in a Jar");
        add("block.thaumaturge.node_stabilizer", "Node Stabilizer");
        add("block.thaumaturge.node_stabilizer_advanced", "Advanced Node Stabilizer");
        add("block.thaumaturge.hole", "Dimensional Tear");
        add("block.thaumaturge.effect_sap", "Sapping Field");

        add("death.attack.thaumaturge.focus_fire", "%1$s was burned to a crisp by magic");
        add("death.attack.thaumaturge.focus_fire.player", "%1$s was burned to a crisp by %2$s's magic");
        add("death.attack.thaumaturge.focus_fire.item", "%1$s was burned to a crisp by %2$s using %3$s");
        add("death.attack.thaumaturge.focus_frost", "%1$s was frozen by magic");
        add("death.attack.thaumaturge.focus_frost.player", "%1$s was frozen by %2$s's magic");
        add("death.attack.thaumaturge.focus_frost.item", "%1$s was frozen by %2$s using %3$s");
        add("block.thaumaturge.focal_manipulator", "Focal Manipulator");
        add("gui.thaumaturge.golembuilder.stat.health", "Health");
        add("gui.thaumaturge.golembuilder.stat.armor", "Armour");
        add("gui.thaumaturge.golembuilder.stat.damage", "Damage");
        add("gui.thaumaturge.golembuilder.craft", "Assemble Golem");
        add("gui.thaumaturge.golembuilder.problem.in_progress", "Assembly in progress...");
        add("gui.thaumaturge.golembuilder.problem.no_parts", "No golem parts are available");
        add("gui.thaumaturge.golembuilder.problem.component", "Missing %sx %s");
        add("gui.thaumaturge.golembuilder.problem.ready", "Ready to assemble!");
    }

    private void langEnchantments() {

        add("enchantment.thaumaturge.collector", "Collector");
        add("enchantment.thaumaturge.destructive", "Destructive");
        add("enchantment.thaumaturge.burrowing", "Burrowing");
        add("enchantment.thaumaturge.sounding", "Sounding");
        add("enchantment.thaumaturge.refining", "Refining");
        add("enchantment.thaumaturge.arcing", "Arcing");
        add("enchantment.thaumaturge.essence", "Essence Harvester");
        add("enchantment.thaumaturge.lamplight", "Lamplighter");
        add("block.thaumaturge.effect_glimmer", "Glimmer");
        add("block.thaumaturge.mage_light", "Mage Light");
    }

    private void langGolemancy() {

        add("item.thaumaturge.mind_clockwork", "Clockwork Mind");
        add("item.thaumaturge.mind_biothaumic", "Biothaumic Mind");
        add("item.thaumaturge.module_vision", "Vision Module");
        add("item.thaumaturge.module_aggression", "Aggression Module");
        add("item.thaumaturge.golem_bell", "Golemancer's Bell");
        add("item.thaumaturge.golem", "Golem");
        add("item.thaumaturge.golem_top_hat", "Golem Accessory: Top Hat");
        add("item.thaumaturge.golem_fez", "Golem Accessory: Fez");
        add("item.thaumaturge.golem_glasses", "Golem Accessory: Spectacles");
        add("item.thaumaturge.golem_bowtie", "Golem Accessory: Bowtie");
        add("item.thaumaturge.golem_visor", "Golem Accessory: Visor");
        add("item.thaumaturge.seal_blank", "Blank Seal");
        add("item.thaumaturge.seal_pickup", "Control Seal: Collect");
        add("item.thaumaturge.seal_pickup_advanced", "Advanced Control Seal: Collect");
        add("item.thaumaturge.seal_fill", "Control Seal: Store");
        add("item.thaumaturge.seal_fill_advanced", "Advanced Control Seal: Store");
        add("item.thaumaturge.seal_empty", "Control Seal: Empty");
        add("item.thaumaturge.seal_empty_advanced", "Advanced Control Seal: Empty");
        add("item.thaumaturge.seal_harvest", "Control Seal: Harvest");
        add("item.thaumaturge.seal_butcher", "Control Seal: Butcher");
        add("item.thaumaturge.seal_guard", "Control Seal: Guard");
        add("item.thaumaturge.seal_guard_advanced", "Advanced Control Seal: Guard");
        add("item.thaumaturge.seal_lumber", "Control Seal: Lumberjack");
        add("item.thaumaturge.seal_breaker", "Control Seal: Block Breaker");
        add("item.thaumaturge.seal_breaker_advanced", "Control Seal: Advanced Block Breaker");
        add("item.thaumaturge.seal_use", "Control Seal: Use");
        add("item.thaumaturge.seal_provider", "Control Seal: Provide");
        add("item.thaumaturge.seal_stock", "Control Seal: Stock");
        add("block.thaumaturge.levitator", "Arcane Levitator");
        add("block.thaumaturge.item_grate", "Item Grate");
        add("block.thaumaturge.tallow_block", "Tallow Block");
        add("block.thaumaturge.golem_fetter", "Golem Fetter");
        add("block.thaumaturge.warded_glass", "Warded Glass");
        add("block.thaumaturge.arcane_door", "Arcane Door");
        add("block.thaumaturge.advanced_alchemical_furnace", "Advanced Alchemical Furnace");
        add("block.thaumaturge.advanced_alchemical_furnace_alembic_placeholder", "Alembic");
        add("block.thaumaturge.advanced_alchemical_furnace_construct_placeholder", "Alchemical Construct");
        add(
                "block.thaumaturge.advanced_alchemical_furnace_advanced_construct_placeholder",
                "Advanced Alchemical Construct");
        add("block.thaumaturge.advanced_alchemical_furnace_nozzle", "Advanced Alchemical Furnace Nozzle");
        add("block.thaumaturge.essentia_crystalizer", "Essentia Crystallizer");
        add("block.thaumaturge.essentia_reservoir", "Essentia Reservoir");
        add("block.thaumaturge.flux_scrubber", "Flux Scrubber");
        add("block.thaumaturge.arcane_pressure_plate", "Arcane Pressure Plate");
        add("item.thaumaturge.arcane_key_iron", "Iron Key");
        add("item.thaumaturge.arcane_key_gold", "Gold Key");
        add("message.thaumaturge.arcane_key_bound", "Key bound");
        add("message.thaumaturge.hover_disrupted", "Something disrupts your ability to fly.");
        add("message.thaumaturge.donator.title", "\u2726 Thaumaturge \u2726");
        add("message.thaumaturge.donator.thanks", "Thanks for making Thaumaturge possible, %s!");
        add(
                "message.thaumaturge.donator.cape",
                "To thank you for your contribution, we have awarded you a special cape.");
        add(
                "message.thaumaturge.donator.settings",
                "Every player on the server can see it while it is on. You can turn it off or back on at any time in Mods > Thaumaturge > Config > Client.");
        add("message.thaumaturge.donator.once", "This message is only shown once.");
        ConfigLangEn.add(this::add);
        add("message.thaumaturge.arcane_key_no_access", "You cannot bind a key to this lock");
        add("message.thaumaturge.arcane_key_wrong_lock", "This key is bound to another lock");
        add("message.thaumaturge.arcane_key_already_bound", "This key is already bound to this lock");
        add("message.thaumaturge.arcane_key_already_access", "You already have access to this lock");
        add("message.thaumaturge.arcane_key_granted_iron", "You can now open this lock");
        add("message.thaumaturge.arcane_key_granted_gold", "You can now open this lock and grant Iron Key access");
        add("message.thaumaturge.arcane_pressure_plate_mode.0", "Arcane pressure plate: everyone");
        add("message.thaumaturge.arcane_pressure_plate_mode.1", "Arcane pressure plate: owner and keys");
        add(
                "message.thaumaturge.arcane_pressure_plate_mode.2",
                "Arcane pressure plate: everyone except owner and keys");
        add("block.thaumaturge.potion_sprayer", "Potion Sprayer");
        add("block.thaumaturge.pattern_crafter", "Arcane Pattern Crafter");
        add("block.thaumaturge.inlay", "Redstone Inlay");
        add("block.thaumaturge.golem_builder", "Golem Press");
        add("block.thaumaturge.placeholder_iron_bars", "Iron Bars");
        add("block.thaumaturge.placeholder_cauldron", "Cauldron");
        add("block.thaumaturge.placeholder_anvil", "Anvil");
        add("block.thaumaturge.placeholder_table", "Stone Table");
        add("entity.thaumaturge.golem", "Thaumaturge Golem");
        add("entity.thaumaturge.golem.material", "%s Golem");
        add("entity.thaumaturge.golem_dart", "Golem Dart");
        add("message.thaumaturge.golem.follow", "I'm coming, Master!");
        add("message.thaumaturge.golem.stay", "I will stay here, Master.");
        add("tooltip.thaumaturge.golem.rank_label", "Rank");
        add("message.thaumaturge.construct.not_owned", "This does not belong to you.");
        add("gui.thaumaturge.levitator", "Range set to %s blocks. (%s vis/minute)");
        trait(
                "smart",
                "Smart",
                "This golem is nearly sentient, with superior reasoning and decision-making capabilities.");
        trait(
                "deft",
                "Deft",
                "This golem has a great deal of manual dexterity and can perform tasks requiring precision and a delicate touch. Counters and countered by Clumsy.");
        trait(
                "clumsy",
                "Clumsy",
                "This golem has almost no manual dexterity and can only perform simple tasks requiring basic interactions. Counters and countered by Deft.");
        trait("fighter", "Fighter", "The golem is capable of taking hostile action against other entities.");
        trait(
                "wheeled",
                "Wheeled",
                "The golem propels itself using wheels. This gives it greater speed, but it is unable to jump or navigate steep slopes.");
        trait("flyer", "Flyer", "The golem is capable of flight, giving it greater mobility at the cost of speed.");
        trait(
                "climber",
                "Climber",
                "Sheer cliffs do not deter this golem. It can easily scale them to get to its destination.");
        trait(
                "heavy",
                "Heavy Frame",
                "The golem is heavier than average, which reduces its speed and agility. Counters and countered by Light.");
        trait(
                "light",
                "Light Frame",
                "The golem is lighter than average, which gives it increased speed and agility. Counters and countered by Heavy.");
        trait(
                "fragile",
                "Fragile",
                "The golem is built with delicate components or weak materials that reduce its life total and armour rating. Counters and countered by Armored.");
        trait(
                "repair",
                "Improved Self Repair",
                "The golem repairs any damage suffered at more than double the normal rate.");
        trait(
                "scout",
                "Scout",
                "The golem has a greater visual range and can operate in a much wider area: 48 blocks away from its home location, instead of 32.");
        trait(
                "armored",
                "Armored",
                "The golem is reinforced with additional material which increases its armor rating. Counters and countered by Fragile.");
        trait("brutal", "Brutal", "The golem inflicts greater melee damage in combat.");
        trait("fireproof", "Fireproof", "The golem is immune to fire damage.");
        trait("breaker", "Breaker", "The golem is capable of destroying most blocks with ease.");
        trait("hauler", "Hauler", "Allows the golem to carry two stack of items instead of one.");
        trait("ranged", "Ranged", "The golem can attack targets at range. ");
        trait("blastproof", "Blast-proof", "The golem is highly resistant to explosion damage.");
        material(
                "wood",
                "Greatwood",
                "The golem is crafted from greatwood. It is light and agile, but not particularly sturdy.");
        material("iron", "Iron", "The golem is crafted from iron. It is sturdy and fireproof, but heavy.");
        material(
                "clay",
                "Clay",
                "The golem is crafted from baked clay. It is not a particularly sturdy material, but the resulting golem is fireproof and relatively light.");
        material(
                "brass",
                "Brass",
                "The golem is crafted from brass. It is not as sturdy as iron nor as resistant to fire. Normally brass is heavier than iron, but it allows for superior construction methods which results in a much lighter frame.");
        material(
                "thaumium",
                "Thaumium",
                "The golem is crafted from thaumium. It shares many characteristics with iron, though it is sturdier and more resistant to damage.");
        material(
                "void",
                "Void Metal",
                "The golem is crafted from void metal. Slightly softer than iron, this metal makes up for it by being lighter and able to repair itself.");
        head("basic", "Clockwork Head", "The default golem head. No particular strengths or weaknesses.");
        head(
                "smart",
                "Smart Head",
                "This head contains an advanced biothaumic brain, giving the golem greater capabilities and the ability to learn. ");
        head("smart_armored", "Armored Smart Head", "The smart head enhanced with additional armor and padding.");
        head("scout", "Perceptive Head", "The basic clockwork head enhanced with improved biothaumic eyes. ");
        head(
                "smart_scout",
                "Biothaumic Head",
                "Using both biothaumic eyes and brain, this head is the pinnacle of the biothaumic art. ");
        arm("basic", "Basic Arms", "The default golem arms and hands. No particular strengths or weaknesses.");
        arm("fine", "Fine Manipulators", "These arms end in delicate and dexterous hands. ");
        arm(
                "claws",
                "Claw Arms",
                "These arms end in a terrifying pair of razor sharp metal pincers. Comes with a built-in aggression module.");
        arm("breakers", "Breaker Arms", "These arms end in a pair of pneumatic, diamond tipped grinders. ");
        arm(
                "darts",
                "Dart Launchers",
                "These arms end in a pair of pneumatic dart launchers. The darts are magically created as they are needed. Comes with a built-in aggression module.");
        leg("walker", "Basic Legs", "A pair of simple legs. No particular strengths or weaknesses.");
        leg("roller", "Uni-wheel ", "A single wheel. Quite fast, but incapable of jumping or going up steep hills.");
        leg(
                "climber",
                "Climbing Legs",
                "A pair of simple legs enhanced with crampons and other devices allowing for vertical ascent.");
        leg(
                "flyer",
                "Levitation Module",
                "A modified arcane levitator granting the golem the power of flight. Reduces speed by a third.");
        addon("none", "None", "No addon installed.");
        addon("armored", "Armor Plating", "Grants the golem increased durability.");
        addon("fighter", "Aggression Module", "Allows the golem to engage in combat.");
        addon("hauler", "Carry Frame", "Allows the golem to carry two stack of items instead of one.");
        add("gui.thaumaturge.seal.setting.replant", "Replant crops");
        add("gui.thaumaturge.seal.setting.cycle", "Cycle whitelist");
        add("gui.thaumaturge.seal.setting.meta", "Use metadata");
        add("gui.thaumaturge.seal.setting.nbt", "Use component data");
        add("gui.thaumaturge.seal.setting.ore", "Use tags");
        add("gui.thaumaturge.seal.setting.mod", "Use from same mod");
        add("gui.thaumaturge.seal.setting.mob", "Target Mobs ");
        add("gui.thaumaturge.seal.setting.animal", "Target Animals");
        add("gui.thaumaturge.seal.setting.player", "Target Players");
        add("gui.thaumaturge.seal.setting.left", "Left click");
        add("gui.thaumaturge.seal.setting.empty", "Click empty air");
        add("gui.thaumaturge.seal.setting.emptyhand", "Can use empty hand");
        add("gui.thaumaturge.seal.setting.sneak", "Simulate sneaky click");
        add("gui.thaumaturge.seal.setting.single", "Single item only");
        add("gui.thaumaturge.seal.setting.provision", "Request provisioning");
        add("gui.thaumaturge.seal.setting.provision_whitelist", "Request provisioning from whitelist");
        add("gui.thaumaturge.seal.setting.priority", "Task Priority");
        add("gui.thaumaturge.seal.setting.color", "Set for %s golems");
        add("gui.thaumaturge.seal.setting.colorall", "All golems");
        add("gui.thaumaturge.seal.setting.owner", "You own this seal");
        add("gui.thaumaturge.seal.setting.lock", "Only golems owned by seal owner can perform these tasks");
        add("gui.thaumaturge.seal.setting.unlock", "All golems can perform these tasks");
        add("gui.thaumaturge.seal.setting.redon", "Redstone sensitive");
        add("gui.thaumaturge.seal.setting.redoff", "Ignores Redstone signals");
        add("gui.thaumaturge.seal.setting.exist", "Container must already contain item");
        add("gui.thaumaturge.seal.setting.leave", "Always leave at least 1 item");
        add("gui.thaumaturge.seal.setting.silk", "Use Silk Touch");
        add("gui.thaumaturge.seal", "Seal");
        add("gui.thaumaturge.logistics", "Golem Logistics");
        add("gui.thaumaturge.logistics.request", "Request");
        add("gui.thaumaturge.logistics.search", "Search");
        add("gui.thaumaturge.logistics.scroll_up", "Scroll Up");
        add("gui.thaumaturge.logistics.scroll_down", "Scroll Down");
        add("gui.thaumaturge.logistics.count_down", "Fewer");
        add("gui.thaumaturge.logistics.count_up", "More");
        add("gui.thaumaturge.seal.priority_down", "Lower Priority");
        add("gui.thaumaturge.seal.priority_up", "Raise Priority");
        add("gui.thaumaturge.seal.color_previous", "Previous Colour");
        add("gui.thaumaturge.seal.color_next", "Next Colour");
        add("gui.thaumaturge.seal.area_shrink", "Shrink Area (%s)");
        add("gui.thaumaturge.seal.area_grow", "Grow Area (%s)");
        add("gui.thaumaturge.golem_builder.previous", "Previous");
        add("gui.thaumaturge.golem_builder.next", "Next");
        add("gui.thaumaturge.seal.setting.blacklist", "Blacklist");
        add("gui.thaumaturge.seal.setting.whitelist", "Whitelist");
        add("gui.thaumaturge.seal.category.0", "Priority/Locking");
        add("gui.thaumaturge.seal.category.1", "Filter");
        add("gui.thaumaturge.seal.category.2", "Area");
        add("gui.thaumaturge.seal.category.3", "Options");
        add("gui.thaumaturge.seal.category.4", "Requirements");
        add("gui.thaumaturge.seal.category.0.desc", "Task priority, golem colour and seal locking");
        add("gui.thaumaturge.seal.category.1.desc", "Which items the seal applies to");
        add("gui.thaumaturge.seal.category.2.desc", "Size of the area the seal covers");
        add("gui.thaumaturge.seal.category.3.desc", "Behaviour options for this seal");
        add("gui.thaumaturge.seal.category.4.desc", "Traits a golem must have or must lack");
        add("gui.thaumaturge.seal.caption.x", "East / West");
        add("gui.thaumaturge.seal.caption.y", "Up / Down");
        add("gui.thaumaturge.seal.caption.z", "North / South");
        add("gui.thaumaturge.seal.caption.required", "Required");
        add("gui.thaumaturge.seal.caption.forbidden", "Forbidden");
    }

    private void langBosses() {
        add("entity.thaumaturge.cultist_leader", "Cultist Praetor");
        add("entity.thaumaturge.cultist_leader.name.custom", "Praetor %1$s the %2$s");
        add("entity.thaumaturge.cultist_portal_greater", "Greater Crimson Portal");
        add("entity.thaumaturge.eldritch_golem", "Eldritch Golem");
        add("entity.thaumaturge.eldritch_golem.name.custom", "%1$s Eldritch Construct");
        add("entity.thaumaturge.hierophant_hammer", "Hierophant's Hammer");
        add("entity.thaumaturge.eldritch_hierophant", "The Eldritch Hierophant");
        add("entity.thaumaturge.hierophant_crescent", "Eldritch Crescent");
        add("entity.thaumaturge.hierophant_sigil", "Seal of Unmaking");
        add("entity.thaumaturge.hierophant_nova", "Hollow Nova");
        add(
                "entity.thaumaturge.eldritch_hierophant.summon",
                "The stones begin to hum. Beyond the seal, something opens its eye.");
        add("entity.thaumaturge.eldritch_hierophant.awaken", "The eye burns crimson. YOUR LIGHT ENDS HERE.");
        add("entity.thaumaturge.eldritch_hierophant.defeat", "The voice breaks. At last, the halls fall silent.");
        add("death.attack.thaumaturge.eldritch_spell", "%1$s was unmade by an eldritch spell");
        add("death.attack.thaumaturge.eldritch_spell.player", "%1$s was unmade by %2$s");
        add("death.attack.thaumaturge.eldritch_spell.item", "%1$s was unmade by %2$s using %3$s");
        add("entity.thaumaturge.eldritch_warden", "Eldritch Warden");
        add("entity.thaumaturge.eldritch_warden.name.custom", "%1$s the %2$s");
        add("entity.thaumaturge.taintacle_giant", "Giant Taintacle");
        add("message.thaumaturge.boss.enraged", "%s is enraged by your powerful blows.");
        add("tooltip.thaumaturge.focus.with_aspect", "%s (%s)");
        add("tooltip.thaumaturge.focus.with_settings", "%s [%s]");
        add("tooltip.thaumaturge.focus.setting", "%s %s");
        add("tooltip.thaumaturge.list", "%s, %s");
        add("tooltip.thaumaturge.golem.rank", "%s %s");
        add("tooltip.thaumaturge.golem.rank_progress", "%s %s");
        add("tooltip.thaumaturge.golem.xp", "(%s/%s)");
        add("tooltip.thaumaturge.golem.trait", "-%s");
        add("tooltip.thaumaturge.jar_brain.xp", "%s xp");
        add("item.thaumaturge.crimson_praetor_helm", "Crimson Praetor Helm");
        add("item.thaumaturge.crimson_praetor_chest", "Crimson Praetor Cuirass");
        add("item.thaumaturge.crimson_praetor_legs", "Crimson Praetor Greaves");
    }

    private void langConstructs() {
        add("block.thaumaturge.activator_rail", "Arcane Activator Rail");
        add("gui.thaumaturge.scan.scanning", "Scanning");
        add("tooltip.thaumaturge.thaumometer.inventory_scan", "Hold on the cursor and hover an item to scan it");
        add("item.thaumaturge.turret_basic", "Automated Crossbow");
        add("item.thaumaturge.turret_advanced", "Advanced Automated Crossbow");
        add("block.thaumaturge.arcane_bore", "Arcane Bore");
        add("item.thaumaturge.grapple_gun", "Arcane Grappler");
        add("item.thaumaturge.grapple_gun_tip", "Grappler Head");
        add("item.thaumaturge.grapple_gun_spool", "Grappler Spool");
        add("entity.thaumaturge.turret_crossbow", "Automated Crossbow");
        add("entity.thaumaturge.turret_crossbow_advanced", "Advanced Automated Crossbow");
        add("entity.thaumaturge.arcane_bore", "Arcane Bore");
        add("entity.thaumaturge.grapple", "Grappler");
        add("gui.thaumaturge.turret.target.1", "Target Animals");
        add("gui.thaumaturge.turret.target.2", "Target Mobs");
        add("gui.thaumaturge.turret.target.3", "Target Players");
        add("gui.thaumaturge.turret.target.4", "Target Friendly");
        add("gui.thaumaturge.bore.width", "Width: %s");
        add("gui.thaumaturge.bore.depth", "Depth: %s");
        add("gui.thaumaturge.bore.speed", "Speed: +%s");
        add("gui.thaumaturge.bore.properties", "Other properties:");
        add("gui.thaumaturge.bore.refining", "Refining %s");
        add("gui.thaumaturge.bore.fortune", "Fortune %s");
        add("gui.thaumaturge.bore.silktouch", "Silk Touch");
    }

    private void langDecorSweep() {
        add("block.thaumaturge.slab_greatwood", "Greatwood Slab");
        add("block.thaumaturge.slab_silverwood", "Silverwood Slab");
        add("block.thaumaturge.slab_arcane_stone", "Arcane Stone Slab");
        add("block.thaumaturge.slab_arcane_brick", "Arcane Brick Slab");
        add("block.thaumaturge.slab_ancient", "Ancient Stone Slab");
        add("block.thaumaturge.slab_eldritch", "Eldritch Stone Tile Slab");
        add("block.thaumaturge.stairs_greatwood", "Greatwood Stairs");
        add("block.thaumaturge.stairs_silverwood", "Silverwood Stairs");
        add("block.thaumaturge.arcane_grindstone", "Arcane Grindstone");
        add("gui.thaumaturge.arcane_grindstone.title", "Strip Infusions");
        add("block.thaumaturge.door_greatwood", "Greatwood Door");
        add("block.thaumaturge.trapdoor_greatwood", "Greatwood Trapdoor");
        add("block.thaumaturge.fence_greatwood", "Greatwood Fence");
        add("block.thaumaturge.fence_gate_greatwood", "Greatwood Fence Gate");
        add("block.thaumaturge.button_greatwood", "Greatwood Button");
        add("block.thaumaturge.pressure_plate_greatwood", "Greatwood Pressure Plate");
        add("block.thaumaturge.door_silverwood", "Silverwood Door");
        add("block.thaumaturge.trapdoor_silverwood", "Silverwood Trapdoor");
        add("block.thaumaturge.fence_silverwood", "Silverwood Fence");
        add("block.thaumaturge.fence_gate_silverwood", "Silverwood Fence Gate");
        add("block.thaumaturge.button_silverwood", "Silverwood Button");
        add("block.thaumaturge.pressure_plate_silverwood", "Silverwood Pressure Plate");
        add("block.thaumaturge.table_wood", "Wood Table");
        add("block.thaumaturge.table_stone", "Stone Table");
        add("block.thaumaturge.paving_stone_travel", "Paving Stone of Travel");
        add("block.thaumaturge.paving_stone_barrier", "Barrier Stone");
        add("block.thaumaturge.barrier", "Barrier");
        add("block.thaumaturge.amber_brick", "Amber Bricks");
        add("block.thaumaturge.flesh_block", "Block of Flesh");
        add("block.thaumaturge.effect_shock", "Static Field");
    }

    private void langOuterLands() {
        add("block.thaumaturge.obsidian_tile", "Obsidian Tile");
        add("block.thaumaturge.obsidian_totem", "Obsidian Totem");
        add("block.thaumaturge.obsidian_totem_charged", "Charged Obsidian Totem");
        add("block.thaumaturge.eldritch_stone", "Eldritch Stone");
        add("block.thaumaturge.eldritch_stone_inert", "Inert Eldritch Stone");
        add("block.thaumaturge.eldritch_rock", "Eldritch Rock");
        add("block.thaumaturge.eldritch_crust", "Eldritch Crust");
        add("block.thaumaturge.eldritch_crust_glowing", "Glowing Eldritch Crust");
        add("block.thaumaturge.stairs_eldritch", "Eldritch Stone Stairs");
        add("block.thaumaturge.eldritch_door", "Glowing Eldritch Stone");
        add("block.thaumaturge.eldritch_pedestal", "Eldritch Pedestal");
        add("block.thaumaturge.eldritch_stone_crystal", "Crystallized Eldritch Stone");
        add("block.thaumaturge.eldritch_nothing", "Nothingness");
        add("block.thaumaturge.eldritch_nothing_dormant", "Nothingness");
        add("block.thaumaturge.eldritch_lock", "Eldritch Lock");
        add("block.thaumaturge.eldritch_crab_spawner", "Crusted Opening");
        add("block.thaumaturge.eldritch_trap", "Eldritch Stone");
        add("block.thaumaturge.eldritch_altar", "Eldritch Altar");
        add("block.thaumaturge.eldritch_obelisk", "Eldritch Obelisk");
        add("block.thaumaturge.eldritch_pillar", "Eldritch Pillar");
        add("block.thaumaturge.eldritch_capstone", "Eldritch Capstone");
        add("block.thaumaturge.eldritch_portal", "Eldritch Portal");
        add("item.thaumaturge.eldritch_eye", "Eldritch Eye");
        add("item.thaumaturge.runed_tablet", "Runed Tablet");
        add(
                "gui.thaumaturge.altar.not_enough_vis",
                "The local aura is too weak to tear open the veil. It needs at least 100 vis.");
    }

    private void langEldritch() {

        add("entity.thaumaturge.pech", "Pech Forager");
        add("entity.thaumaturge.pech.mage", "Pech Mage");
        add("entity.thaumaturge.pech.stalker", "Pech Stalker");
        add("entity.thaumaturge.eldritch_crab", "Eldritch Crab");
        add("entity.thaumaturge.inhabited_zombie", "Shambling Husk");
        add("entity.thaumaturge.eldritch_guardian", "Eldritch Guardian");
        add("entity.thaumaturge.cultist_knight", "Crimson Knight");
        add("entity.thaumaturge.cultist_cleric", "Crimson Cleric");
        add("entity.thaumaturge.cultist_ranger", "Crimson Ranger");
        add("entity.thaumaturge.cultist_ranger_captain", "Crimson Ranger Captain");
        add("entity.thaumaturge.cultist_portal_lesser", "Lesser Crimson Portal");
        add("entity.thaumaturge.eldritch_orb", "Eldritch Orb");
        add("entity.thaumaturge.golem_orb", "Arcane Orb");
        add("item.thaumaturge.pech_spawn_egg", "Pech Spawn Egg");
        add("item.thaumaturge.eldritch_crab_spawn_egg", "Eldritch Crab Spawn Egg");
        add("item.thaumaturge.inhabited_zombie_spawn_egg", "Shambling Husk Spawn Egg");
        add("item.thaumaturge.eldritch_guardian_spawn_egg", "Eldritch Guardian Spawn Egg");
        add("item.thaumaturge.cultist_knight_spawn_egg", "Crimson Knight Spawn Egg");
        add("item.thaumaturge.cultist_cleric_spawn_egg", "Crimson Cleric Spawn Egg");
        add("item.thaumaturge.cultist_ranger_spawn_egg", "Crimson Ranger Spawn Egg");
        add("item.thaumaturge.cultist_ranger_captain_spawn_egg", "Crimson Ranger Captain Spawn Egg");
        add("item.thaumaturge.cultist_portal_lesser_spawn_egg", "Lesser Crimson Portal Spawn Egg");
        add("item.thaumaturge.cultist_leader_spawn_egg", "Cultist Leader Spawn Egg");
        add("item.thaumaturge.cultist_portal_greater_spawn_egg", "Greater Crimson Portal Spawn Egg");
        add("item.thaumaturge.eldritch_warden_spawn_egg", "Eldritch Warden Spawn Egg");
        add("item.thaumaturge.eldritch_golem_spawn_egg", "Eldritch Golem Spawn Egg");
        add("item.thaumaturge.taintacle_giant_spawn_egg", "Giant Taintacle Spawn Egg");
        add("item.thaumaturge.pech_wand", "Pech Wand");
        add("item.thaumaturge.crimson_blade", "Crimson Blade");
        add("item.thaumaturge.crimson_boots", "Crimson Cult Boots");
        add("item.thaumaturge.crimson_robe_helm", "Crimson Cult Hood");
        add("item.thaumaturge.crimson_robe_chest", "Crimson Cult Robe");
        add("item.thaumaturge.crimson_robe_legs", "Crimson Cult Leggings");
        add("item.thaumaturge.crimson_plate_helm", "Crimson Cult Helm");
        add("item.thaumaturge.crimson_plate_chest", "Crimson Cult Chestplate");
        add("item.thaumaturge.crimson_plate_legs", "Crimson Cult Greaves");
        add("item.thaumaturge.crimson_ranger_helm", "Crimson Ranger Helm");
        add("item.thaumaturge.crimson_ranger_chest", "Crimson Ranger Chestplate");
        add("item.thaumaturge.crimson_ranger_legs", "Crimson Ranger Leggings");
        add("item.thaumaturge.crimson_captain_helm", "Crimson Captain Helm");
        add("item.thaumaturge.crimson_captain_chest", "Crimson Captain Chestplate");
        add("filled_map.thaumaturge.cult", "Crimson Cult Map");
        add("tooltip.thaumaturge.crimson_blade.greater_sapping", "Greater Sapping");
        add("tooltip.thaumaturge.curio.read", "What knowledge does this hold?");
        add("message.thaumaturge.pech_wand.unfathomable", "You cannot fathom the workings of this yet.");
        add("message.thaumaturge.discovery.pech_wand", "Hmmm, curious. I should investigate this further.");
        add("item.thaumaturge.loot_bag_common", "Common Treasure");
        add("item.thaumaturge.loot_bag_uncommon", "Uncommon Treasure");
        add("item.thaumaturge.loot_bag_rare", "Rare Treasure");
        add("tooltip.thaumaturge.loot_bag.use", "Click to open, or keep to trade.");
        add("champion.thaumaturge.name", "%1$s %2$s");
        add("mob_trait.thaumaturge.bold", "Bold");
        add("mob_trait.thaumaturge.spine", "Spined");
        add("mob_trait.thaumaturge.armor", "Armored");
        add("mob_trait.thaumaturge.mighty", "Mighty");
        add("mob_trait.thaumaturge.grim", "Grim");
        add("mob_trait.thaumaturge.warded", "Warded");
        add("mob_trait.thaumaturge.warp", "Warped");
        add("mob_trait.thaumaturge.undying", "Undying");
        add("mob_trait.thaumaturge.fiery", "Fiery");
        add("mob_trait.thaumaturge.sickly", "Sickly");
        add("mob_trait.thaumaturge.venomous", "Venomous");
        add("mob_trait.thaumaturge.vampiric", "Vampiric");
        add("mob_trait.thaumaturge.infested", "Infested");
        add("mob_trait.thaumaturge.tainted", "Tainted");
        add("mob_trait.thaumaturge.taint_grazing", "Taint Grazing");
        add("mob_trait.thaumaturge.taint_blast", "Taint Blast");
        add("mob_trait.thaumaturge.taint_brood", "Taint Brood");
        add("mob_trait.thaumaturge.leaping", "Leaping");
        add("mob_trait.thaumaturge.taint_shearing", "Taint Shearing");
        add("mob_trait.thaumaturge.flux_milk", "Flux Milk");
        add("mob_trait.thaumaturge.taint_laying", "Taint Laying");
        add("mob_trait.thaumaturge.swarm_burst", "Swarm Burst");
        add("mob_trait.thaumaturge.warping_strike", "Warping Strike");
        add("mob_trait.thaumaturge.taint_arrows", "Taint Arrows");
        add("mob_trait.thaumaturge.taint_brewing", "Taint Brewing");
        add("mob_trait.thaumaturge.lifting_strike", "Lifting Strike");
        add("mob_trait.thaumaturge.taintacle_lure", "Taintacle Lure");
        add("block.thaumaturge.loot_crate_common", "Common Crate");
        add("block.thaumaturge.loot_crate_uncommon", "Uncommon Crate");
        add("block.thaumaturge.loot_crate_rare", "Rare Crate");
        add("block.thaumaturge.loot_urn_common", "Common Urn");
        add("block.thaumaturge.loot_urn_uncommon", "Uncommon Urn");
        add("block.thaumaturge.loot_urn_rare", "Rare Urn");
    }

    private void trait(String key, String name, String text) {
        ResourceLocation id = TTIds.rl(key);
        add(GolemTrait.nameKey(id), name);
        add(GolemTrait.descriptionKey(id), text);
    }

    private void material(String key, String name, String text) {
        ResourceLocation id = TTIds.rl(key);
        add(GolemMaterial.nameKey(id), name);
        add(GolemMaterial.descriptionKey(id), text);
    }

    private void partLang(String kind, String key, String name, String text) {
        ResourceLocation id = TTIds.rl(key);
        add(GolemPart.nameKey(kind, id), name);
        add(GolemPart.descriptionKey(kind, id), text);
    }

    private void head(String key, String name, String text) {
        partLang("head", key, name, text);
    }

    private void arm(String key, String name, String text) {
        partLang("arm", key, name, text);
    }

    private void leg(String key, String name, String text) {
        partLang("leg", key, name, text);
    }

    private void addon(String key, String name, String text) {
        partLang("addon", key, name, text);
    }

    private void addJade() {
        add("config.jade.plugin_thaumaturge.node", "Aura Node Info");
        add("config.jade.plugin_thaumaturge.essentia", "Essentia Contents");
        add("config.jade.plugin_thaumaturge.machine", "Machine Progress");
        add("config.jade.plugin_thaumaturge.golem", "Golem Info");
        add("config.jade.plugin_thaumaturge.machine_icon", "Multiblock Preview Icon");
        addJadeMode("nodes", "Aura Nodes");
        addJadeMode("golems", "Golems");
        addJadeMode("vis_relays", "Vis Relays");
        addJadeMode("node_transducers", "Node Transducers");
        addJadeMode("smelters", "Essentia Smelters");
        addJadeMode("advanced_alchemical_furnaces", "Advanced Alchemical Furnaces");
        addJadeMode("jars", "Essentia Jars and Tanks");
        addJadeMode("brain_jars", "Brains in Jars");
        addJadeMode("alembics", "Alembics");
        addJadeMode("crucibles", "Crucibles");
        addJadeMode("tubes", "Essentia Tubes");
        addJadeMode("valves", "Tube Valves");
        addJadeMode("restricted_tubes", "Restricted Tubes");
        addJadeMode("filter_tubes", "Filtered Tubes");
        addJadeMode("one_way_tubes", "One-way Tubes");
        addJadeMode("buffers", "Essentia Buffers");
        addJadeMode("thaumatoriums", "Thaumatoriums");
        addJadeMode("centrifuges", "Essentia Centrifuges");
        addJadeMode("crystalizers", "Essentia Crystallizers");
        addJadeMode("reservoirs", "Essentia Reservoirs");
        addJadeMode("flux_scrubbers", "Flux Scrubbers");
        addJadeMode("golem_builders", "Golem Builders");
        addJadeMode("void_siphons", "Void Siphons");
        addJadeMode("deconstruction_tables", "Deconstruction Tables");
        addJadeMode("spas", "Arcane Spas");
        addJadeMode("potion_sprayers", "Potion Sprayers");
        addJadeMode("everfull_urns", "Everfull Urns");
        addJadeMode("infernal_furnaces", "Infernal Furnaces");
        addJadeMode("focal_manipulators", "Focal Manipulators");
        addJadeMode("mirrors", "Magic Mirrors");
        addJadeMode("essentia_mirrors", "Essentia Mirrors");
        add("config.jade.thaumaturge", "Thaumaturge");
        add("config.jade.plugin_thaumaturge.display", "Thaumaturge Overlay Information");
        add("jade.thaumaturge.essentia.none", "Essentia: None");
        add("jade.thaumaturge.essentia.empty_capacity", "Essentia: Empty (0 / %s)");
        add("jade.thaumaturge.essentia.amount", "Essentia stored: %s / %s");
        add("jade.thaumaturge.tube.valve.open", "Valve: Open");
        add("jade.thaumaturge.tube.valve.closed", "Valve: Closed");
        add("jade.thaumaturge.tube.direction", "Flow direction: %s");
        add("jade.thaumaturge.tube.restricted", "Restricted suction");
        add("jade.thaumaturge.tube.suction", "Suction: %s (%s)");
        add("jade.thaumaturge.tube.any_aspect", "Any essentia");
        add("jade.thaumaturge.tube.closed_sides", "Closed sides: %s");
        add("jade.thaumaturge.tube.choked", "Choke: %s (%s)");
        add("jade.thaumaturge.tube.choke.reduced", "Reduced");
        add("jade.thaumaturge.tube.choke.blocked", "Blocked");
        add("jade.thaumaturge.crucible.state.cold", "Crucible: Cold");
        add("jade.thaumaturge.crucible.state.heating", "Crucible: Heating");
        add("jade.thaumaturge.crucible.state.boiling", "Crucible: Boiling");
        add("jade.thaumaturge.direction.down", "Down");
        add("jade.thaumaturge.direction.up", "Up");
        add("jade.thaumaturge.direction.north", "North");
        add("jade.thaumaturge.direction.south", "South");
        add("jade.thaumaturge.direction.west", "West");
        add("jade.thaumaturge.direction.east", "East");
        add("jade.thaumaturge.thaumatorium.recipes", "Recipes: %s / %s");
        add("jade.thaumaturge.centrifuge.state", "Centrifuge: %s");
        add("jade.thaumaturge.state.idle", "Idle");
        add("jade.thaumaturge.state.processing", "Processing");
        add("jade.thaumaturge.machine.output", "Output items: %s");
        add("jade.thaumaturge.machine.fluid", "Fluid: %s / %s mB");
        add("jade.thaumaturge.machine.stored_items", "Stored items: %s");
        add("jade.thaumaturge.deconstruction.result", "Pending aspect: %s");
        add("jade.thaumaturge.spa.mix", "Mode: Mix bath salts");
        add("jade.thaumaturge.spa.water", "Mode: Dispense fluid");
        add("jade.thaumaturge.spa.fluid", "Fluid: %s");
        add("jade.thaumaturge.potion_sprayer.doses", "Stored doses: %s / %s");
        add("jade.thaumaturge.potion_sprayer.potion", "Potion: %s");
        add("jade.thaumaturge.focal.vis", "Vis remaining: %s");
        add("jade.thaumaturge.focal.focus", "Focus: %s");
        add("jade.thaumaturge.focal.focus_inserted", "Focus inserted");
        add("jade.thaumaturge.focal.no_focus", "No focus inserted");
        add("jade.thaumaturge.mirror.linked", "Link established");
        add("jade.thaumaturge.mirror.unlinked", "Not linked");
        add("jade.thaumaturge.mirror.destination", "Destination: %s at %s, %s, %s");
        add("jade.thaumaturge.mirror.instability", "Instability: %s");
        add("jade.thaumaturge.relay.linked", "Linked");
        add("jade.thaumaturge.golem.xp", "Experience: %s / %s");
        add("jade.thaumaturge.brain_jar.experience", "Experience: %s / %s");
        add("jade.thaumaturge.aspect_amount", "%s x%s");
        add("jade.thaumaturge.aspect_separator", ", ");
        add("jade.thaumaturge.node.type.normal", "Aura Node");
        add("jade.thaumaturge.node.type.unstable", "Unstable Node");
        add("jade.thaumaturge.node.type.dark", "Sinister Node");
        add("jade.thaumaturge.node.type.tainted", "Tainted Node");
        add("jade.thaumaturge.node.type.pure", "Pure Node");
        add("jade.thaumaturge.node.type.hungry", "Hungry Node");
        add("jade.thaumaturge.node.modifier.bright", "Bright");
        add("jade.thaumaturge.node.modifier.pale", "Pale");
        add("jade.thaumaturge.node.modifier.fading", "Fading");
        add("jade.thaumaturge.node.modified", "%s %s");
        add("jade.thaumaturge.node.aspects", "Aspects: %s");
        add("jade.thaumaturge.node.energized", "Energized");
        add("jade.thaumaturge.node.feeds_aura", "Condensing raw vis from the local aura");
        add("jade.thaumaturge.node.feeds_flux", "Devouring flux from the local aura");
        add("jade.thaumaturge.node.reverts_to", "Reverts to: %s");
        add("jade.thaumaturge.essentia.empty", "Essentia: Empty");
        add("jade.thaumaturge.essentia.fill", "%s: %s / %s");
        add("jade.thaumaturge.essentia.contents", "Essentia: %s");
        add("jade.thaumaturge.essentia.filter", "Filtering: %s");
        add("jade.thaumaturge.essentia.unfiltered", "No filter set");
        add("jade.thaumaturge.machine.progress", "Progress: %s%%");
        add("jade.thaumaturge.advanced_furnace.status.unformed", "Incomplete multiblock");
        add("jade.thaumaturge.advanced_furnace.status.ready", "Ready");
        add("jade.thaumaturge.advanced_furnace.status.processing", "Processing");
        add("jade.thaumaturge.advanced_furnace.status.waiting_vis", "Waiting for vis");
        add("jade.thaumaturge.advanced_furnace.status.storage_full", "Essentia storage full");
        add("jade.thaumaturge.advanced_furnace.input", "Input: %s");
        add("jade.thaumaturge.advanced_furnace.input_cost", "Input cost: %s %s, %s %s, %s %s");
        add("jade.thaumaturge.advanced_furnace.ignis", "%s: %s / %s");
        add("jade.thaumaturge.advanced_furnace.perditio", "%s: %s / %s");
        add("jade.thaumaturge.advanced_furnace.aqua", "%s: %s / %s");
        add("jade.thaumaturge.machine.heat", "Heat: %s%%");
        add("jade.thaumaturge.transducer.status.0", "No node below");
        add("jade.thaumaturge.transducer.status.1", "Transducing");
        add("jade.thaumaturge.transducer.status.2", "Node energized");
        add("jade.thaumaturge.transducer.charge", "Charge: %s%%");
        add("jade.thaumaturge.flux_scrubber.charges", "Charges: %s");
        add("jade.thaumaturge.flux_scrubber.power", "Power: %s%%");
        add("jade.thaumaturge.relay.linked_node", "Linked to energized node");
        add("jade.thaumaturge.relay.linked_source", "Linked to %s");
        add("jade.thaumaturge.relay.linked_relay", "Linked through %s relays");
        add("jade.thaumaturge.relay.unlinked", "No energized node in range");
        add("jade.thaumaturge.golem.rank", "Rank %s");
    }

    private void addJadeMode(String path, String label) {
        String key = "config.jade.plugin_thaumaturge.display." + path;
        add(key, label);
        add(key + "_goggles", "Goggles");
    }
}

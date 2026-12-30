package com.leclowndu93150.thaumaturge.config;

import com.leclowndu93150.thaumaturge.config.labyrinth.LabyrinthConfig;
import com.leclowndu93150.thaumaturge.content.device.levitator.LevitatorReach;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.ModConfigSpec;

public final class ThaumaturgeServerConfig {
    public static final ModConfigSpec SPEC;

    public static final ModConfigSpec.BooleanValue INFERNAL_FURNACE_TURN_TO_BLAZE;
    public static final ModConfigSpec.BooleanValue CULTIST_FIREBALLS_IGNITE_BLOCKS;
    public static final ModConfigSpec.BooleanValue APRIL_FOOLS;
    public static final ModConfigSpec.IntValue SPELL_MAX_ENTITIES_PER_TICK;
    public static final ModConfigSpec.IntValue SPELL_MAX_BLOCKS_PER_TICK;
    public static final ModConfigSpec.IntValue SPELL_MAX_NODES_PER_RUN;
    public static final ModConfigSpec.IntValue SPELL_MAX_DELAYED_PER_LEVEL;
    public static final ModConfigSpec.BooleanValue INSTANT_SCANNING;
    public static final ModConfigSpec.ConfigValue<List<? extends String>> IGNORED_ASPECT_RECIPE_TYPES;
    public static final ModConfigSpec.BooleanValue LEVITATOR_PUSHES_ATTACHED;
    public static final LabyrinthConfig LABYRINTH;

    private static final Map<LevitatorReach, ModConfigSpec.DoubleValue> LEVITATOR_LIFT;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
        builder.push("infernal_furnace");
        INFERNAL_FURNACE_TURN_TO_BLAZE = builder.comment(
                        "Setting this to true will make the lava of the infernal furnace turn into a blaze when it is broken.")
                .define("lavaTurnIntoBlaze", true);
        builder.pop();
        builder.push("cultists");
        CULTIST_FIREBALLS_IGNITE_BLOCKS = builder.comment(
                        "Whether cultist fireballs set blocks on fire. Disabling this still allows them to damage and ignite living targets.")
                .define("fireballsIgniteBlocks", true);
        builder.pop();
        builder.push("spells");
        SPELL_MAX_ENTITIES_PER_TICK = builder.comment(
                        "How many entities one cast may affect per tick, counting everything it spawned.")
                .defineInRange("maxEntitiesPerTick", 48, 1, 1024);
        SPELL_MAX_BLOCKS_PER_TICK = builder.comment(
                        "How many blocks one cast may affect per tick, counting everything it spawned.")
                .defineInRange("maxBlocksPerTick", 96, 1, 4096);
        SPELL_MAX_NODES_PER_RUN = builder.comment(
                        "How many spell nodes one cast step may run before the rest is dropped.")
                .defineInRange("maxNodesPerRun", 256, 16, 4096);
        SPELL_MAX_DELAYED_PER_LEVEL = builder.comment("How many delayed spell continuations a level holds at once.")
                .defineInRange("maxDelayedPerLevel", 256, 16, 4096);
        builder.pop();
        builder.push("scanning");
        INSTANT_SCANNING = builder.comment(
                        "Whether the Thaumometer scans at once, in the world and in inventories, instead of after a short delay.")
                .define("instantScanning", false);
        builder.pop();
        builder.push("aspects");
        IGNORED_ASPECT_RECIPE_TYPES = builder.comment(
                        "Recipe types that are never used to work out the aspects of an item, for example \"minecraft:stonecutting\". Recipe serializers such as \"minecraft:crafting_shaped\" work too.",
                        "Takes effect after /reload or a restart.")
                .defineListAllowEmpty(
                        "ignoredRecipeTypes",
                        List.of(),
                        () -> "minecraft:stonecutting",
                        value -> value instanceof String id && ResourceLocation.tryParse(id) != null);
        builder.pop();
        builder.push("levitator");
        LEVITATOR_PUSHES_ATTACHED = builder.comment(
                        "Whether an Arcane Levitator on a Sable contraption can push other contraptions attached to its own.")
                .define("pushesAttachedContraptions", true);
        LEVITATOR_LIFT = new EnumMap<>(LevitatorReach.class);
        for (LevitatorReach reach : LevitatorReach.values()) {
            LEVITATOR_LIFT.put(
                    reach,
                    builder.comment(
                                    "How many blocks of weight an Arcane Levitator can hold up on a Sable contraption with a range of "
                                            + reach.blocks() + " blocks.")
                            .defineInRange("lift" + reach.blocks(), reach.defaultLift(), 0.0, 100000.0));
        }
        builder.pop();
        builder.push("seasonal");
        APRIL_FOOLS = builder.comment(
                        "Whether idle cultists occasionally relieve themselves of a harmless illusory mind spider on April 1st.")
                .define("aprilFools", true);
        builder.pop();
        LABYRINTH = new LabyrinthConfig(builder);
        SPEC = builder.build();
    }

    private ThaumaturgeServerConfig() {}

    public static boolean instantScanning() {
        return SPEC.isLoaded() && INSTANT_SCANNING.get();
    }

    public static List<? extends String> ignoredAspectRecipeTypes() {
        return SPEC.isLoaded() ? IGNORED_ASPECT_RECIPE_TYPES.get() : List.of();
    }

    public static double levitatorLift(LevitatorReach reach) {
        return LEVITATOR_LIFT.get(reach).get();
    }
}

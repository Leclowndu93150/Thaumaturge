package com.leclowndu93150.thaumaturge.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class ThaumaturgeCommonConfig {
    public static final ModConfigSpec SPEC;

    public static final ModConfigSpec.BooleanValue WUSS_MODE;
    public static final ModConfigSpec.BooleanValue GENERATE_MAGICAL_FOREST;
    public static final ModConfigSpec.BooleanValue GENERATE_MAGICAL_FOREST_CAVES;
    public static final ModConfigSpec.BooleanValue GENERATE_TAINTED_LANDS;
    public static final ModConfigSpec.DoubleValue TAINT_SPREAD_RATE;
    public static final ModConfigSpec.IntValue TAINT_SPREAD_AREA;
    public static final ModConfigSpec.IntValue TAINT_FEED_RADIUS;
    public static final ModConfigSpec.DoubleValue TAINT_FEED_RATE;
    public static final ModConfigSpec.DoubleValue TAINT_RESERVE_CAP;
    public static final ModConfigSpec.DoubleValue TAINT_GROWTH_COST;
    public static final ModConfigSpec.DoubleValue TAINT_CHILD_SEED_COST;
    public static final ModConfigSpec.IntValue TAINT_STARVE_TICKS;
    public static final ModConfigSpec.DoubleValue TAINTED_LANDS_STARTING_FLUX;
    public static final ModConfigSpec.BooleanValue TAINT_FROM_FLUX;
    public static final ModConfigSpec.BooleanValue PHYSICAL_FLUX_AURA_FLOOR;
    public static final ModConfigSpec.BooleanValue PHYSICAL_FLUX_TAINT_OUTBREAKS;
    public static final ModConfigSpec.BooleanValue FLUX_PRESSURE_EVENTS;
    public static final ModConfigSpec.DoubleValue ENERGIZED_NODE_VIS_PER_POINT;
    public static final ModConfigSpec.IntValue CRIMSON_PORTAL_RARITY;
    public static final ModConfigSpec.DoubleValue CRIMSON_PATROL_CHANCE;
    public static final ModConfigSpec.DoubleValue WILD_NODE_CHANCE;
    public static final ModConfigSpec.DoubleValue MAGICAL_NODE_CHANCE;
    public static final ModConfigSpec.DoubleValue EERIE_NODE_CHANCE;
    public static final ModConfigSpec.DoubleValue NETHER_NODE_CHANCE;
    public static final ModConfigSpec.DoubleValue DARK_NODE_CHANCE;
    public static final ModConfigSpec.DoubleValue UNSTABLE_NODE_CHANCE;
    public static final ModConfigSpec.DoubleValue PURE_NODE_CHANCE;
    public static final ModConfigSpec.DoubleValue TAINTED_NODE_CHANCE;
    public static final ModConfigSpec.DoubleValue HUNGRY_NODE_CHANCE;
    public static final ModConfigSpec.BooleanValue HUNGRY_NODE_EATS_BLOCKS;
    public static final ModConfigSpec.BooleanValue HUNGRY_NODE_EATS_ENTITIES;
    public static final ModConfigSpec.BooleanValue HUNGRY_NODE_PULLS_PLAYERS;
    public static final ModConfigSpec.BooleanValue HUNGRY_NODE_DAMAGES_PLAYERS;
    public static final ModConfigSpec.IntValue HUNGRY_NODE_BLOCK_EAT_RANGE;
    public static final ModConfigSpec.BooleanValue SCALE_HUNGRY_NODE_RANGE_BY_MODIFIER;
    public static final ModConfigSpec.IntValue HUNGRY_NODE_MINIMUM_BLOCK_EAT_RANGE;
    public static final ModConfigSpec.IntValue HUNGRY_NODE_MAXIMUM_BLOCK_EAT_RANGE;
    public static final ModConfigSpec.DoubleValue HUNGRY_NODE_BLOCK_HARDNESS;
    public static final ModConfigSpec.IntValue HUNGRY_NODE_BLOCK_EAT_INTERVAL;
    public static final ModConfigSpec.IntValue SHIELD_RECHARGE;
    public static final ModConfigSpec.IntValue SHIELD_WAIT;
    public static final ModConfigSpec.DoubleValue SHIELD_COST;
    public static final ModConfigSpec.BooleanValue ALLOW_CHAMPION_MOBS;
    public static final ModConfigSpec.BooleanValue NO_SLEEP;
    public static final ModConfigSpec.BooleanValue ALLOW_WARDING_BLOCK_ENTITIES;
    public static final ModConfigSpec.BooleanValue NO_STRESS;
    public static final ModConfigSpec.BooleanValue SHOW_GOLEM_EMOTES;
    public static final ModConfigSpec.IntValue FLUX_SCRUBBER_CHARGES_PER_ROLL;
    public static final ModConfigSpec.DoubleValue FLUX_SCRUBBER_ESSENTIA_CHANCE;
    public static final ModConfigSpec.IntValue FLUX_SCRUBBER_ESSENTIA_PER_ROLL;
    public static final ModConfigSpec.IntValue FLUX_SCRUBBER_ESSENTIA_CAPACITY;

    private static final double PERCENT_MAX = 100.0;
    private static final double TYPE_CHANCE_THIRD = 5.0 / 3.0;
    private static final double NODE_SPAWN_DEFAULT = 100.0 / 36.0;
    private static final int TICKS_MAX = 12000;
    private static final int EAT_RANGE_MIN = 1;
    private static final int EAT_RANGE_MAX = 64;

    private static ModConfigSpec.BooleanValue flag(ModConfigSpec.Builder b, String key, boolean initial, String... text) {
        return b.comment(text).define(key, initial);
    }

    private static ModConfigSpec.IntValue whole(ModConfigSpec.Builder b, String key, int initial, int low, int high, String... text) {
        return b.comment(text).defineInRange(key, initial, low, high);
    }

    private static ModConfigSpec.DoubleValue decimal(ModConfigSpec.Builder b, String key, double initial, double low, double high, String... text) {
        return b.comment(text).defineInRange(key, initial, low, high);
    }

    private static ModConfigSpec.DoubleValue percent(ModConfigSpec.Builder b, String key, double initial, String... text) {
        return decimal(b, key, initial, 0.0, PERCENT_MAX, text);
    }

    private static ModConfigSpec.IntValue eatRange(ModConfigSpec.Builder b, String key, int initial, String... text) {
        return whole(b, key, initial, EAT_RANGE_MIN, EAT_RANGE_MAX, text);
    }

    static {
        ModConfigSpec.Builder spec = new ModConfigSpec.Builder();
        spec.push("world");
        WUSS_MODE = flag(spec, "wussMode", false, "Setting this to true disables Warp, Taint spread and similar mechanics. You wuss.");
        GENERATE_MAGICAL_FOREST = flag(spec, "generateMagicalForest", true, "Generate Magical Forest biomes. Takes effect when world data is loaded; existing chunks are unchanged.");
        GENERATE_MAGICAL_FOREST_CAVES = flag(spec, "generateMagicalForestCaves", true,
                "Generate Magical Forest Caves biomes. Takes effect when world data is loaded; existing chunks are unchanged.");
        GENERATE_TAINTED_LANDS = flag(spec, "generateTaintedLands", true,
                "Generate natural Tainted Lands biomes. Does not disable taint spread. Takes effect when world data is loaded; existing chunks are unchanged.");
        TAINT_SPREAD_RATE = percent(spec, "taintSpreadRate", PERCENT_MAX, "The % chance of taint fibres spreading on a block tick. Setting this to 0 will effectively stop taint fibre spread.");
        TAINT_SPREAD_AREA = whole(spec, "taintSpreadArea", 32, 1, 128,
                "The range in blocks that a taint origin (a taint seed or a tainted node) claims. Taint outside the range of every living origin decays, except inside naturally generated Tainted Lands.");
        TAINT_FEED_RADIUS = whole(spec, "taintFeedRadius", 2, 0, 8, "How many chunks around itself a taint origin can eat flux from.");
        TAINT_FEED_RATE = decimal(spec, "taintFeedRate", 5.0, 0.0, 1000.0, "Flux a taint origin eats from the aura each second.");
        TAINT_RESERVE_CAP = decimal(spec, "taintReserveCap", 100.0, 1.0, 100000.0, "Most flux a taint origin can store for growth.");
        TAINT_GROWTH_COST = decimal(spec, "taintGrowthCost", 1.0, 0.0, 1000.0,
                "Stored flux a taint origin spends for each block of taint it grows. A chunk polluted up to its base aura pays for roughly one chunk of taint at the default.");
        TAINT_CHILD_SEED_COST = decimal(spec, "taintChildSeedCost", 25.0, 0.0, 100000.0, "Stored flux a well fed taint origin spends to sprout a new taint seed at the edge of its range.");
        TAINT_STARVE_TICKS = whole(spec, "taintStarveTicks", 12000, 20, 1000000,
                "Ticks a taint seed survives with nothing to eat before it withers away. A tainted node inside an Ethereal Bloom's range is purified after the same time.");
        TAINTED_LANDS_STARTING_FLUX = decimal(spec, "taintedLandsStartingFlux", 0.35, 0.0, 10.0,
                "Flux a freshly generated Tainted Lands chunk starts with, as a multiple of its base aura. The tainted nodes and seeds there feed on it. 0 leaves Tainted Lands dormant until flux reaches them.");
        TAINT_FROM_FLUX = flag(spec, "taintFromFlux", true, "Whether deep, exposed Flux Goo can fester into a taint seed.");
        PHYSICAL_FLUX_AURA_FLOOR = flag(spec, "physicalFluxAuraFloor", true,
                "Whether physical Flux Goo and Flux Gas slowly turn into Aura Flux in their chunk while its flux is below a cap, using up the goo and gas they convert. Turning this off leaves the goo and gas and their direct effects in place.");
        PHYSICAL_FLUX_TAINT_OUTBREAKS = flag(spec, "physicalFluxTaintOutbreaks", true,
                "Whether a large build-up of physical Flux Goo and Flux Gas in one area can use up part of a pocket to sprout a taint seed on its own, apart from single deep goo blocks festering. Has no effect while taintFromFlux is off.");
        FLUX_PRESSURE_EVENTS = flag(spec, "fluxPressureEvents", true,
                "Whether high Aura Flux can trigger the Thaumcraft 5 style flux pressure events alongside Flux Rifts. Turning this off does not disable Flux Rifts.");
        ENERGIZED_NODE_VIS_PER_POINT = decimal(spec, "energizedNodeVisPerPoint", 6.0, 0.0, PERCENT_MAX,
                "Raw vis an energized node drains from the chunk aura to restore one aspect point. Normal nodes refine at 3.0 per point; higher values make energized nodes more wasteful. 0 makes their refill free.");
        CRIMSON_PORTAL_RARITY = whole(spec, "crimsonPortalRarity", 0, 0, 1000000,
                "Average number of chunks per wild lesser crimson portal placed at world generation. Higher is rarer. 0, the default, disables them; crimson ranger patrols open portals instead.");
        CRIMSON_PATROL_CHANCE = percent(spec, "crimsonPatrolChance", 10.0,
                "Chance from 0 to 100 that a crimson ranger patrol spawns near a random overworld player at each daytime attempt, about every 10 minutes from day 5 on. 0 disables patrols.");
        spec.push("nodes");
        WILD_NODE_CHANCE = percent(spec, "wildSpawnChance", NODE_SPAWN_DEFAULT,
                "Chance from 0 to 100 for a wild node placement attempt in each Overworld chunk. The default is about one attempt per 36 chunks. 0 disables this source.");
        MAGICAL_NODE_CHANCE = percent(spec, "magicalBonusSpawnChance", 0.0,
                "Optional additional chance from 0 to 100 in each Magical Forest chunk. This stacks with wildSpawnChance. Disabled by default to match TC4.");
        EERIE_NODE_CHANCE = percent(spec, "eerieBonusSpawnChance", 12.5,
                "Additional chance from 0 to 100 in each Eerie biome chunk. This stacks with wildSpawnChance and its node is always dark. 12.5 means one attempt per 8 chunks.");
        NETHER_NODE_CHANCE = percent(spec, "netherSpawnChance", NODE_SPAWN_DEFAULT,
                "Chance from 0 to 100 for a node placement attempt in each Nether chunk. The default is about one attempt per 36 chunks. 0 disables Nether nodes.");
        spec.comment(
                "The following values are percentages among ordinary random nodes. At the default special_rarity of 18, their total is 6.6667%, leaving 93.3333% normal nodes. Datapack special_rarity scales these percentages by 18 / special_rarity. If the scaled total exceeds 100, it is normalized and no normal nodes spawn. Silverwood and eerie nodes keep their forced types.")
                .push("types");
        DARK_NODE_CHANCE = percent(spec, "darkChance", TYPE_CHANCE_THIRD, "Dark-node percentage, from 0 to 100. Default: 1.6667%.");
        UNSTABLE_NODE_CHANCE = percent(spec, "unstableChance", TYPE_CHANCE_THIRD, "Unstable-node percentage, from 0 to 100. Default: 1.6667%.");
        PURE_NODE_CHANCE = percent(spec, "pureChance", TYPE_CHANCE_THIRD, "Pure-node percentage, from 0 to 100. Default: 1.6667%.");
        TAINTED_NODE_CHANCE = percent(spec, "taintedChance", 10.0 / 9.0,
                "Tainted-node percentage, from 0 to 100. Default: 1.1111%, Thaumcraft 5's effective natural tainted-node chance. Wuss mode turns this type off.");
        HUNGRY_NODE_CHANCE = percent(spec, "hungryChance", 5.0 / 9.0, "Hungry-node percentage, from 0 to 100. Default: 0.5556%, approximately one hungry node per 180 ordinary nodes.");
        spec.pop(2);

        HUNGRY_NODE_EATS_BLOCKS = flag(spec, "hungryNodeEatsBlocks", true, "Whether hungry nodes destroy the blocks they can eat.");
        HUNGRY_NODE_EATS_ENTITIES = flag(spec, "hungryNodeEatsEntities", true, "Whether hungry nodes pull in and consume entities, dropped items included.");
        HUNGRY_NODE_PULLS_PLAYERS = flag(spec, "hungryNodePullsPlayers", true,
                "Whether hungry nodes pull players toward them. Turning this off does not stop damage to a player who reaches the node.");
        HUNGRY_NODE_DAMAGES_PLAYERS = flag(spec, "hungryNodeDamagesPlayers", true,
                "Whether hungry nodes damage and consume players who reach them. Creative and spectator players are never affected. Turning this off does not stop the pull.");
        HUNGRY_NODE_BLOCK_EAT_RANGE = eatRange(spec, "hungryNodeBlockEatRange", 16, "Maximum length in blocks of a hungry node's random block-eating ray, and the range it pulls entities from.",
                "Default: 16. Range: 1 to 64. A larger area gives each attempt more possible targets; it does not guarantee a distant block will be selected.",
                "Dropped items are pulled from this range plus half a block.");
        SCALE_HUNGRY_NODE_RANGE_BY_MODIFIER = flag(spec, "scaleHungryNodeBlockEatRangeByModifier", false,
                "Whether a hungry node's block-eating and entity-pulling range scales with its current modifier (quality).",
                "False: hungryNodeBlockEatRange is always used. True: the minimum/maximum settings below override hungryNodeBlockEatRange.",
                "Fading uses the minimum, pale and normal are evenly spaced between them, and bright uses the maximum.");
        HUNGRY_NODE_MINIMUM_BLOCK_EAT_RANGE = eatRange(spec, "hungryNodeMinimumBlockEatRange", 16, "Block-eating and entity-pulling range of a fading hungry node when modifier scaling is enabled.",
                "Default: 16. Range: 1 to 64. This setting does nothing while scaleHungryNodeBlockEatRangeByModifier is false.");
        HUNGRY_NODE_MAXIMUM_BLOCK_EAT_RANGE = eatRange(spec, "hungryNodeMaximumBlockEatRange", 32, "Block-eating and entity-pulling range of a bright hungry node when modifier scaling is enabled.",
                "Default: 32. Range: 1 to 64. This overrides hungryNodeBlockEatRange while scaling is enabled.", "If set below the minimum range, the minimum is used for every modifier.");
        HUNGRY_NODE_BLOCK_HARDNESS = percent(spec, "hungryNodeBlockEatHardness", 5.0, "Maximum block hardness a hungry node can eat. The comparison is strictly below this value, not equal to it.",
                "Examples: dirt 0.5, stone 1.5, most logs 2, ores/deepslate 3, iron and diamond blocks 5, obsidian 50.",
                "Default: 5.0, so it can eat ordinary terrain and ores, but not hardness-5 metal/gem blocks or obsidian.",
                "Range: 0 to 100. 0 disables block destruction. Unbreakable blocks such as bedrock have negative hardness and are never eaten.");
        HUNGRY_NODE_BLOCK_EAT_INTERVAL = whole(spec, "hungryNodeBlockEatInterval", 50, 1, TICKS_MAX,
                "Ticks between hungry-node block-eating attempts. Minecraft normally runs at 20 ticks per second; lower values are faster.",
                "Examples: 1 = 20 attempts/second, 20 = once/second, 50 = once/2.5 seconds, 1200 = once/minute.",
                "Default: 50. Range: 1 to 12000. An attempt may miss or hit an ineligible block, so this is not a guaranteed destruction interval.");
        SHIELD_RECHARGE = whole(spec, "shieldRecharge", 40, 1, TICKS_MAX, "Ticks between each point of runic shielding recharge.");
        SHIELD_WAIT = whole(spec, "shieldWait", 80, 0, TICKS_MAX, "Ticks runic shielding waits before recharging after being fully depleted.");
        SHIELD_COST = percent(spec, "shieldCost", 1.0, "Vis drained from the local aura per point of runic shielding recharged. 0 makes recharging free.");
        ALLOW_CHAMPION_MOBS = flag(spec, "allowChampionMobs", true, "Setting this to false will disable spawning champion mobs.");
        NO_SLEEP = flag(spec, "noSleep", false, "Setting this to true will make you get the recipe book for salis mundus without having to sleep first.");
        spec.pop();

        spec.push("warding");
        ALLOW_WARDING_BLOCK_ENTITIES = flag(spec, "allowBlockEntities", true,
                "Allows the Warding focus to protect blocks with block entities, such as machines and containers. Turning this off keeps the wards they already have.");
        spec.pop();

        spec.push("sounds");
        NO_STRESS = flag(spec, "nostress", false, "Set to true to disable anxiety triggers like the heartbeat sound and warp-event jump scares.");
        spec.pop();

        spec.push("golems");
        SHOW_GOLEM_EMOTES = flag(spec, "showGolemEmotes", true, "Will golems display emote particles if they receive orders or encounter problems.");
        spec.pop();

        spec.push("fluxScrubber");
        FLUX_SCRUBBER_CHARGES_PER_ROLL = whole(spec, "chargesPerRoll", 4, 1, 64,
                "Physical Flux quanta (Goo or Gas) the Flux Scrubber must clean before it rolls for Praecantatio. Lower values recover Praecantatio faster.");
        FLUX_SCRUBBER_ESSENTIA_CHANCE = decimal(spec, "essentiaChance", 0.25, 0.0, 1.0, "Chance (0 to 1) that a roll succeeds and yields Praecantatio. 1.0 always succeeds.");
        FLUX_SCRUBBER_ESSENTIA_PER_ROLL = whole(spec, "essentiaPerRoll", 1, 0, 64,
                "Praecantatio produced per successful roll. Raise essentiaCapacity so large rolls can build up before a tube drains them.");
        FLUX_SCRUBBER_ESSENTIA_CAPACITY = whole(spec, "essentiaCapacity", 4, 1, 1024, "Most Praecantatio the Flux Scrubber holds before an attached tube or jar has to drain it.");
        spec.pop();
        SPEC = spec.build();
    }

    private ThaumaturgeCommonConfig() {}
}

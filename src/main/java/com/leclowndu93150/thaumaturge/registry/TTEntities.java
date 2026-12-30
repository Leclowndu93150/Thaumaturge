package com.leclowndu93150.thaumaturge.registry;

import com.leclowndu93150.thaumaturge.TTIds;
import com.leclowndu93150.thaumaturge.content.entity.*;
import com.leclowndu93150.thaumaturge.content.entity.EntityPurifyingPotion;
import com.leclowndu93150.thaumaturge.content.entity.boss.EntityCultistLeader;
import com.leclowndu93150.thaumaturge.content.entity.boss.EntityCultistPortalGreater;
import com.leclowndu93150.thaumaturge.content.entity.boss.EntityEldritchGolem;
import com.leclowndu93150.thaumaturge.content.entity.boss.EntityEldritchWarden;
import com.leclowndu93150.thaumaturge.content.entity.boss.EntityTaintacleGiant;
import com.leclowndu93150.thaumaturge.content.entity.boss.hierophant.EntityEldritchHierophant;
import com.leclowndu93150.thaumaturge.content.entity.boss.hierophant.EntityHierophantCrescent;
import com.leclowndu93150.thaumaturge.content.entity.boss.hierophant.EntityHierophantHammer;
import com.leclowndu93150.thaumaturge.content.entity.boss.hierophant.EntityHierophantNova;
import com.leclowndu93150.thaumaturge.content.entity.boss.hierophant.EntityHierophantSigil;
import com.leclowndu93150.thaumaturge.content.entity.construct.EntityArcaneBore;
import com.leclowndu93150.thaumaturge.content.entity.construct.EntityTurretCrossbow;
import com.leclowndu93150.thaumaturge.content.entity.construct.EntityTurretCrossbowAdvanced;
import com.leclowndu93150.thaumaturge.content.entity.projectile.EntityGrapple;
import com.leclowndu93150.thaumaturge.content.entity.ranger.EntityCultistRanger;
import com.leclowndu93150.thaumaturge.content.entity.ranger.EntityCultistRangerCaptain;
import com.leclowndu93150.thaumaturge.content.golem.EntityThaumaturgeGolem;
import com.leclowndu93150.thaumaturge.content.misc.alumentum.ThrownAlumentum;
import com.leclowndu93150.thaumaturge.content.spell.carrier.SpellBat;
import com.leclowndu93150.thaumaturge.content.spell.carrier.SpellCloud;
import com.leclowndu93150.thaumaturge.content.spell.carrier.SpellMine;
import com.leclowndu93150.thaumaturge.content.spell.carrier.SpellProjectile;
import com.leclowndu93150.thaumaturge.content.spell.carrier.SpellSprite;
import com.leclowndu93150.thaumaturge.content.spell.carrier.SpellWall;
import com.leclowndu93150.thaumaturge.content.taint.entity.EntityTaintSpore;
import com.leclowndu93150.thaumaturge.content.taint.entity.EntityTaintSporeSwarmer;
import com.leclowndu93150.thaumaturge.content.taint.entity.ability.ThrownTaintedEgg;
import com.leclowndu93150.thaumaturge.content.wands.EntityAspectOrb;
import java.util.function.Supplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.animal.Chicken;
import net.minecraft.world.entity.animal.Cow;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.entity.animal.Sheep;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.Spider;
import net.minecraft.world.entity.npc.Villager;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class TTEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(Registries.ENTITY_TYPE, TTIds.MODID);

    public static final DeferredHolder<EntityType<?>, EntityType<EntityBrainyZombie>> BRAINY_ZOMBIE = register(
            "brainy_zombie",
            () -> EntityType.Builder.of(EntityBrainyZombie::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F)
                    .eyeHeight(1.74F)
                    .clientTrackingRange(8)
                    .updateInterval(3));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityBrainyDrowned>> BRAINY_DROWNED = register(
            "brainy_drowned",
            () -> EntityType.Builder.of(EntityBrainyDrowned::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F)
                    .eyeHeight(1.74F)
                    .clientTrackingRange(8)
                    .updateInterval(3));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityBrainyHusk>> BRAINY_HUSK = register(
            "brainy_husk",
            () -> EntityType.Builder.of(EntityBrainyHusk::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F)
                    .eyeHeight(1.74F)
                    .clientTrackingRange(8)
                    .updateInterval(3));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityGiantBrainyZombie>> GIANT_BRAINY_ZOMBIE =
            register(
                    "giant_brainy_zombie",
                    () -> EntityType.Builder.of(EntityGiantBrainyZombie::new, MobCategory.MONSTER)
                            .sized(0.6F, 1.95F)
                            .eyeHeight(1.74F)
                            .clientTrackingRange(8)
                            .updateInterval(3));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityMindSpider>> MIND_SPIDER = register(
            "mind_spider",
            () -> EntityType.Builder.of(EntityMindSpider::new, MobCategory.MONSTER)
                    .sized(0.7F, 0.5F)
                    .eyeHeight(0.45F)
                    .clientTrackingRange(8)
                    .updateInterval(3));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityFireBat>> FIRE_BAT = register(
            "firebat",
            () -> EntityType.Builder.of(EntityFireBat::new, MobCategory.MONSTER)
                    .sized(0.5F, 0.9F)
                    .fireImmune()
                    .clientTrackingRange(8)
                    .updateInterval(3));

    public static final DeferredHolder<EntityType<?>, EntityType<WispEntity>> WISP = register(
            "wisp",
            () -> EntityType.Builder.of(WispEntity::new, MobCategory.MONSTER)
                    .sized(0.9F, 0.9F)
                    .clientTrackingRange(10)
                    .updateInterval(3));

    public static final DeferredHolder<EntityType<?>, EntityType<ThaumicSlime>> THAUMIC_SLIME = register(
            "thaumic_slime",
            () -> EntityType.Builder.of(ThaumicSlime::new, MobCategory.MONSTER)
                    .sized(0.52F, 0.52F)
                    .eyeHeight(0.325F)
                    .spawnDimensionsScale(4.0F)
                    .clientTrackingRange(8)
                    .updateInterval(3));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityTaintCrawler>> TAINT_CRAWLER = register(
            "taint_crawler",
            () -> EntityType.Builder.of(EntityTaintCrawler::new, MobCategory.MONSTER)
                    .sized(0.5F, 0.4F)
                    .eyeHeight(0.1F)
                    .clientTrackingRange(8));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityTaintSeed>> TAINT_SEED = register(
            "taint_seed",
            () -> EntityType.Builder.of(EntityTaintSeed::new, MobCategory.MONSTER)
                    .sized(1.5F, 1.25F)
                    .clientTrackingRange(8));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityTaintSeedPrime>> TAINT_SEED_PRIME = register(
            "taint_seed_prime",
            () -> EntityType.Builder.of(EntityTaintSeedPrime::new, MobCategory.MONSTER)
                    .sized(2.0F, 2.0F)
                    .clientTrackingRange(8));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityTaintSwarm>> TAINT_SWARM = register(
            "taint_swarm",
            () -> EntityType.Builder.of(EntityTaintSwarm::new, MobCategory.MONSTER)
                    .sized(2.0F, 2.0F)
                    .clientTrackingRange(8));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityTaintacle>> TAINTACLE = register(
            "taintacle",
            () -> EntityType.Builder.of(EntityTaintacle::new, MobCategory.MONSTER)
                    .sized(0.8F, 3.0F)
                    .clientTrackingRange(8));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityTaintacleSmall>> TAINTACLE_SMALL = register(
            "taintacle_small",
            () -> EntityType.Builder.of(EntityTaintacleSmall::new, MobCategory.MONSTER)
                    .sized(0.22F, 1.0F)
                    .clientTrackingRange(8));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityCausalityCollapser>> CAUSALITY_COLLAPSER =
            register(
                    "causality_collapser",
                    () -> EntityType.Builder.<EntityCausalityCollapser>of(
                                    EntityCausalityCollapser::new, MobCategory.MISC)
                            .sized(0.25F, 0.25F)
                            .clientTrackingRange(4)
                            .updateInterval(10));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityFluxRift>> FLUX_RIFT = register(
            "flux_rift",
            () -> EntityType.Builder.<EntityFluxRift>of(EntityFluxRift::new, MobCategory.MISC)
                    .sized(2.0F, 2.0F)
                    .fireImmune()
                    .clientTrackingRange(10)
                    .updateInterval(20));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityFallingTaint>> FALLING_TAINT = register(
            "falling_taint",
            () -> EntityType.Builder.<EntityFallingTaint>of(EntityFallingTaint::new, MobCategory.MISC)
                    .sized(0.98F, 0.98F)
                    .clientTrackingRange(10)
                    .updateInterval(20));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityBottleTaint>> BOTTLE_TAINT = register(
            "bottle_taint",
            () -> EntityType.Builder.<EntityBottleTaint>of(EntityBottleTaint::new, MobCategory.MISC)
                    .sized(0.25F, 0.25F)
                    .clientTrackingRange(8)
                    .updateInterval(10));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityPurifyingPotion>> PURIFYING_SPLASH_POTION =
            register(
                    "purifying_splash_potion",
                    () -> EntityType.Builder.<EntityPurifyingPotion>of(EntityPurifyingPotion::new, MobCategory.MISC)
                            .sized(0.25F, 0.25F)
                            .clientTrackingRange(8)
                            .updateInterval(10));

    public static final DeferredHolder<EntityType<?>, EntityType<ThrownTaintedEgg>> TAINTED_EGG = register(
            "tainted_egg",
            () -> EntityType.Builder.<ThrownTaintedEgg>of(ThrownTaintedEgg::new, MobCategory.MISC)
                    .sized(0.25F, 0.25F)
                    .clientTrackingRange(4)
                    .updateInterval(10));

    public static final DeferredHolder<EntityType<?>, EntityType<SpellProjectile>> FOCUS_PROJECTILE = register(
            "focus_projectile",
            () -> EntityType.Builder.<SpellProjectile>of(SpellProjectile::new, MobCategory.MISC)
                    .sized(0.25F, 0.25F)
                    .clientTrackingRange(6)
                    .updateInterval(5));

    public static final DeferredHolder<EntityType<?>, EntityType<SpellCloud>> FOCUS_CLOUD = register(
            "focus_cloud",
            () -> EntityType.Builder.<SpellCloud>of(SpellCloud::new, MobCategory.MISC)
                    .sized(1.0F, 0.5F)
                    .fireImmune()
                    .clientTrackingRange(10)
                    .updateInterval(20));

    public static final DeferredHolder<EntityType<?>, EntityType<SpellMine>> FOCUS_MINE = register(
            "focus_mine",
            () -> EntityType.Builder.<SpellMine>of(SpellMine::new, MobCategory.MISC)
                    .sized(0.25F, 0.25F)
                    .clientTrackingRange(4)
                    .updateInterval(10));

    public static final DeferredHolder<EntityType<?>, EntityType<SpellBat>> SPELL_BAT = register(
            "spell_bat",
            () -> EntityType.Builder.<SpellBat>of(SpellBat::new, MobCategory.MISC)
                    .sized(0.5F, 0.9F)
                    .clientTrackingRange(8)
                    .updateInterval(3));
    public static final DeferredHolder<EntityType<?>, EntityType<EntityTaintSpore>> TAINT_SPORE = register(
            "taint_spore",
            () -> EntityType.Builder.of(EntityTaintSpore::new, MobCategory.MONSTER)
                    .sized(0.7F, 0.7F)
                    .clientTrackingRange(8)
                    .updateInterval(3));
    public static final DeferredHolder<EntityType<?>, EntityType<EntityTaintSporeSwarmer>> TAINT_SPORE_SWARMER =
            register(
                    "taint_spore_swarmer",
                    () -> EntityType.Builder.of(EntityTaintSporeSwarmer::new, MobCategory.MONSTER)
                            .sized(0.9F, 0.9F)
                            .clientTrackingRange(8)
                            .updateInterval(3));

    public static final DeferredHolder<EntityType<?>, EntityType<Spider>> LEGACY_TAINT_SPIDER = register(
            "taint_spider",
            () -> EntityType.Builder.of(Spider::new, MobCategory.MONSTER)
                    .sized(1.4F, 0.9F)
                    .noSummon()
                    .eyeHeight(0.65F)
                    .clientTrackingRange(8)
                    .updateInterval(3));
    public static final DeferredHolder<EntityType<?>, EntityType<Creeper>> LEGACY_TAINT_CREEPER = register(
            "taint_creeper",
            () -> EntityType.Builder.of(Creeper::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.7F)
                    .noSummon()
                    .clientTrackingRange(8)
                    .updateInterval(3));
    public static final DeferredHolder<EntityType<?>, EntityType<Cow>> LEGACY_TAINT_COW = register(
            "taint_cow",
            () -> EntityType.Builder.of(Cow::new, MobCategory.MONSTER)
                    .sized(0.9F, 1.3F)
                    .noSummon()
                    .clientTrackingRange(8)
                    .updateInterval(3));
    public static final DeferredHolder<EntityType<?>, EntityType<Pig>> LEGACY_TAINT_PIG = register(
            "taint_pig",
            () -> EntityType.Builder.of(Pig::new, MobCategory.MONSTER)
                    .sized(0.9F, 0.9F)
                    .noSummon()
                    .clientTrackingRange(8)
                    .updateInterval(3));
    public static final DeferredHolder<EntityType<?>, EntityType<Chicken>> LEGACY_TAINT_CHICKEN = register(
            "taint_chicken",
            () -> EntityType.Builder.of(Chicken::new, MobCategory.MONSTER)
                    .sized(0.5F, 0.8F)
                    .noSummon()
                    .clientTrackingRange(8)
                    .updateInterval(3));
    public static final DeferredHolder<EntityType<?>, EntityType<Sheep>> LEGACY_TAINT_SHEEP = register(
            "taint_sheep",
            () -> EntityType.Builder.of(Sheep::new, MobCategory.MONSTER)
                    .sized(0.9F, 1.3F)
                    .noSummon()
                    .clientTrackingRange(8)
                    .updateInterval(3));
    public static final DeferredHolder<EntityType<?>, EntityType<Villager>> LEGACY_TAINT_VILLAGER = register(
            "taint_villager",
            () -> EntityType.Builder.<Villager>of((type, level) -> new Villager(type, level), MobCategory.MONSTER)
                    .sized(0.6F, 1.95F)
                    .eyeHeight(1.62F)
                    .noSummon()
                    .clientTrackingRange(8)
                    .updateInterval(3));

    public static final DeferredHolder<EntityType<?>, EntityType<SpellSprite>> SPELL_SPRITE = register(
            "spell_sprite",
            () -> EntityType.Builder.<SpellSprite>of(SpellSprite::new, MobCategory.MISC)
                    .sized(0.3F, 0.3F)
                    .fireImmune()
                    .clientTrackingRange(8)
                    .updateInterval(2));

    public static final DeferredHolder<EntityType<?>, EntityType<SpellWall>> SPELL_WALL = register(
            "spell_wall",
            () -> EntityType.Builder.<SpellWall>of(SpellWall::new, MobCategory.MISC)
                    .sized(0.5F, 0.5F)
                    .fireImmune()
                    .clientTrackingRange(8)
                    .updateInterval(3));

    public static final DeferredHolder<EntityType<?>, EntityType<EntitySpecialItem>> SPECIAL_ITEM = register(
            "special_item",
            () -> EntityType.Builder.<EntitySpecialItem>of(EntitySpecialItem::new, MobCategory.MISC)
                    .sized(0.25F, 0.25F)
                    .eyeHeight(0.2125F)
                    .clientTrackingRange(8)
                    .updateInterval(20));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityFollowingItem>> FOLLOWING_ITEM = register(
            "following_item",
            () -> EntityType.Builder.<EntityFollowingItem>of(EntityFollowingItem::new, MobCategory.MISC)
                    .sized(0.25F, 0.25F)
                    .eyeHeight(0.2125F)
                    .clientTrackingRange(8)
                    .updateInterval(20));

    public static final DeferredHolder<EntityType<?>, EntityType<ThrownAlumentum>> ALUMENTUM = register(
            "thrown_alumentum",
            () -> EntityType.Builder.<ThrownAlumentum>of(ThrownAlumentum::new, MobCategory.MISC)
                    .sized(0.25F, 0.25F)
                    .clientTrackingRange(64)
                    .updateInterval(20));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityGolemDart>> GOLEM_DART = register(
            "golem_dart",
            () -> EntityType.Builder.<EntityGolemDart>of(EntityGolemDart::new, MobCategory.MISC)
                    .sized(0.2F, 0.2F)
                    .clientTrackingRange(4)
                    .updateInterval(20));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityPech>> PECH = register(
            "pech",
            () -> EntityType.Builder.of(EntityPech::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.8F)
                    .eyeHeight(1.188F)
                    .clientTrackingRange(8)
                    .updateInterval(3));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityEldritchCrab>> ELDRITCH_CRAB = register(
            "eldritch_crab",
            () -> EntityType.Builder.of(EntityEldritchCrab::new, MobCategory.MONSTER)
                    .sized(0.8F, 0.6F)
                    .clientTrackingRange(8)
                    .updateInterval(3));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityInhabitedZombie>> INHABITED_ZOMBIE = register(
            "inhabited_zombie",
            () -> EntityType.Builder.of(EntityInhabitedZombie::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.95F)
                    .eyeHeight(1.74F)
                    .clientTrackingRange(8)
                    .updateInterval(3));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityEldritchGuardian>> ELDRITCH_GUARDIAN = register(
            "eldritch_guardian",
            () -> EntityType.Builder.of(EntityEldritchGuardian::new, MobCategory.MONSTER)
                    .sized(0.8F, 2.25F)
                    .eyeHeight(2.1F)
                    .clientTrackingRange(8)
                    .updateInterval(3));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityCultistKnight>> CULTIST_KNIGHT = register(
            "cultist_knight",
            () -> EntityType.Builder.of(EntityCultistKnight::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.8F)
                    .eyeHeight(1.62F)
                    .clientTrackingRange(8)
                    .updateInterval(3));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityCultistCleric>> CULTIST_CLERIC = register(
            "cultist_cleric",
            () -> EntityType.Builder.of(EntityCultistCleric::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.8F)
                    .eyeHeight(1.62F)
                    .clientTrackingRange(8)
                    .updateInterval(3));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityCultistRanger>> CULTIST_RANGER = register(
            "cultist_ranger",
            () -> EntityType.Builder.of(EntityCultistRanger::new, MobCategory.MONSTER)
                    .sized(0.6F, 1.8F)
                    .eyeHeight(1.62F)
                    .clientTrackingRange(8)
                    .updateInterval(3));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityCultistRangerCaptain>> CULTIST_RANGER_CAPTAIN =
            register(
                    "cultist_ranger_captain",
                    () -> EntityType.Builder.of(EntityCultistRangerCaptain::new, MobCategory.MONSTER)
                            .sized(0.6F, 1.8F)
                            .eyeHeight(1.62F)
                            .clientTrackingRange(8)
                            .updateInterval(3));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityCultistLeader>> CULTIST_LEADER = register(
            "cultist_leader",
            () -> EntityType.Builder.of(EntityCultistLeader::new, MobCategory.MONSTER)
                    .sized(0.75F, 2.25F)
                    .clientTrackingRange(10)
                    .updateInterval(3));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityCultistPortalGreater>> CULTIST_PORTAL_GREATER =
            register(
                    "cultist_portal_greater",
                    () -> EntityType.Builder.of(EntityCultistPortalGreater::new, MobCategory.MONSTER)
                            .sized(1.5F, 3.0F)
                            .fireImmune()
                            .clientTrackingRange(10)
                            .updateInterval(3));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityEldritchGolem>> ELDRITCH_GOLEM = register(
            "eldritch_golem",
            () -> EntityType.Builder.of(EntityEldritchGolem::new, MobCategory.MONSTER)
                    .sized(1.75F, 3.5F)
                    .eyeHeight(3.0F)
                    .fireImmune()
                    .clientTrackingRange(10)
                    .updateInterval(3));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityEldritchWarden>> ELDRITCH_WARDEN = register(
            "eldritch_warden",
            () -> EntityType.Builder.of(EntityEldritchWarden::new, MobCategory.MONSTER)
                    .sized(1.5F, 3.5F)
                    .eyeHeight(3.1F)
                    .clientTrackingRange(10)
                    .updateInterval(3));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityTaintacleGiant>> TAINTACLE_GIANT = register(
            "taintacle_giant",
            () -> EntityType.Builder.of(EntityTaintacleGiant::new, MobCategory.MONSTER)
                    .sized(1.1F, 6.0F)
                    .clientTrackingRange(10)
                    .updateInterval(3));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityCultistPortalLesser>> CULTIST_PORTAL_LESSER =
            register(
                    "cultist_portal_lesser",
                    () -> EntityType.Builder.of(EntityCultistPortalLesser::new, MobCategory.MONSTER)
                            .sized(1.5F, 3.0F)
                            .fireImmune()
                            .clientTrackingRange(10)
                            .updateInterval(3));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityEldritchOrb>> ELDRITCH_ORB = register(
            "eldritch_orb",
            () -> EntityType.Builder.<EntityEldritchOrb>of(EntityEldritchOrb::new, MobCategory.MISC)
                    .sized(0.25F, 0.25F)
                    .clientTrackingRange(4)
                    .updateInterval(10));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityGolemOrb>> GOLEM_ORB = register(
            "golem_orb",
            () -> EntityType.Builder.<EntityGolemOrb>of(EntityGolemOrb::new, MobCategory.MISC)
                    .sized(0.25F, 0.25F)
                    .clientTrackingRange(4)
                    .updateInterval(10));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityAspectOrb>> ASPECT_ORB = register(
            "aspect_orb",
            () -> EntityType.Builder.<EntityAspectOrb>of(EntityAspectOrb::new, MobCategory.MISC)
                    .sized(0.125F, 0.125F)
                    .clientTrackingRange(6)
                    .updateInterval(20));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityThaumaturgeGolem>> THAUMATURGE_GOLEM = register(
            "golem",
            () -> EntityType.Builder.<EntityThaumaturgeGolem>of(EntityThaumaturgeGolem::new, MobCategory.MISC)
                    .sized(0.4F, 0.9F)
                    .eyeHeight(0.7F)
                    .clientTrackingRange(8)
                    .updateInterval(3));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityTurretCrossbow>> TURRET_CROSSBOW = register(
            "turret_crossbow",
            () -> EntityType.Builder.<EntityTurretCrossbow>of(EntityTurretCrossbow::new, MobCategory.MISC)
                    .sized(0.95F, 1.25F)
                    .eyeHeight(0.825F)
                    .clientTrackingRange(8)
                    .updateInterval(3));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityTurretCrossbowAdvanced>>
            TURRET_CROSSBOW_ADVANCED = register(
                    "turret_crossbow_advanced",
                    () -> EntityType.Builder.<EntityTurretCrossbowAdvanced>of(
                                    EntityTurretCrossbowAdvanced::new, MobCategory.MISC)
                            .sized(0.95F, 1.5F)
                            .eyeHeight(1.0F)
                            .clientTrackingRange(8)
                            .updateInterval(3));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityArcaneBore>> ARCANE_BORE = register(
            "arcane_bore",
            () -> EntityType.Builder.<EntityArcaneBore>of(EntityArcaneBore::new, MobCategory.MISC)
                    .sized(0.9F, 0.9F)
                    .eyeHeight(0.8125F)
                    .clientTrackingRange(8)
                    .updateInterval(3));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityGrapple>> GRAPPLE = register(
            "grapple",
            () -> EntityType.Builder.<EntityGrapple>of(EntityGrapple::new, MobCategory.MISC)
                    .sized(0.1F, 0.1F)
                    .clientTrackingRange(8)
                    .updateInterval(3));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityEldritchHierophant>> ELDRITCH_HIEROPHANT =
            register(
                    "eldritch_hierophant",
                    () -> EntityType.Builder.of(EntityEldritchHierophant::new, MobCategory.MONSTER)
                            .sized(1.9F, 4.2F)
                            .eyeHeight(3.55F)
                            .clientTrackingRange(12)
                            .updateInterval(2));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityHierophantCrescent>> HIEROPHANT_CRESCENT =
            register(
                    "hierophant_crescent",
                    () -> EntityType.Builder.<EntityHierophantCrescent>of(
                                    EntityHierophantCrescent::new, MobCategory.MISC)
                            .sized(0.1F, 0.1F)
                            .noSave()
                            .clientTrackingRange(12)
                            .updateInterval(20));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityHierophantSigil>> HIEROPHANT_SIGIL = register(
            "hierophant_sigil",
            () -> EntityType.Builder.<EntityHierophantSigil>of(EntityHierophantSigil::new, MobCategory.MISC)
                    .sized(0.1F, 0.1F)
                    .noSave()
                    .clientTrackingRange(12)
                    .updateInterval(20));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityHierophantNova>> HIEROPHANT_NOVA = register(
            "hierophant_nova",
            () -> EntityType.Builder.<EntityHierophantNova>of(EntityHierophantNova::new, MobCategory.MISC)
                    .sized(0.1F, 0.1F)
                    .noSave()
                    .clientTrackingRange(12)
                    .updateInterval(20));

    public static final DeferredHolder<EntityType<?>, EntityType<EntityHierophantHammer>> HIEROPHANT_HAMMER = register(
            "hierophant_hammer",
            () -> EntityType.Builder.<EntityHierophantHammer>of(EntityHierophantHammer::new, MobCategory.MISC)
                    .sized(0.1F, 0.1F)
                    .noSave()
                    .clientTrackingRange(12)
                    .updateInterval(20));

    private TTEntities() {}

    private static <T extends Entity> DeferredHolder<EntityType<?>, EntityType<T>> register(
            String name, Supplier<EntityType.Builder<T>> builderSupplier) {
        return ENTITIES.register(name, () -> builderSupplier.get().build(TTIds.MODID + ":" + name));
    }

    public static void register(IEventBus modBus) {
        ENTITIES.register(modBus);
    }
}

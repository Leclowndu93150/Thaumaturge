package com.leclowndu93150.thaumaturge.content.infusion;

import com.leclowndu93150.thaumaturge.api.aspect.AspectInstance;
import com.leclowndu93150.thaumaturge.api.aspect.AspectList;
import com.leclowndu93150.thaumaturge.api.casters.IInteractWithCaster;
import com.leclowndu93150.thaumaturge.api.infusion.InfusionCraftedEvent;
import com.leclowndu93150.thaumaturge.api.items.IGogglesReadout;
import com.leclowndu93150.thaumaturge.api.research.IResearchEntry;
import com.leclowndu93150.thaumaturge.content.aspect.ReadOnlyAspectContainer;
import com.leclowndu93150.thaumaturge.content.blockentity.AbstractSyncedBlockEntity;
import com.leclowndu93150.thaumaturge.content.effect.Effects;
import com.leclowndu93150.thaumaturge.content.particle.BoreSparkleParticleOptions;
import com.leclowndu93150.thaumaturge.content.particle.InfusionCrumbsParticleOptions;
import com.leclowndu93150.thaumaturge.content.research.ResearchProgressionEvents;
import com.leclowndu93150.thaumaturge.registry.TTBlockEntities;
import com.leclowndu93150.thaumaturge.registry.TTSounds;
import com.leclowndu93150.thaumaturge.serialization.TTNbt;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.NeoForge;
import org.jspecify.annotations.Nullable;

public final class BlockEntityInfusionMatrix extends AbstractSyncedBlockEntity
        implements IGogglesReadout, IInteractWithCaster, ReadOnlyAspectContainer {
    public static final float STABILITY_CAP = 25.0F;
    private static final float STABILITY_FLOOR = -100.0F;
    private static final int IDLE_VALIDATE_INTERVAL = 100;
    private static final int CRAFT_VALIDATE_INTERVAL = 20;
    private static final int CRAFT_RESURVEY_INTERVAL = 100;
    private static final int ITEM_PULL_TICKS = 5;
    private static final int INSTABILITY_ROLL_BOUND = 1500;
    private static final float MIN_COST_MULT = 0.5F;
    private static final float ESSENTIA_STARVE_PENALTY = 0.25F;
    private static final int ESSENTIA_FX_RANGE_TICKS = 12;
    private static final int CLIENT_SOURCE_BASE_COUNT = MatrixPullParticleMath.SOURCE_PARTICLE_COUNT;
    private static final int CLIENT_SPARKLE_ODDS = 3;
    private static final float SPARKLE_GREEN = MatrixPullParticleMath.SPARKLE_GREEN;
    private static final int GLYPH_INTERVAL = 5;
    private static final float GLYPH_RED_LOW = 0.55F;
    private static final float GLYPH_RED_RANGE = 0.25F;
    private static final float GLYPH_GREEN = 0.12F;
    private static final float GLYPH_BLUE_LOW = 0.75F;
    private static final float GLYPH_BLUE_RANGE = 0.25F;
    private static final int GLYPH_LIFETIME = 7;
    private static final float GLYPH_DRIFT = -0.03F;
    private static final float UNSTABLE_SPARKS_AT_FLOOR = 0.2F;
    private static final int PROBLEM_SPARK_INTERVAL = 20;
    private static final float PROBLEM_SPARK_RED = 0.65F;
    private static final float PROBLEM_SPARK_GREEN = 0.2F;
    private static final float PROBLEM_SPARK_BLUE = 0.9F;
    private static final float PROBLEM_SPARK_SIZE = 0.35F;
    private static final double PROBLEM_SPARK_INSET = 0.25;
    private static final double PROBLEM_SPARK_SPAN = 0.5;
    private static final double CRUMB_ITEM_KICK = MatrixPullParticleMath.CRUMB_ITEM_KICK;
    private static final double GOGGLES_TEXT_Y_OFFSET = 1.5;

    private static final DecimalFormat STABILITY_FORMAT = new DecimalFormat("#######.##");
    private static final String KEY_RESEARCH_LOCKED = "message.thaumaturge.infusion.research_locked";
    private static final String STABILITY_LANG_PREFIX = "gui.thaumaturge.infusion.stability.";

    private boolean active;
    private float stability;
    private float stabilityReplenish;
    private @Nullable InfusionCraftJob job;
    private int count;
    private long activeSince = -1L;
    private long craftStartedAt = -1L;
    private int itemPullCountdown;
    private boolean checkSurroundings = true;
    private @Nullable MatrixEnvironment environment;
    private final EssentiaSources essentiaSources = new EssentiaSources(this.worldPosition);

    public float clientStartUp;
    public int clientCraftTicks;
    private boolean receivedAnimationState;
    private boolean restoreClientAnimation;
    private final Map<BlockPos, Integer> clientSourceFX = new HashMap<>();

    public BlockEntityInfusionMatrix(BlockPos pos, BlockState state) {
        super(TTBlockEntities.INFUSION_MATRIX.get(), pos, state);
    }

    public boolean isActive() {
        return active;
    }

    public boolean isCrafting() {
        return job != null;
    }

    public float stability() {
        return stability;
    }

    public AspectList remainingEssentia() {
        return job == null ? AspectList.EMPTY : job.essentia();
    }

    @Override
    public AspectList getAspects() {
        return remainingEssentia();
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, BlockEntityInfusionMatrix matrix) {
        if (level instanceof ServerLevel serverLevel) {
            matrix.tickServer(serverLevel);
        }
    }

    public static void clientTick(Level level, BlockPos pos, BlockState state, BlockEntityInfusionMatrix matrix) {
        matrix.tickClient();
    }

    private MatrixEnvironment environment(ServerLevel level) {
        if (environment == null || checkSurroundings) {
            checkSurroundings = false;
            environment = MatrixEnvironment.survey(level, worldPosition);
            if (stabilityReplenish != environment.stabilityReplenish()) {
                stabilityReplenish = environment.stabilityReplenish();
                setChanged();
                syncToClient();
            }
        }
        return environment;
    }

    private void tickServer(ServerLevel level) {
        count++;
        if (isCrafting() && count % CRAFT_RESURVEY_INTERVAL == 0) {
            checkSurroundings = true;
        }
        MatrixEnvironment env = environment(level);
        flagProblemBlocks(level, env);
        int interval = isCrafting() ? CRAFT_VALIDATE_INTERVAL : IDLE_VALIDATE_INTERVAL;
        if (count % interval == 0 && !MatrixEnvironment.validLocation(level, worldPosition)) {
            active = false;
            job = null;
            setChanged();
            syncToClient();
            return;
        }
        int countDelay = Math.max(1, env.cycleTime() / 2);
        if (active && !isCrafting() && stability < STABILITY_CAP && count % Math.max(5, countDelay) == 0) {
            stability = Math.min(STABILITY_CAP, stability + Math.max(0.1F, env.stabilityReplenish()));
            setChanged();
            syncToClient();
        }
        if (active && isCrafting() && count % countDelay == 0) {
            craftCycle(level, env, countDelay);
            setChanged();
            syncToClient();
        }
        if (active && isCrafting()) {
            crackle(level);
            if (count % GLYPH_INTERVAL != 0) {
                return;
            }
            if (count % 65 == 0) {
                level.playSound(null, worldPosition, TTSounds.INFUSER.get(), SoundSource.BLOCKS, 0.5F, 1.0F);
            }
            RandomSource random = level.getRandom();
            Effects.blockRunes(level, Vec3.atLowerCornerOf(centralPedestal()))
                    .color(
                            GLYPH_RED_LOW + random.nextFloat() * GLYPH_RED_RANGE,
                            GLYPH_GREEN,
                            GLYPH_BLUE_LOW + random.nextFloat() * GLYPH_BLUE_RANGE)
                    .duration(GLYPH_LIFETIME)
                    .gravity(GLYPH_DRIFT)
                    .send();
        }
    }

    private void crackle(ServerLevel level) {
        float unrest = stability < 0.0F ? Math.min(1.0F, stability / STABILITY_FLOOR) : 0.0F;
        RandomSource random = level.getRandom();
        if (unrest <= 0.0F || random.nextFloat() >= unrest * UNSTABLE_SPARKS_AT_FLOOR) {
            return;
        }
        Vec3 point = Vec3.atLowerCornerWithOffset(
                worldPosition, random.nextDouble(), random.nextDouble(), random.nextDouble());
        sendSpark(level, point);
    }

    private void flagProblemBlocks(ServerLevel level, MatrixEnvironment env) {
        if (env.problemBlocks().isEmpty() || count % PROBLEM_SPARK_INTERVAL != 0) {
            return;
        }
        RandomSource random = level.getRandom();
        BlockPos problem =
                env.problemBlocks().get(random.nextInt(env.problemBlocks().size()));
        double x = PROBLEM_SPARK_INSET + random.nextDouble() * PROBLEM_SPARK_SPAN;
        double y = PROBLEM_SPARK_INSET + random.nextDouble() * PROBLEM_SPARK_SPAN;
        double z = PROBLEM_SPARK_INSET + random.nextDouble() * PROBLEM_SPARK_SPAN;
        sendSpark(level, Vec3.atLowerCornerWithOffset(problem, x, y, z));
    }

    private static void sendSpark(ServerLevel level, Vec3 point) {
        Effects.spark(level, point)
                .color(PROBLEM_SPARK_RED, PROBLEM_SPARK_GREEN, PROBLEM_SPARK_BLUE)
                .size(PROBLEM_SPARK_SIZE)
                .send();
    }

    @Override
    public boolean onCasterRightClick(
            Level level, ItemStack casterStack, Player player, BlockPos pos, Direction side, InteractionHand hand) {
        if (level instanceof ServerLevel serverLevel) {
            onRightClick(serverLevel, player);
        }
        return true;
    }

    public void onRightClick(ServerLevel level, Player player) {
        if (active && !isCrafting()) {
            tryStartCraft(level, player);
        } else if (!active && MatrixEnvironment.validLocation(level, worldPosition)) {
            level.playSound(null, worldPosition, TTSounds.CRAFTSTART.get(), SoundSource.BLOCKS, 0.5F, 1.0F);
            active = true;
            activeSince = level.getGameTime();
            setChanged();
            syncToClient();
        }
    }

    public boolean tryStartCraft(ServerLevel level, Player player) {
        checkSurroundings = true;
        essentiaSources.invalidate();
        if (!MatrixEnvironment.validLocation(level, worldPosition)) {
            active = false;
            setChanged();
            syncToClient();
            return false;
        }
        MatrixEnvironment env = environment(level);
        InfusionInput input = stagedInput(level, env);
        if (input.catalyst().isEmpty() || input.components().isEmpty()) {
            return false;
        }
        InfusionRecipeMatcher.Match match = InfusionRecipeMatcher.find(level, player, input);
        if (match == null) {
            return false;
        }
        if (match.locked()) {
            match.recipe()
                    .researchGate()
                    .ifPresent(gate -> player.displayClientMessage(
                            Component.translatable(KEY_RESEARCH_LOCKED, researchName(level, gate.entry())), true));
            return false;
        }
        InfusionJobRecipe recipe = match.recipe();
        InfusionCraftJob pendingJob = createCraftJob(recipe, input, env, player, level);
        if (pendingJob == null) {
            return false;
        }
        job = pendingJob;
        craftStartedAt = level.getGameTime();
        level.playSound(null, worldPosition, TTSounds.CRAFTSTART.get(), SoundSource.BLOCKS, 0.5F, 1.0F);
        setChanged();
        syncToClient();
        return true;
    }

    private static Component researchName(ServerLevel level, ResourceLocation entry) {
        return level.registryAccess()
                .lookupOrThrow(IResearchEntry.REGISTRY_KEY)
                .get(ResourceKey.create(IResearchEntry.REGISTRY_KEY, entry))
                .map(holder -> Component.translatable(holder.value().nameKey()))
                .orElseGet(() -> Component.literal(entry.toString()));
    }

    static @Nullable InfusionCraftJob createCraftJob(
            InfusionJobRecipe recipe, InfusionInput input, MatrixEnvironment env, Player player, ServerLevel level) {
        List<ItemStack> ingredients = recipe.jobComponents(input);
        if (ingredients == null) {
            return null;
        }
        AspectList cost = scaledCost(env, recipe.jobEssentia(input));
        return new InfusionCraftJob(
                ingredients,
                cost,
                recipe.keepWear(recipe.jobResult(input, level.getRandom(), level.registryAccess()), input.catalyst()),
                input.catalyst().copyWithCount(1),
                recipe.jobInstability(input),
                Optional.of(player.getUUID()),
                cost);
    }

    InfusionInput stagedInput(ServerLevel level) {
        return stagedInput(level, environmentSnapshot(level));
    }

    AspectList projectedCost(ServerLevel level, AspectList essentia) {
        return scaledCost(environmentSnapshot(level), essentia);
    }

    private MatrixEnvironment environmentSnapshot(ServerLevel level) {
        return environment != null && !checkSurroundings ? environment : MatrixEnvironment.survey(level, worldPosition);
    }

    private InfusionInput stagedInput(ServerLevel level, MatrixEnvironment env) {
        List<ItemStack> components = new ArrayList<>();
        for (BlockPos pedestalPos : env.pedestals()) {
            ItemStack stack = pedestalItem(level, pedestalPos);
            if (!stack.isEmpty()) {
                components.add(stack.copyWithCount(1));
            }
        }
        return new InfusionInput(pedestalItem(level, centralPedestal()), components);
    }

    private static AspectList scaledCost(MatrixEnvironment env, AspectList essentia) {
        float costMult = Math.max(MIN_COST_MULT, env.costMult());
        AspectList scaled = AspectList.EMPTY;
        for (AspectInstance instance : essentia.entries()) {
            int amount = (int) (instance.amount() * costMult);
            if (amount > 0) {
                scaled = scaled.add(instance.aspect(), amount);
            }
        }
        return scaled;
    }

    static ItemStack preserveCatalystDamage(ItemStack result, ItemStack catalyst) {
        ItemStack worn = result.copy();
        if (catalyst.isDamageableItem()
                && catalyst.getDamageValue() > 0
                && worn.isDamageableItem()
                && worn.getDamageValue() == 0) {
            float damageRatio = (float) catalyst.getDamageValue() / catalyst.getMaxDamage();
            worn.setDamageValue((int) (worn.getMaxDamage() * damageRatio));
        }
        return worn;
    }

    private void craftCycle(ServerLevel level, MatrixEnvironment env, int countDelay) {
        if (job == null) {
            return;
        }
        RandomSource rand = level.getRandom();
        stability -= rand.nextFloat() * lossPerCycle();
        stability = Mth.clamp(stability + env.stabilityReplenish(), STABILITY_FLOOR, STABILITY_CAP);
        boolean valid = catalystStillPresent(level);
        if (!valid || (stability < 0.0F && rand.nextInt(INSTABILITY_ROLL_BOUND) <= Math.abs(stability))) {
            InstabilityEvents.trigger(level, worldPosition, env.pedestals(), stability);
            stability += 5.0F + rand.nextFloat() * 5.0F;
            if (valid) {
                syncToClient();
                return;
            }
        }
        if (!valid) {
            failCraft(level);
            return;
        }
        if (!job.essentia().isEmpty()) {
            drainEssentiaCycle(level, countDelay);
            return;
        }
        if (job.ingredients().isEmpty()) {
            finishCraft(level);
            return;
        }
        pullIngredientCycle(level, env);
    }

    private float lossPerCycle() {
        if (job == null) {
            return 0.0F;
        }
        return job.instability() / stabilityModifier();
    }

    private float stabilityModifier() {
        if (stability > STABILITY_CAP / 2.0F) {
            return 5.0F;
        }
        if (stability >= 0.0F) {
            return 6.0F;
        }
        return stability > -25.0F ? 7.0F : 8.0F;
    }

    private String stabilityTierKey() {
        if (stability > STABILITY_CAP / 2.0F) {
            return "very_stable";
        }
        if (stability >= 0.0F) {
            return "stable";
        }
        return stability > -25.0F ? "unstable" : "very_unstable";
    }

    @Override
    public Vec3 readoutAnchor() {
        return new Vec3(0.0, GOGGLES_TEXT_Y_OFFSET, 0.0);
    }

    @Override
    public List<Component> readout() {
        Component tier = Component.translatable(STABILITY_LANG_PREFIX + stabilityTierKey())
                .withStyle(ChatFormatting.BOLD);
        Component gain = Component.translatable(
                        STABILITY_LANG_PREFIX + "gain_amount", STABILITY_FORMAT.format(stabilityReplenish))
                .withStyle(ChatFormatting.GOLD, ChatFormatting.ITALIC);
        float lpc = lossPerCycle();
        if (lpc == 0.0F) {
            return List.of(tier, gain);
        }
        Component loss = Component.translatable(STABILITY_LANG_PREFIX + "loss_range", STABILITY_FORMAT.format(lpc))
                .withStyle(ChatFormatting.RED, ChatFormatting.ITALIC);
        return List.of(tier, gain, loss);
    }

    private boolean catalystStillPresent(ServerLevel level) {
        if (job == null) {
            return false;
        }
        ItemStack current = pedestalItem(level, centralPedestal());
        return !current.isEmpty() && ItemStack.isSameItemSameComponents(current, job.catalyst());
    }

    private void drainEssentiaCycle(ServerLevel level, int countDelay) {
        for (AspectInstance instance : job.essentia().entries()) {
            if (instance.amount() <= 0) {
                continue;
            }
            if (essentiaSources.drain(level, instance.aspect(), instance.amount() > 1 ? countDelay : 0)) {
                job.setEssentia(job.essentia().reduce(instance.aspect(), 1));
                syncToClient();
                return;
            }
            stability -= ESSENTIA_STARVE_PENALTY;
        }
        syncToClient();
    }

    private void pullIngredientCycle(ServerLevel level, MatrixEnvironment env) {
        List<ItemStack> ingredients = job.ingredients();
        for (int a = 0; a < ingredients.size(); a++) {
            for (BlockPos pedestalPos : env.pedestals()) {
                if (!(level.getBlockEntity(pedestalPos) instanceof BlockEntityPedestal pedestal)) {
                    continue;
                }
                ItemStack stack = pedestal.getItem();
                if (stack.isEmpty() || !ItemStack.isSameItemSameComponents(stack, ingredients.get(a))) {
                    continue;
                }
                if (itemPullCountdown == 0) {
                    itemPullCountdown = ITEM_PULL_TICKS;
                    InfusionFx.itemStream(level, worldPosition, pedestalPos);
                } else if (--itemPullCountdown < 1) {
                    ItemStack remainder = stack.getItem().hasCraftingRemainingItem(stack)
                            ? stack.getItem().getCraftingRemainingItem(stack)
                            : ItemStack.EMPTY;
                    pedestal.setItem(remainder == null ? ItemStack.EMPTY : remainder.copy());
                    ingredients.remove(a);
                    setChanged();
                }
                return;
            }
            RandomSource random = level.getRandom();
            if (random.nextInt(1 + a) == 0) {
                job.oweOneMore(random);
                stability -= ESSENTIA_STARVE_PENALTY;
                syncToClient();
            }
        }
    }

    private void failCraft(ServerLevel level) {
        job = null;
        level.playSound(null, worldPosition, TTSounds.CRAFTFAIL.get(), SoundSource.BLOCKS, 1.0F, 0.6F);
        setChanged();
        syncToClient();
    }

    private void finishCraft(ServerLevel level) {
        if (!(level.getBlockEntity(centralPedestal()) instanceof BlockEntityPedestal pedestal)) {
            job = null;
            syncToClient();
            return;
        }
        ItemStack catalyst = pedestal.getItem();
        ServerPlayer crafter = job.player()
                .map(uuid -> level.getServer().getPlayerList().getPlayer(uuid))
                .orElse(null);
        InfusionCraftedEvent event = NeoForge.EVENT_BUS.post(new InfusionCraftedEvent(
                level, worldPosition, crafter, catalyst.copy(), job.result().copy()));
        ItemStack result = event.getResult();
        pedestal.setItem(result);
        job = null;
        if (crafter != null && !result.isEmpty()) {
            awardCraft(crafter, result);
        }
        InfusionFx.pedestalBamf(level, centralPedestal());
        level.playSound(null, worldPosition, TTSounds.WAND.get(), SoundSource.BLOCKS, 0.5F, 1.0F);
        setChanged();
        syncToClient();
    }

    private void awardCraft(ServerPlayer player, ItemStack result) {
        player.awardStat(Stats.ITEM_CRAFTED.get(result.getItem()), result.getCount());
        ResearchProgressionEvents.recordCrafted(player, result);
    }

    private ItemStack pedestalItem(Level level, BlockPos pos) {
        return level.getBlockEntity(pos) instanceof BlockEntityPedestal pedestal ? pedestal.getItem() : ItemStack.EMPTY;
    }

    private BlockPos centralPedestal() {
        return worldPosition.below(2);
    }

    public void refreshSurroundings() {
        checkSurroundings = true;
    }

    private void tickClient() {
        restoreClientAnimation();
        boolean crafting = isCrafting();
        if (crafting && clientCraftTicks == 0 && level != null) {
            level.playLocalSound(worldPosition, TTSounds.INFUSERSTART.get(), SoundSource.BLOCKS, 0.5F, 1.0F, false);
        }
        clientCraftTicks = InfusionClientAnimator.craftTicks(clientCraftTicks, crafting);
        clientStartUp = InfusionClientAnimator.startUp(clientStartUp, active);
        tickClientSourceFX();
    }

    public void restoreClientAnimation() {
        if (!restoreClientAnimation || level == null || !level.isClientSide()) return;
        restoreClientAnimation = false;
        long now = level.getGameTime();
        clientStartUp = !active ? 0.0F : activeSince < 0 ? 1.0F : InfusionClientAnimator.startUpAt(now - activeSince);
        if (isCrafting() && craftStartedAt >= 0) {
            clientCraftTicks = (int) Math.clamp(now - craftStartedAt, 0L, Integer.MAX_VALUE - 1L);
        }
    }

    public void addClientSourceFX(BlockPos source, int ticks) {
        clientSourceFX.put(source.immutable(), ticks);
    }

    private void tickClientSourceFX() {
        if (clientSourceFX.isEmpty() || level == null) {
            return;
        }
        RandomSource rand = level.getRandom();
        Iterator<Map.Entry<BlockPos, Integer>> it = clientSourceFX.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<BlockPos, Integer> entry = it.next();
            if (entry.getValue() <= 0) {
                it.remove();
                continue;
            }
            BlockPos loc = entry.getKey();
            if (level.getBlockEntity(loc) instanceof BlockEntityPedestal pedestal) {
                ItemStack stack = pedestal.getItem();
                if (!stack.isEmpty()) {
                    spawnPullFX(rand, loc, stack);
                }
                entry.setValue(entry.getValue() - 1);
            } else {
                entry.setValue(0);
            }
        }
    }

    private void spawnPullFX(RandomSource rand, BlockPos loc, ItemStack stack) {
        Vec3 goal = new Vec3(worldPosition.getX() + 0.5, worldPosition.getY() - 0.5, worldPosition.getZ() + 0.5);
        if (rand.nextInt(CLIENT_SPARKLE_ODDS) == 0) {
            float red = MatrixPullParticleMath.sparkleRed(rand.nextFloat());
            float blue = MatrixPullParticleMath.sparkleBlue(rand.nextFloat());
            level.addParticle(
                    new BoreSparkleParticleOptions(goal.x, goal.y, goal.z, red, SPARKLE_GREEN, blue),
                    loc.getX() + rand.nextDouble(),
                    loc.getY() + 1.0 + rand.nextDouble(),
                    loc.getZ() + rand.nextDouble(),
                    0.0,
                    0.0,
                    0.0);
            return;
        }
        ItemStack template = stack.copyWithCount(1);
        if (stack.getItem() instanceof BlockItem) {
            for (int a = 0; a < CLIENT_SOURCE_BASE_COUNT; a++) {
                level.addParticle(
                        new InfusionCrumbsParticleOptions(template, goal.x, goal.y, goal.z, 0.0, 0.0, 0.0),
                        loc.getX() + rand.nextDouble(),
                        loc.getY() + 1.0 + rand.nextDouble(),
                        loc.getZ() + rand.nextDouble(),
                        0.0,
                        0.0,
                        0.0);
            }
        } else {
            for (int a = 0; a < CLIENT_SOURCE_BASE_COUNT; a++) {
                Vec3 start = MatrixPullParticleMath.nonBlockItemStart(
                        loc, rand.nextDouble(), rand.nextDouble(), rand.nextDouble());
                level.addParticle(
                        new InfusionCrumbsParticleOptions(
                                template,
                                goal.x,
                                goal.y,
                                goal.z,
                                rand.nextGaussian() * CRUMB_ITEM_KICK,
                                rand.nextGaussian() * CRUMB_ITEM_KICK,
                                rand.nextGaussian() * CRUMB_ITEM_KICK),
                        start.x,
                        start.y,
                        start.z,
                        0.0,
                        0.0,
                        0.0);
            }
        }
    }

    @Override
    protected void saveAdditional(CompoundTag output, HolderLookup.Provider registries) {
        super.saveAdditional(output, registries);
        output.putBoolean("Active", active);
        if (active && activeSince >= 0) output.putLong("ActiveSince", activeSince);
        output.putFloat("Stability", stability);
        output.putFloat("Replenish", stabilityReplenish);
        if (job != null) {
            TTNbt.store(output, "Job", InfusionCraftJob.CODEC, registries, job);
            if (craftStartedAt >= 0) output.putLong("CraftStartedAt", craftStartedAt);
        }
    }

    @Override
    protected void loadAdditional(CompoundTag input, HolderLookup.Provider registries) {
        super.loadAdditional(input, registries);
        active = (input.contains("Active") ? input.getBoolean("Active") : false);
        activeSince = input.contains("ActiveSince") ? input.getLong("ActiveSince") : -1L;
        stability = (input.contains("Stability") ? input.getFloat("Stability") : 0.0F);
        stabilityReplenish = (input.contains("Replenish") ? input.getFloat("Replenish") : 0.0F);
        job = TTNbt.read(input, "Job", InfusionCraftJob.CODEC, registries).orElse(null);
        craftStartedAt = input.contains("CraftStartedAt") ? input.getLong("CraftStartedAt") : -1L;
        if (!receivedAnimationState) {
            receivedAnimationState = true;
            restoreClientAnimation = true;
        }
    }
}

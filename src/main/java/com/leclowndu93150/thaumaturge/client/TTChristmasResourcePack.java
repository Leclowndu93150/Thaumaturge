package com.leclowndu93150.thaumaturge.client;

import com.leclowndu93150.thaumaturge.TTIds;
import com.leclowndu93150.thaumaturge.Thaumaturge;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.Month;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.client.event.RegisterClientReloadListenersEvent;
import net.neoforged.neoforge.event.AddPackFindersEvent;
import net.neoforged.neoforge.resource.ResourcePackLoader;

/**
 * Offers the bundled Christmas textures as a resource pack on the days vanilla shows its Christmas chests. The pack
 * starts enabled, and stays off for the rest of that Christmas once the player disables it. Outside those days it is
 * not listed at all.
 */
@EventBusSubscriber(modid = TTIds.MODID, value = Dist.CLIENT)
public final class TTChristmasResourcePack {
    private static final ResourceLocation LOCATION = TTIds.rl("resourcepacks/thaumaturge_christmas");
    /** The id {@link AddPackFindersEvent#addPackFinders} gives the pack. */
    private static final String PACK_ID = "mod/" + LOCATION;

    private static final LocalDate TODAY = LocalDate.now();
    private static final boolean IS_CHRISTMAS =
            TODAY.getMonth() == Month.DECEMBER && TODAY.getDayOfMonth() >= 24 && TODAY.getDayOfMonth() <= 26;

    private TTChristmasResourcePack() {}

    @SubscribeEvent
    public static void onAddPackFinders(AddPackFindersEvent event) {
        if (event.getPackType() != PackType.CLIENT_RESOURCES) {
            return;
        }
        // Comment out for testing.
        if (!IS_CHRISTMAS) return;

        event.addPackFinders(
                LOCATION,
                PackType.CLIENT_RESOURCES,
                Component.literal("Thaumaturge Christmas"),
                PackSource.BUILT_IN,
                false,
                Pack.Position.TOP);

        if (IS_CHRISTMAS && !isDisabledThisYear()) {
            enable();
        }
    }

    @SubscribeEvent
    public static void onRegisterReloadListeners(RegisterClientReloadListenersEvent event) {
        if (IS_CHRISTMAS) {
            // Changing the enabled packs always reloads resources, so this sees the player turning the pack on or off.
            event.registerReloadListener((ResourceManagerReloadListener) manager -> rememberChoice());
        }
    }

    /** Runs after options.txt is read but before the game applies the pack selection stored in it. */
    private static void enable() {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft == null) {
            return;
        }
        List<String> selected = minecraft.options.resourcePacks;
        if (selected.contains(PACK_ID)) {
            return;
        }
        // Until the player first changes their packs this list is empty, and the game would put the mod's own
        // resources above ours. Later entries win, so list them first.
        if (!selected.contains(ResourcePackLoader.MOD_RESOURCES_ID)) {
            selected.add(ResourcePackLoader.MOD_RESOURCES_ID);
        }
        selected.add(PACK_ID);
    }

    private static void rememberChoice() {
        boolean enabled = Minecraft.getInstance()
                .getResourcePackRepository()
                .getSelectedIds()
                .contains(PACK_ID);
        Path file = disabledYearFile();
        try {
            if (enabled) {
                Files.deleteIfExists(file);
            } else {
                Files.createDirectories(file.getParent());
                Files.writeString(file, String.valueOf(TODAY.getYear()));
            }
        } catch (IOException e) {
            Thaumaturge.LOGGER.error("Failed to save the Christmas resource pack choice to {}", file, e);
        }
    }

    private static boolean isDisabledThisYear() {
        Path file = disabledYearFile();
        try {
            return Files.exists(file) && Files.readString(file).trim().equals(String.valueOf(TODAY.getYear()));
        } catch (IOException e) {
            Thaumaturge.LOGGER.error("Failed to read the Christmas resource pack choice from {}", file, e);
            return false;
        }
    }

    private static Path disabledYearFile() {
        return FMLPaths.CONFIGDIR.get().resolve("thaumaturge").resolve("christmas_pack_disabled.txt");
    }
}

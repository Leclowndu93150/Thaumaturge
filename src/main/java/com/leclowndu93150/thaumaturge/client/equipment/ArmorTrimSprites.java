package com.leclowndu93150.thaumaturge.client.equipment;

import com.leclowndu93150.thaumaturge.api.items.trim.TTTrimPatterns;
import java.util.Optional;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.armortrim.TrimMaterial;

public final class ArmorTrimSprites {
    private static final String TRIM_TEXTURE_ROOT = "trims/entity/";
    private static final ResourceLocation MODELLED_FALLBACK = TTTrimPatterns.ARCANE.location();

    private ArmorTrimSprites() {}

    public static Optional<TextureAtlasSprite> find(TextureAtlas armorTrimAtlas, ArmorTrimSpriteKey key) {
        Optional<ResourceKey<ArmorMaterial>> armorMaterial = key.armorMaterial().unwrapKey();
        if (armorMaterial.isEmpty()) {
            return Optional.empty();
        }
        TrimMaterial material = key.trim().material().value();
        String suffix = material.overrideArmorMaterials().getOrDefault(key.armorMaterial(), material.assetName());
        String root = TRIM_TEXTURE_ROOT + armorMaterial.get().location().getPath() + "/";
        Optional<TextureAtlasSprite> sprite =
                sprite(armorTrimAtlas, key.trim().pattern().value().assetId(), root, suffix);
        return sprite.isPresent() || !key.modelled() ? sprite : sprite(armorTrimAtlas, MODELLED_FALLBACK, root, suffix);
    }

    private static Optional<TextureAtlasSprite> sprite(
            TextureAtlas armorTrimAtlas, ResourceLocation pattern, String root, String suffix) {
        TextureAtlasSprite sprite = armorTrimAtlas.getSprite(pattern.withPath(path -> root + path + "_" + suffix));
        return sprite.contents().name().equals(MissingTextureAtlasSprite.getLocation())
                ? Optional.empty()
                : Optional.of(sprite);
    }
}

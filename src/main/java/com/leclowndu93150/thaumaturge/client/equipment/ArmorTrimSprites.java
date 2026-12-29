package com.leclowndu93150.thaumaturge.client.equipment;

import com.leclowndu93150.thaumaturge.api.items.trim.TTTrimPatterns;
import java.util.Optional;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.equipment.trim.ArmorTrim;

public final class ArmorTrimSprites {
    private static final String TRIM_TEXTURE_ROOT = "trims/entity/";
    private static final Identifier MODELLED_FALLBACK = TTTrimPatterns.ARCANE.identifier();

    private ArmorTrimSprites() {}

    public static Optional<TextureAtlasSprite> find(TextureAtlas armorTrimAtlas, ArmorTrimSpriteKey key) {
        ArmorTrim trim = key.trim();
        String root = TRIM_TEXTURE_ROOT + key.equipmentAsset().identifier().getPath();
        Optional<TextureAtlasSprite> sprite = sprite(armorTrimAtlas, trim.layerAssetId(root, key.equipmentAsset()));
        if (sprite.isPresent() || !key.modelled()) {
            return sprite;
        }
        String suffix = trim.material().value().assets().assetId(key.equipmentAsset()).suffix();
        return sprite(armorTrimAtlas, MODELLED_FALLBACK.withPath(path -> root + "/" + path + "_" + suffix));
    }

    private static Optional<TextureAtlasSprite> sprite(TextureAtlas armorTrimAtlas, Identifier spriteId) {
        TextureAtlasSprite sprite = armorTrimAtlas.getSprite(spriteId);
        return sprite.contents().name().equals(MissingTextureAtlasSprite.getLocation()) ? Optional.empty() : Optional.of(sprite);
    }
}

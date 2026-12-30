package com.leclowndu93150.thaumaturge.api.research;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.resources.ResourceLocation;

/**
 * Icon shown on a research entry's node in the Thaumonomicon. An icon is a full texture path,
 * an item identifier, or a spell part reference; entries may declare several icons, which
 * the browser cycles through while the node is visible.
 *
 * <p>The serialized form is a single string. Strings prefixed with {@code focus:} name a spell
 * part whose tinted icon is rendered; strings ending in {@code .png} are treated as
 * texture paths; anything else is treated as an item identifier, matching the legacy research
 * JSON convention. An item whose look depends on its data components is written as an object with an {@code id} and a
 * {@code components} field, the way an item stack is.
 *
 * @param id the texture path, item identifier, or spell part identifier
 * @param kind how {@link #id} is resolved when the icon is rendered
 * @param components the data components applied to an {@link Kind#ITEM} icon, empty for every other kind
 * @since 1.0.0
 */
public record ResearchIcon(ResourceLocation id, Kind kind, DataComponentPatch components) {
    private static final Codec<ResearchIcon> STRING_CODEC =
            Codec.STRING.xmap(ResearchIcon::parse, ResearchIcon::serialize);
    private static final Codec<ResearchIcon> ITEM_CODEC = RecordCodecBuilder.create(i -> i.group(
                    ResourceLocation.CODEC.fieldOf("id").forGetter(ResearchIcon::id),
                    DataComponentPatch.CODEC
                            .optionalFieldOf("components", DataComponentPatch.EMPTY)
                            .forGetter(ResearchIcon::components))
            .apply(i, ResearchIcon::ofItem));

    /**
     * Codec accepting either a string, using the {@code focus:} prefix and {@code .png} suffix conventions, or an object with an
     * item {@code id} and its {@code components}. Icons without components are written as strings.
     */
    public static final Codec<ResearchIcon> CODEC = Codec.either(STRING_CODEC, ITEM_CODEC)
            .xmap(Either::unwrap, icon -> icon.components.isEmpty() ? Either.left(icon) : Either.right(icon));

    /**
     * Creates an icon without data components.
     *
     * @param id the texture path, item identifier, or spell part identifier
     * @param kind how {@code id} is resolved when the icon is rendered
     */
    public ResearchIcon(ResourceLocation id, Kind kind) {
        this(id, kind, DataComponentPatch.EMPTY);
    }

    /** How a research icon's identifier is resolved. */
    public enum Kind {
        /** {@link ResearchIcon#id()} names an item. */
        ITEM,
        /** {@link ResearchIcon#id()} is a full texture path. */
        TEXTURE,
        /** {@link ResearchIcon#id()} names a spell part from the {@code thaumaturge:spell_part} registry. */
        FOCUS
    }

    /**
     * Creates a texture icon.
     *
     * @param id the full texture path, e.g. {@code thaumaturge:textures/research/r_wisp.png}
     * @return the icon
     */
    public static ResearchIcon ofTexture(ResourceLocation id) {
        return new ResearchIcon(id, Kind.TEXTURE);
    }

    /**
     * Creates an item icon.
     *
     * @param id the item identifier
     * @return the icon
     */
    public static ResearchIcon ofItem(ResourceLocation id) {
        return new ResearchIcon(id, Kind.ITEM);
    }

    /**
     * Creates an item icon with data components.
     *
     * @param id the item identifier
     * @param components the data components applied to the rendered item
     * @return the icon
     * @since 1.2.0
     */
    public static ResearchIcon ofItem(ResourceLocation id, DataComponentPatch components) {
        return new ResearchIcon(id, Kind.ITEM, components);
    }

    /**
     * Creates a spell part icon.
     *
     * @param id the spell part identifier
     * @return the icon
     */
    public static ResearchIcon ofFocus(ResourceLocation id) {
        return new ResearchIcon(id, Kind.FOCUS);
    }

    /**
     * Returns whether this icon is a raw texture.
     *
     * @return {@code true} when {@link #kind()} is {@link Kind#TEXTURE}
     */
    public boolean texture() {
        return kind == Kind.TEXTURE;
    }

    private static ResearchIcon parse(String value) {
        if (value.startsWith("focus:")) {
            return ofFocus(ResourceLocation.parse(value.substring("focus:".length())));
        }
        ResourceLocation id = ResourceLocation.parse(value);
        return new ResearchIcon(id, id.getPath().endsWith(".png") ? Kind.TEXTURE : Kind.ITEM);
    }

    private static String serialize(ResearchIcon icon) {
        return icon.kind == Kind.FOCUS ? "focus:" + icon.id : icon.id.toString();
    }
}

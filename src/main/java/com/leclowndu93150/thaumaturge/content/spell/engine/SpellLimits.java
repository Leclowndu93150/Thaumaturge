package com.leclowndu93150.thaumaturge.content.spell.engine;

import com.leclowndu93150.thaumaturge.api.spell.Spell;
import com.leclowndu93150.thaumaturge.api.spell.SpellNode;
import com.leclowndu93150.thaumaturge.api.spell.Spells;
import com.leclowndu93150.thaumaturge.api.spell.part.SpellPart;
import com.leclowndu93150.thaumaturge.api.spell.part.SpellPartKind;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceKey;
import org.jspecify.annotations.Nullable;

public final class SpellLimits {
    private SpellLimits() {}

    public static Trimmed trim(Spell spell, HolderLookup.Provider registries) {
        Trimmer trimmer = new Trimmer(registries);
        List<SpellNode> kept = trimmer.keep(spell.root().children());
        return trimmer.ignored.isEmpty()
                ? new Trimmed(spell, List.of())
                : new Trimmed(spell.withRoot(spell.root().withChildren(kept)), trimmer.ignored);
    }

    static boolean spreadsAim(SpellNode spreader, HolderLookup.Provider registries) {
        return spreader.children().stream().allMatch(child -> reachesAim(child, registries));
    }

    private static boolean reachesAim(SpellNode node, HolderLookup.Provider registries) {
        Optional<SpellPart> part = Spells.part(registries, node.part());
        if (part.isEmpty() || part.get().kind() == SpellPartKind.EFFECT) {
            return false;
        }
        return part.get().kind() == SpellPartKind.DELIVERY
                ? part.get().behavior().aimed()
                : spreadsAim(node, registries);
    }

    public record Trimmed(Spell spell, List<ResourceKey<SpellPart>> ignored) {
        public Trimmed {
            ignored = List.copyOf(ignored);
        }
    }

    private static final class Trimmer {
        private final HolderLookup.Provider registries;
        private final Map<ResourceKey<SpellPart>, Integer> uses = new HashMap<>();
        private final List<ResourceKey<SpellPart>> ignored = new ArrayList<>();
        private @Nullable ResourceKey<SpellPart> spreader;

        private Trimmer(HolderLookup.Provider registries) {
            this.registries = registries;
        }

        private List<SpellNode> keep(List<SpellNode> nodes) {
            List<SpellNode> kept = new ArrayList<>(nodes.size());
            for (SpellNode node : nodes) {
                boolean surplus = isSurplus(node);
                if (surplus && !ignored.contains(node.part())) {
                    ignored.add(node.part());
                }
                List<SpellNode> children = keep(node.children());
                if (surplus) {
                    kept.addAll(children);
                } else {
                    kept.add(node.withChildren(children));
                }
            }
            return kept;
        }

        private boolean isSurplus(SpellNode node) {
            Optional<SpellPart> found = Spells.part(registries, node.part());
            if (found.isEmpty() || found.get().kind() != SpellPartKind.MODIFIER) {
                return false;
            }
            SpellPart part = found.get();
            if (part.behavior().spreads()) {
                if (spreader != null && !spreader.equals(node.part()) || !spreadsAim(node, registries)) {
                    return true;
                }
                spreader = node.part();
            }
            int count = uses.merge(node.part(), 1, Integer::sum);
            return part.maxPerSpell() > 0 && count > part.maxPerSpell();
        }
    }
}

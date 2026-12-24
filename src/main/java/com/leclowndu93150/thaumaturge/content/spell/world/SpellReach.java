package com.leclowndu93150.thaumaturge.content.spell.world;

import com.leclowndu93150.thaumaturge.api.spell.SpellNode;
import com.leclowndu93150.thaumaturge.api.spell.Spells;
import com.leclowndu93150.thaumaturge.api.spell.cast.CastContext;
import com.leclowndu93150.thaumaturge.api.spell.part.SpellPart;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.level.ClipContext;

public final class SpellReach {
    private SpellReach() {}

    public static ClipContext.Block stoppedBy(CastContext ctx) {
        return stoppedBy(ctx.registries(), ctx.node().children());
    }

    public static ClipContext.Block stoppedBy(HolderLookup.Provider registries, List<SpellNode> roots) {
        Deque<SpellNode> open = new ArrayDeque<>(roots);
        while (!open.isEmpty()) {
            SpellNode node = open.poll();
            open.addAll(node.children());
            SpellPart part = Spells.part(registries, node.part()).orElse(null);
            if (part != null
                    && part.behavior()
                            .reachesSoftBlocks(registries, part.aspect().resolve(node.aspect(), registries))) {
                return ClipContext.Block.OUTLINE;
            }
        }
        return ClipContext.Block.COLLIDER;
    }
}

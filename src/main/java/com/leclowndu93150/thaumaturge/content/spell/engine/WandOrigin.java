package com.leclowndu93150.thaumaturge.content.spell.engine;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

record WandOrigin(Player caster, Vec3 position, Vec3 tip) {
}

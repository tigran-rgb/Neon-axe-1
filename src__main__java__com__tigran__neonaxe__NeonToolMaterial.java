package com.tigran.neonaxe;

import net.minecraft.item.ToolMaterial;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.ItemTags;

public class NeonToolMaterial {
	// incorrectBlocksForDrops, durability, mining speed, attack damage bonus, enchantability, repair tag
	// Attack damage bonus = 0: the whole damage is set in ModItems (19 + 1 base = 20).
	public static final ToolMaterial NEON = new ToolMaterial(
			BlockTags.INCORRECT_FOR_NETHERITE_TOOL,
			2031,
			9.0f,
			0.0f,
			15,
			ItemTags.NETHERITE_TOOL_MATERIALS
	);
}

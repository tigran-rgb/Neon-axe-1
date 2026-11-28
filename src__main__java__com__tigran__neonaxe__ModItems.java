package com.tigran.neonaxe;

import net.minecraft.item.AxeItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class ModItems {
	/**
	 * Damage: the player has 1 base damage, so the attack damage value is 19 -> 20 total (10 hearts).
	 * Cooldown: attack speed = 4.0 + modifier. Modifier -3.5 -> speed 0.5 -> full recharge in 2 seconds.
	 * Extends AxeItem, so it chops/strips wood, breaks logs quickly and disables shields on hit.
	 */
	public static final Item NEON_FIRE_AXE = register("neon_fire_axe",
			new AxeItem(NeonToolMaterial.NEON, 19.0f, -3.5f,
					new Item.Settings().registryKey(key("neon_fire_axe")).fireproof()));

	private static RegistryKey<Item> key(String name) {
		return RegistryKey.of(RegistryKeys.ITEM, Identifier.of(NeonAxeMod.MOD_ID, name));
	}

	private static Item register(String name, Item item) {
		return Registry.register(Registries.ITEM, Identifier.of(NeonAxeMod.MOD_ID, name), item);
	}

	public static void register() {
		// Loads the class so the item gets registered.
	}
}

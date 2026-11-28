package com.tigran.neonaxe;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.ItemGroups;

public class NeonAxeMod implements ModInitializer {
	public static final String MOD_ID = "neonaxe";

	@Override
	public void onInitialize() {
		ModItems.register();
		ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT)
				.register(entries -> entries.add(ModItems.NEON_FIRE_AXE));
		ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS)
				.register(entries -> entries.add(ModItems.NEON_FIRE_AXE));
	}
}

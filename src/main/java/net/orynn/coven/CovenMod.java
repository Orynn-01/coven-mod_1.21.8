package net.orynn.coven;

import net.fabricmc.api.ModInitializer;

import net.orynn.coven.block.ModBlocks;
import net.orynn.coven.item.ModItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CovenMod implements ModInitializer {
	public static final String MOD_ID = "coven";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItems.registerModItems();
		ModBlocks.registerModBlocks();
	}
}
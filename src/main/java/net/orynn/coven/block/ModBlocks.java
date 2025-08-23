package net.orynn.coven.block;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import net.orynn.coven.CovenMod;

public class ModBlocks {

    // Define the block with proper settings
    public static final Block PALE_PUMPKIN = registerBlock(
            "pale_pumpkin",
            AbstractBlock.Settings.create()
                    .strength(1.0F)
                    .sounds(BlockSoundGroup.WOOD)
    );

    // Register block with a registry key so the ID is set on construction
    private static Block registerBlock(String name, AbstractBlock.Settings settings) {
        RegistryKey<Block> blockKey = RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(CovenMod.MOD_ID, name));
        Block block = new Block(settings.registryKey(blockKey));

        registerBlockItem(blockKey, block);

        return Registry.register(Registries.BLOCK, blockKey, block);
    }

    // Register the BlockItem with a matching item registry key
    private static void registerBlockItem(RegistryKey<Block> blockKey, Block block) {
        Identifier id = blockKey.getValue();
        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, id);

        Registry.register(
                Registries.ITEM,
                itemKey,
                new BlockItem(block, new Item.Settings().registryKey(itemKey))
        );
    }

    public static void registerModBlocks() {
        CovenMod.LOGGER.info("Registering Mod Blocks for " + CovenMod.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(entries -> {
            entries.add(ModBlocks.PALE_PUMPKIN);
        });
    }
}

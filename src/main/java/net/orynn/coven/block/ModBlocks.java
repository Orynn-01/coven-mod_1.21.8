// src/main/java/net/orynn/coven/block/ModBlocks.java
package net.orynn.coven.block;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.FlowerBlock;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.orynn.coven.CovenMod;

import java.util.function.Function;

public class ModBlocks {

    public static final Block PALE_PUMPKIN = registerBlock("pale_pumpkin",
            key -> new Block(
                    AbstractBlock.Settings.copy(Blocks.PUMPKIN).registryKey(key)
            ));

    public static final Block WISP_WEED = registerBlock("wisp_weed",
            key -> new FlowerBlock(
                    StatusEffects.GLOWING,  // stew effect
                    0,                      // effect duration (default, like vanilla flowers)
                    AbstractBlock.Settings.copy(Blocks.DANDELION)
                            .noCollision()
                            .breakInstantly()
                            .registryKey(key)
            ));

    private static Block registerBlock(String name, Function<RegistryKey<Block>, Block> blockFactory) {
        RegistryKey<Block> blockKey = RegistryKey.of(RegistryKeys.BLOCK, Identifier.of(CovenMod.MOD_ID, name));
        Block block = blockFactory.apply(blockKey);
        registerBlockItem(blockKey, block);
        return Registry.register(Registries.BLOCK, blockKey, block);
    }

    private static void registerBlockItem(RegistryKey<Block> blockKey, Block block) {
        Identifier id = blockKey.getValue();
        RegistryKey<Item> itemKey = RegistryKey.of(RegistryKeys.ITEM, id);
        Registry.register(Registries.ITEM, itemKey, new BlockItem(block, new Item.Settings().registryKey(itemKey)));
    }

    public static void registerModBlocks() {
        CovenMod.LOGGER.info("Registering Mod Blocks for " + CovenMod.MOD_ID);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(entries -> {
            entries.add(PALE_PUMPKIN);
            entries.add(WISP_WEED);
        });
    }
}

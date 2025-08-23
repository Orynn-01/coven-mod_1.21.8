package net.orynn.coven.item;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.orynn.coven.CovenMod;

public class ModItems {
    public static final Item PALLID_APPLE=registerItem("pallid_apple",new Item(new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(CovenMod.MOD_ID,"pallid_apple")))));
    public static final Item PALE_PUMPKIN_PIE=registerItem("pale_pumpkin_pie",new Item(new Item.Settings().registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(CovenMod.MOD_ID,"pale_pumpkin_pie")))));

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(CovenMod.MOD_ID, name), item);
    }

    public static void registerModItems() {
        CovenMod.LOGGER.info("Registering Mod Items for " + CovenMod.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(fabricItemGroupEntries -> {
            fabricItemGroupEntries.add(PALLID_APPLE);
            fabricItemGroupEntries.add(PALE_PUMPKIN_PIE);
        });
    }
}

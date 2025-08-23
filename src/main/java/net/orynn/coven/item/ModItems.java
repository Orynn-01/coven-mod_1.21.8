// src/main/java/net/orynn/coven/item/ModItems.java
package net.orynn.coven.item;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ConsumableComponent;
import net.minecraft.component.type.ConsumableComponents;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.consume.ApplyEffectsConsumeEffect;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import net.orynn.coven.CovenMod;

public class ModItems {
    private static final ConsumableComponent PALLID_APPLE_CONSUMABLE =
            ConsumableComponents.food()
                    .consumeEffect(new ApplyEffectsConsumeEffect(new StatusEffectInstance(StatusEffects.NAUSEA, 120, 3), 1.0f))
                    .build();

    public static final Item PALLID_APPLE = registerItem("pallid_apple",
            new Item(new Item.Settings()
                    .component(DataComponentTypes.FOOD, ModFoodComponents.PALLID_APPLE)
                    .component(DataComponentTypes.CONSUMABLE, PALLID_APPLE_CONSUMABLE)
                    .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(CovenMod.MOD_ID, "pallid_apple")))
            ));

    public static final Item PALE_PUMPKIN_PIE = registerItem("pale_pumpkin_pie",
            new Item(new Item.Settings()
                    .component(DataComponentTypes.FOOD, ModFoodComponents.PALE_PUMPKIN_PIE)
                    .component(DataComponentTypes.CONSUMABLE, ConsumableComponents.food().build())
                    .registryKey(RegistryKey.of(RegistryKeys.ITEM, Identifier.of(CovenMod.MOD_ID, "pale_pumpkin_pie")))
            ));

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(CovenMod.MOD_ID, name), item);
    }

    public static void registerModItems() {
        CovenMod.LOGGER.info("Registering Mod Items for " + CovenMod.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FOOD_AND_DRINK).register(entries -> {
            entries.add(PALLID_APPLE);
            entries.add(PALE_PUMPKIN_PIE);
        });
    }
}

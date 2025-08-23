// src/main/java/net/orynn/coven/item/ModFoodComponents.java
package net.orynn.coven.item;

import net.minecraft.component.type.FoodComponent;

public class ModFoodComponents {
    public static final FoodComponent PALE_PUMPKIN_PIE = new FoodComponent.Builder()
            .nutrition(8)
            .saturationModifier(0.3f)
            .build();

    public static final FoodComponent PALLID_APPLE = new FoodComponent.Builder()
            .nutrition(4)
            .saturationModifier(0.3f)
            .build();
}

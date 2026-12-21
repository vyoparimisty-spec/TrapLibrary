
package com.nanu.traplibrary;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;

public class TrapLibraryItems {

    public static final ResourceKey<Item> BLUEPRINT_WAND_KEY =
        ResourceKey.create(
            Registries.ITEM,
            Identifier.fromNamespaceAndPath("traplibrary", "blueprint_wand")
        );

    public static final Item BLUEPRINT_WAND = Registry.register(
        BuiltInRegistries.ITEM,
        BLUEPRINT_WAND_KEY,
        new Item(new Item.Properties().setId(BLUEPRINT_WAND_KEY))
    );

    public static void initialize() {
    }
}

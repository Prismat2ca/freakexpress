

package me.prismatica.freakexpress.item;


import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModItems {



    private static Item registerItem(String name, Item item) {
        return (Item)Registry.register(Registries.ITEM, Identifier.of("freakexpress", name), item);
    }
    public static void registerModItems() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register((ItemGroupEvents.ModifyEntries)(entries) -> {

        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register((ItemGroupEvents.ModifyEntries)(entries) -> {


        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register((ItemGroupEvents.ModifyEntries)(entries) -> {


               });
    }


    static {


    }
}

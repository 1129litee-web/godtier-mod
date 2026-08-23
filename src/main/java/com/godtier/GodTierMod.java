package com.godtier;

import com.godtier.item.ModItems;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.world.item.CreativeModeTabs;

public class GodTierMod implements ModInitializer {

    public static final String MOD_ID = "godtier";

    @Override
    public void onInitialize() {
        ModItems.init();

        // Add all our gear to the vanilla Combat / Tools tabs
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COMBAT).register(entries -> {
            entries.accept(ModItems.GOD_SWORD);
            entries.accept(ModItems.GOD_HELMET);
            entries.accept(ModItems.GOD_CHESTPLATE);
            entries.accept(ModItems.GOD_LEGGINGS);
            entries.accept(ModItems.GOD_BOOTS);
        });

        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES).register(entries -> {
            entries.accept(ModItems.GOD_PICKAXE);
            entries.accept(ModItems.GOD_AXE);
            entries.accept(ModItems.GOD_SHOVEL);
            entries.accept(ModItems.GOD_HOE);
        });
    }
}

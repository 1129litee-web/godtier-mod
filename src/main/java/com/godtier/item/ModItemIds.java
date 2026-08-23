package com.godtier.item;

import com.godtier.GodTierMod;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Identifier;
import net.minecraft.world.item.Item;

public class ModItemIds {

    public static final ResourceKey<Item> GOD_SWORD = create("god_sword");
    public static final ResourceKey<Item> GOD_PICKAXE = create("god_pickaxe");
    public static final ResourceKey<Item> GOD_AXE = create("god_axe");
    public static final ResourceKey<Item> GOD_SHOVEL = create("god_shovel");
    public static final ResourceKey<Item> GOD_HOE = create("god_hoe");

    public static final ResourceKey<Item> GOD_HELMET = create("god_helmet");
    public static final ResourceKey<Item> GOD_CHESTPLATE = create("god_chestplate");
    public static final ResourceKey<Item> GOD_LEGGINGS = create("god_leggings");
    public static final ResourceKey<Item> GOD_BOOTS = create("god_boots");

    private static ResourceKey<Item> create(String path) {
        return ResourceKey.create(BuiltInRegistries.ITEM.key(),
                Identifier.fromNamespaceAndPath(GodTierMod.MOD_ID, path));
    }
}

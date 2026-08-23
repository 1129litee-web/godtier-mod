package com.godtier.item;

import com.godtier.item.armor.GodTierArmorMaterial;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.Unbreakable;

import java.util.function.Function;

public class ModItems {

    // === Tools & weapon ===

    public static final Item GOD_SWORD = register(
            ModItemIds.GOD_SWORD,
            Item::new,
            new Item.Properties()
                    .sword(GodTierMaterials.GODTIER_TOOL_MATERIAL, 12f, -1.5f)
                    .component(DataComponents.UNBREAKABLE, new Unbreakable(false))
    );

    public static final Item GOD_PICKAXE = register(
            ModItemIds.GOD_PICKAXE,
            props -> new GodPickaxeItem(GodTierMaterials.GODTIER_TOOL_MATERIAL, 6.0F, -2.8F, props),
            new Item.Properties()
                    .pickaxe(GodTierMaterials.GODTIER_TOOL_MATERIAL, 6.0F, -2.8F)
                    .component(DataComponents.UNBREAKABLE, new Unbreakable(false))
    );

    public static final Item GOD_AXE = register(
            ModItemIds.GOD_AXE,
            props -> new GodAxeItem(GodTierMaterials.GODTIER_TOOL_MATERIAL, 8.0F, -3.0F, props),
            new Item.Properties()
                    .axe(GodTierMaterials.GODTIER_TOOL_MATERIAL, 8.0F, -3.0F)
                    .component(DataComponents.UNBREAKABLE, new Unbreakable(false))
    );

    public static final Item GOD_SHOVEL = register(
            ModItemIds.GOD_SHOVEL,
            props -> new GodShovelItem(GodTierMaterials.GODTIER_TOOL_MATERIAL, 5.0F, -3.0F, props),
            new Item.Properties()
                    .shovel(GodTierMaterials.GODTIER_TOOL_MATERIAL, 5.0F, -3.0F)
                    .component(DataComponents.UNBREAKABLE, new Unbreakable(false))
    );

    public static final Item GOD_HOE = register(
            ModItemIds.GOD_HOE,
            props -> new GodHoeItem(GodTierMaterials.GODTIER_TOOL_MATERIAL, 0.0F, -3.0F, props),
            new Item.Properties()
                    .hoe(GodTierMaterials.GODTIER_TOOL_MATERIAL, 0.0F, -3.0F)
                    .component(DataComponents.UNBREAKABLE, new Unbreakable(false))
    );

    // === Armor ===

    public static final Item GOD_HELMET = register(
            ModItemIds.GOD_HELMET,
            Item::new,
            new Item.Properties()
                    .humanoidArmor(GodTierArmorMaterial.INSTANCE, ArmorType.HELMET)
                    .durability(ArmorType.HELMET.getDurability(GodTierArmorMaterial.BASE_DURABILITY))
                    .component(DataComponents.UNBREAKABLE, new Unbreakable(false))
    );

    public static final Item GOD_CHESTPLATE = register(
            ModItemIds.GOD_CHESTPLATE,
            Item::new,
            new Item.Properties()
                    .humanoidArmor(GodTierArmorMaterial.INSTANCE, ArmorType.CHESTPLATE)
                    .durability(ArmorType.CHESTPLATE.getDurability(GodTierArmorMaterial.BASE_DURABILITY))
                    .component(DataComponents.UNBREAKABLE, new Unbreakable(false))
    );

    public static final Item GOD_LEGGINGS = register(
            ModItemIds.GOD_LEGGINGS,
            Item::new,
            new Item.Properties()
                    .humanoidArmor(GodTierArmorMaterial.INSTANCE, ArmorType.LEGGINGS)
                    .durability(ArmorType.LEGGINGS.getDurability(GodTierArmorMaterial.BASE_DURABILITY))
                    .component(DataComponents.UNBREAKABLE, new Unbreakable(false))
    );

    public static final Item GOD_BOOTS = register(
            ModItemIds.GOD_BOOTS,
            Item::new,
            new Item.Properties()
                    .humanoidArmor(GodTierArmorMaterial.INSTANCE, ArmorType.BOOTS)
                    .durability(ArmorType.BOOTS.getDurability(GodTierArmorMaterial.BASE_DURABILITY))
                    .component(DataComponents.UNBREAKABLE, new Unbreakable(false))
    );

    private static Item register(ResourceKey<Item> key, Function<Item.Properties, Item> factory, Item.Properties properties) {
        Item item = factory.apply(properties.setId(key));
        Registry.register(BuiltInRegistries.ITEM, key, item);
        return item;
    }

    public static void init() {
        // Referencing this class triggers the static field registration above.
    }
}

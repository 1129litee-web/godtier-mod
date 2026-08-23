package com.godtier.item;

import com.godtier.GodTierMod;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.level.block.Block;
import net.minecraft.core.registries.Registries;

public class GodTierMaterials {

    // Items allowed to repair god-tier gear in an anvil
    public static final TagKey<Item> REPAIRS_GODTIER = TagKey.create(
            BuiltInRegistries.ITEM.key(),
            Identifier.fromNamespaceAndPath(GodTierMod.MOD_ID, "repairs_godtier")
    );

    // Blocks this tool CANNOT mine (leave empty in the tag JSON so it mines everything)
    public static final TagKey<Block> INCORRECT_FOR_GODTIER_TOOL = TagKey.create(
            Registries.BLOCK,
            Identifier.fromNamespaceAndPath(GodTierMod.MOD_ID, "incorrect_for_godtier_tool")
    );

    public static final ToolMaterial GODTIER_TOOL_MATERIAL = new ToolMaterial(
            INCORRECT_FOR_GODTIER_TOOL,
            2000,   // durability (irrelevant once marked Unbreakable, kept high as a fallback)
            15.0F,  // mining speed
            4.0F,   // attack damage bonus
            30,     // enchantment value
            REPAIRS_GODTIER
    );

    // Base durability armor pieces derive their per-slot value from
    public static final int ARMOR_BASE_DURABILITY = 60;
}

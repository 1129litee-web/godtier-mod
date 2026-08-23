package com.godtier.item.armor;

import com.godtier.GodTierMod;
import com.godtier.item.GodTierMaterials;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Identifier;
import net.minecraft.world.item.ArmorItem.Type;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.EnumMap;
import java.util.Map;

public class GodTierArmorMaterial {

    public static final int BASE_DURABILITY = GodTierMaterials.ARMOR_BASE_DURABILITY;

    // Defense value per armor slot -- these deliberately exceed Netherite
    private static final Map<Type, Integer> DEFENSE = new EnumMap<>(Type.class);
    static {
        DEFENSE.put(Type.HELMET, 5);
        DEFENSE.put(Type.CHESTPLATE, 10);
        DEFENSE.put(Type.LEGGINGS, 8);
        DEFENSE.put(Type.BOOTS, 5);
        DEFENSE.put(Type.BODY, 12); // wolf armor slot, included for completeness
    }

    public static final ArmorMaterial INSTANCE = new ArmorMaterial(
            30,                                   // toughness-adjacent enchantability-style value used internally
            DEFENSE,
            15,                                    // enchantment value
            Holder.direct((SoundEvent) SoundEvents.ARMOR_EQUIP_NETHERITE.value()),
            4.0F,                                  // toughness
            0.2F,                                  // knockback resistance
            GodTierMaterials.REPAIRS_GODTIER
    );
}

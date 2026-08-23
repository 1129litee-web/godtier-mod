package com.godtier.item;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.level.block.state.BlockState;

/**
 * A pickaxe that ignores block tags entirely: it mines every block in the
 * game at full "god tier" speed and always counts as the correct tool for
 * drops, regardless of what the block actually is.
 */
public class GodPickaxeItem extends PickaxeItem {

    private static final float GOD_SPEED = 100.0F;

    public GodPickaxeItem(ToolMaterial material, float attackDamage, float attackSpeed, Properties properties) {
        super(material, attackDamage, attackSpeed, properties);
    }

    @Override
    public float getDestroySpeed(ItemStack stack, BlockState state) {
        return GOD_SPEED;
    }

    @Override
    public boolean isCorrectToolForDrops(ItemStack stack, BlockState state) {
        return true;
    }
}

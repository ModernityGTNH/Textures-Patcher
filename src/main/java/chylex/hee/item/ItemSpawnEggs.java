package chylex.hee.item;

import net.minecraft.item.ItemMonsterPlacer;
import net.minecraft.item.ItemStack;


public class ItemSpawnEggs extends ItemMonsterPlacer {

    @Override
    public int getColorFromItemStack(ItemStack stack, int renderPass) {
        return 0xFFFFFF;
    }
}

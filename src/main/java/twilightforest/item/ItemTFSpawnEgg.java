package twilightforest.item;

import net.minecraft.item.ItemMonsterPlacer;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;


public class ItemTFSpawnEgg extends ItemMonsterPlacer {

    protected ItemTFSpawnEgg() {}

    @Override
    public int getColorFromItemStack(ItemStack stack, int renderPass) {
        return 0xFFFFFF;
    }

    @Override
    public IIcon getIconFromDamageForRenderPass(int damage, int pass) {
        return null;
    }
}

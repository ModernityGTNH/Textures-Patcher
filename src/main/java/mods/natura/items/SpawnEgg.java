package mods.natura.items;

import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;


public class SpawnEgg extends Item {

    @Override
    public void registerIcons(IIconRegister register) {}

    @Override
    public IIcon getIconFromDamageForRenderPass(int damage, int pass) {
        return null;
    }

    @Override
    public int getColorFromItemStack(ItemStack stack, int renderPass) {
        return 0xFFFFFF;
    }
}

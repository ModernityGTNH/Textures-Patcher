package binnie.botany.flower;

import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;

// compile-time stub for the Botany item; never shipped
public class ItemInsulatedTube extends Item {

    @Override
    public void registerIcons(IIconRegister register) {}

    @Override
    public int getColorFromItemStack(ItemStack stack, int renderPass) {
        return 0xFFFFFF;
    }

    @Override
    public IIcon getIcon(ItemStack stack, int pass) {
        return null;
    }
}

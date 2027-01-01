package com.texturespatcher.mixin;

import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.texturespatcher.patch.SpawnEggTextures;

// GT++ overrides the Forge getIcon(ItemStack, int) directly instead of going through getIconFromDamageForRenderPass
@Mixin(targets = "gtPlusPlus.core.item.general.spawn.ItemCustomSpawnEgg")
public abstract class MixinItemCustomSpawnEgg {

    @Inject(
        method = "getIcon(Lnet/minecraft/item/ItemStack;I)Lnet/minecraft/util/IIcon;",
        at = @At("HEAD"),
        cancellable = true,
        remap = false)
    private void texturespatcher$customSpawnEggIcon(ItemStack stack, int pass, CallbackInfoReturnable<IIcon> cir) {
        IIcon icon = SpawnEggTextures.iconForItem((Object) this, stack == null ? 0 : stack.getItemDamage());
        if (icon != null) {
            cir.setReturnValue(icon);
        }
    }
}

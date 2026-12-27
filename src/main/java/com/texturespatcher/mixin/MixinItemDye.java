package com.texturespatcher.mixin;

import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.item.Item;
import net.minecraft.item.ItemDye;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.texturespatcher.patch.GuiAdjustmentTextures;

@Mixin(ItemDye.class)
public abstract class MixinItemDye {

    @Inject(method = "registerIcons", at = @At("TAIL"))
    private void texturespatcher$registerGuiAdjustmentIcons(IIconRegister register, CallbackInfo ci) {
        GuiAdjustmentTextures.onRegisterIcons((Item) (Object) this, register);
    }
}

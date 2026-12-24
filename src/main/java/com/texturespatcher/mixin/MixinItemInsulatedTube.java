package com.texturespatcher.mixin;

import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.texturespatcher.patch.BotanyTubeTextures;

@Mixin(targets = "binnie.botany.flower.ItemInsulatedTube")
public abstract class MixinItemInsulatedTube {

    @Inject(method = "registerIcons", at = @At("TAIL"))
    private void texturespatcher$registerBotanyTubeIcons(IIconRegister register, CallbackInfo ci) {
        BotanyTubeTextures.onRegisterIcons(register);
    }

    @Inject(method = "getColorFromItemStack", at = @At("HEAD"), cancellable = true)
    private void texturespatcher$skipBotanyTubeTint(ItemStack stack, int pass, CallbackInfoReturnable<Integer> cir) {
        if (BotanyTubeTextures.isPatched(stack)) {
            cir.setReturnValue(0xFFFFFF);
        }
    }

    @Inject(
        method = "getIcon(Lnet/minecraft/item/ItemStack;I)Lnet/minecraft/util/IIcon;",
        at = @At("HEAD"),
        cancellable = true,
        remap = false)
    private void texturespatcher$botanyTubeIcon(ItemStack stack, int pass, CallbackInfoReturnable<IIcon> cir) {
        IIcon icon = BotanyTubeTextures.iconForStack(stack);
        if (icon != null) {
            cir.setReturnValue(icon);
        }
    }
}

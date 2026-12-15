package com.texturespatcher.mixin;

import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.texturespatcher.patch.JabbaBarrelTextures;

@Mixin(targets = "mcp.mobius.betterbarrels.common.blocks.BlockBarrel")
public class MixinBlockBarrel {

    @Inject(method = "registerBlockIcons", at = @At("TAIL"))
    private void texturespatcher$refreshJabbaBarrelSwitch(IIconRegister register, CallbackInfo ci) {
        JabbaBarrelTextures.onRegisterIcons();
    }

    @Inject(
        method = "getIcon(Lnet/minecraft/world/IBlockAccess;IIII)Lnet/minecraft/util/IIcon;",
        at = @At("HEAD"),
        cancellable = true)
    private void texturespatcher$jabbaBarrelFaceIcons(IBlockAccess world, int x, int y, int z, int side,
        CallbackInfoReturnable<IIcon> cir) {
        IIcon icon = JabbaBarrelTextures.worldIcon(world, x, y, z, side);
        if (icon != null) {
            cir.setReturnValue(icon);
        }
    }
}

package com.texturespatcher.mixin;

import net.minecraft.block.Block;
import net.minecraft.client.renderer.RenderBlocks;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.texturespatcher.patch.JabbaBarrelTextures;

@Mixin(targets = "mcp.mobius.betterbarrels.client.render.BlockBarrelRenderer")
public class MixinBlockBarrelRenderer {

    @Inject(method = "renderInventoryBlock", at = @At("HEAD"), cancellable = true, remap = false)
    private void texturespatcher$jabbaBarrelInventoryBlock(Block block, int metadata, int modelId, RenderBlocks renderer,
        CallbackInfo ci) {
        if (JabbaBarrelTextures.renderInventoryBlock(block, renderer)) {
            ci.cancel();
        }
    }

    @Redirect(
        method = "renderWorldBlock(Lnet/minecraft/world/IBlockAccess;IIILnet/minecraft/block/Block;ILnet/minecraft/client/renderer/RenderBlocks;)Z",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/RenderBlocks;renderStandardBlock(Lnet/minecraft/block/Block;III)Z"))
    private boolean texturespatcher$jabbaBarrelWorldBlock(RenderBlocks renderer, Block block, int x, int y, int z) {
        return JabbaBarrelTextures.renderWorldBlock(renderer, block, x, y, z);
    }
}

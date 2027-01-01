package com.texturespatcher.mixin;

import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.util.IIcon;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.texturespatcher.patch.SpawnEggTextures;

// mods with their own spawn egg item classes: register our textures and override the icon lookup
@Mixin(
    targets = {
        "crazypants.enderzoo.item.ItemSpawnEgg",
        "mods.natura.items.SpawnEgg",
        "thaumcraft.common.entities.ItemSpawnerEgg",
        "com.kentington.thaumichorizons.common.entities.ItemSpawnerEgg",
        "twilightforest.item.ItemTFSpawnEgg",
        "gtPlusPlus.core.item.general.spawn.ItemCustomSpawnEgg" })
public abstract class MixinSpawnEggItems {

    // mod classes keep srg names at runtime, so the target selectors are not remapped
    @Inject(method = "func_94581_a", at = @At("TAIL"), remap = false)
    private void texturespatcher$registerSpawnEggIcons(IIconRegister register, CallbackInfo ci) {
        SpawnEggTextures.onRegisterIcons(register);
    }

    @Inject(method = "func_77618_c", at = @At("HEAD"), cancellable = true, remap = false)
    private void texturespatcher$modSpawnEggIcon(int damage, int pass, CallbackInfoReturnable<IIcon> cir) {
        IIcon icon = SpawnEggTextures.iconForItem((Object) this, damage);
        if (icon != null) {
            cir.setReturnValue(icon);
        }
    }
}

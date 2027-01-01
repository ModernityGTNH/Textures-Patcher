package com.texturespatcher.mixin;

import net.minecraft.item.ItemStack;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.texturespatcher.patch.SpawnEggTextures;

// custom spawn egg items tint their layered vanilla egg icon, skip the tint once we use a full texture
@Mixin(
    targets = {
        "crazypants.enderzoo.item.ItemSpawnEgg",
        "mods.natura.items.SpawnEgg",
        "thaumcraft.common.entities.ItemSpawnerEgg",
        "com.kentington.thaumichorizons.common.entities.ItemSpawnerEgg",
        "twilightforest.item.ItemTFSpawnEgg",
        "gtPlusPlus.core.item.general.spawn.ItemCustomSpawnEgg",
        "chylex.hee.item.ItemSpawnEggs" })
public abstract class MixinSpawnEggTint {

    @Inject(method = "func_82790_a", at = @At("HEAD"), cancellable = true, remap = false)
    private void texturespatcher$clearCustomEggTint(ItemStack stack, int pass, CallbackInfoReturnable<Integer> cir) {
        if (SpawnEggTextures.isPatched((Object) this, stack)) {
            cir.setReturnValue(Integer.valueOf(0xFFFFFF));
        }
    }
}

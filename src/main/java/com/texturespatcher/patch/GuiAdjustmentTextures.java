package com.texturespatcher.patch;

import java.lang.reflect.Field;
import java.util.List;

import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemDye;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;
import net.minecraft.util.ResourceLocation;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

// textures used by the color selection GUI of the Infinite Spray Can (GregTech)
public final class GuiAdjustmentTextures {

    private static final String SPRAY_COLOR_BEHAVIOR = "gregtech.common.items.behaviors.BehaviourSprayColorInfinite";

    private static final String COLOR_SELECTIONS_FIELD = "COLOR_SELECTIONS";

    // dye metadata -> replacement texture under assets/minecraft/textures/items
    private static final int[] DYE_METADATA = new int[] { 0, 3, 4, 15 };

    private static final String[] ICON_NAMES = new String[] { "black_dye", "brown_dye", "blue_dye", "white_dye" };

    private static final ResourceLocation[] TEXTURES = new ResourceLocation[] {
        new ResourceLocation("minecraft", "textures/items/black_dye.png"),
        new ResourceLocation("minecraft", "textures/items/brown_dye.png"),
        new ResourceLocation("minecraft", "textures/items/blue_dye.png"),
        new ResourceLocation("minecraft", "textures/items/white_dye.png") };

    private static final IIcon[] ICONS = new IIcon[ICON_NAMES.length];

    private static final Logger LOG = LogManager.getLogger("TexturesPatcher");

    private static boolean active;
    private static boolean reported;
    private static List<?> cachedSelections;
    private static boolean selectionsChecked;

    private GuiAdjustmentTextures() {}

    // invoked by mixin at the end of {@code ItemDye#registerIcons}
    public static void onRegisterIcons(Item item, IIconRegister register) {
        if (!(item instanceof ItemDye) || register == null) {
            return;
        }
        for (int i = 0; i < ICONS.length; i++) {
            ICONS[i] = null;
        }
        active = false;
        if (!PatchConditions.shouldPatchGUIAdjustmentGTInfinitySprayCan()) {
            if (reported) {
                reported = false;
                LOG.info("Infinite spray can GUI texture fix is turned off");
            }
            return;
        }

        int patched = 0;
        for (int i = 0; i < ICONS.length; i++) {
            if (!PatchConditions.isTextureAvailable(TEXTURES[i])) {
                continue;
            }
            try {
                IIcon icon = register.registerIcon("minecraft:" + ICON_NAMES[i]);
                if (icon != null) {
                    ICONS[i] = icon;
                    patched++;
                }
            } catch (RuntimeException e) {
                // keep the vanilla dye icon for this color
            }
        }
        if (patched == 0) {
            LOG.warn("enableGUIAdjustmentTextures.GT_infinity_spary_can is claimed, but no *_dye.png was found");
            return;
        }
        active = true;
        if (!reported) {
            reported = true;
            LOG.info("Infinite spray can GUI texture fix turned on: {}/{} colors use pack textures", patched, ICONS.length);
        }
    }

    // null means "keep the vanilla dye icon"
    public static IIcon iconForStack(ItemStack stack) {
        if (!active || stack == null || stack.getItem() != Items.dye) {
            return null;
        }
        int meta = stack.getItemDamage();
        int index = -1;
        for (int i = 0; i < DYE_METADATA.length; i++) {
            if (DYE_METADATA[i] == meta) {
                index = i;
                break;
            }
        }
        if (index < 0 || ICONS[index] == null) {
            return null;
        }
        return isSprayColorSelection(stack) ? ICONS[index] : null;
    }

    // only the dye stacks held by the spray can color selection list are touched
    private static boolean isSprayColorSelection(ItemStack stack) {
        List<?> selections = sprayColorSelections();
        if (selections == null) {
            return false;
        }
        for (int i = 0; i < selections.size(); i++) {
            if (selections.get(i) == stack) {
                return true;
            }
        }
        return false;
    }

    private static List<?> sprayColorSelections() {
        if (selectionsChecked) {
            return cachedSelections;
        }
        selectionsChecked = true;
        try {
            Class<?> behavior = Class.forName(SPRAY_COLOR_BEHAVIOR);
            Field field = behavior.getField(COLOR_SELECTIONS_FIELD);
            Object value = field.get(null);
            if (value instanceof List) {
                cachedSelections = (List<?>) value;
            }
        } catch (Throwable t) {
            // GregTech not installed, the fix stays inert
        }
        return cachedSelections;
    }
}

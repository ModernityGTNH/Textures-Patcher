package com.texturespatcher.patch;

import java.util.Arrays;

import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.IIcon;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class BotanyTubeTextures {

    private static final String TARGET_CLASS = "binnie.botany.flower.ItemInsulatedTube";

    private static final String[] MATERIALS = new String[] { "copper", "tin", "bronze", "iron" };

    // index = ItemInsulatedTube.Insulate ordinal
    private static final String[] INSULATIONS = new String[] { "clay", "cobblestone", "sand", "terracotta", "stone",
        "sandstone" };

    private static final int MATERIAL_COUNT = MATERIALS.length;
    private static final int INSULATION_COUNT = INSULATIONS.length;

    private static final String[] ICON_NAMES = buildIconNames();

    private static final IIcon[] ICONS = new IIcon[MATERIAL_COUNT * INSULATION_COUNT];

    private static final Logger LOG = LogManager.getLogger("TexturesPatcher");

    private static int lastPatchedCount = -1;

    private BotanyTubeTextures() {}

    private static String[] buildIconNames() {
        String[] names = new String[MATERIAL_COUNT * INSULATION_COUNT];
        for (int material = 0; material < MATERIAL_COUNT; material++) {
            for (int insulation = 0; insulation < INSULATION_COUNT; insulation++) {
                names[material * INSULATION_COUNT + insulation] = "electronTube_" + MATERIALS[material] + "_"
                    + INSULATIONS[insulation];
            }
        }
        return names;
    }

    public static boolean matches(Item item) {
        return item != null && TARGET_CLASS.equals(item.getClass().getName());
    }

    public static void onRegisterIcons(IIconRegister register) {
        Arrays.fill(ICONS, null);

        if (register == null || !PatchConditions.shouldPatchBotanyElectronTubes()) {
            logTransition(0, false);
            return;
        }

        int patched = 0;
        for (int i = 0; i < ICON_NAMES.length; i++) {
            if (i >= PatchConditions.BOTANY_INSULATED_TUBES.length
                || !PatchConditions.isTextureAvailable(PatchConditions.BOTANY_INSULATED_TUBES[i])) {
                continue;
            }
            IIcon icon = register.registerIcon("botany:" + ICON_NAMES[i]);
            if (icon != null) {
                ICONS[i] = icon;
                patched++;
            }
        }
        logTransition(patched, true);
    }

    public static IIcon iconForStack(ItemStack stack) {
        if (stack == null || !matches(stack.getItem())) {
            return null;
        }
        int meta = stack.getItemDamage();
        if (meta < 0) {
            return null;
        }
        int material = meta & 127;
        int insulation = meta >> 7;
        if (material >= MATERIAL_COUNT || insulation >= INSULATION_COUNT) {
            return null;
        }
        return ICONS[material * INSULATION_COUNT + insulation];
    }

    public static boolean isPatched(ItemStack stack) {
        return iconForStack(stack) != null;
    }

    private static void logTransition(int patched, boolean enabled) {
        if (patched == lastPatchedCount) {
            return;
        }
        lastPatchedCount = patched;
        if (!enabled) {
            LOG.info("Botany insulated tube fix is turned off");
        } else if (patched == 0) {
            LOG.warn("enableSeparateBotanyElectronTubeTextures is claimed, but no electronTube_*_*.png found");
        } else {
            LOG.info("Botany insulated tube fix turned on: {}/{} tubes use pack textures", patched, ICON_NAMES.length);
        }
    }
}

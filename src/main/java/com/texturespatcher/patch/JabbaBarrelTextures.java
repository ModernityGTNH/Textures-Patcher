package com.texturespatcher.patch;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

import net.minecraft.block.Block;
import net.minecraft.client.renderer.IconFlipped;
import net.minecraft.client.renderer.RenderBlocks;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;
import net.minecraftforge.common.util.ForgeDirection;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;


public final class JabbaBarrelTextures {

    private static final Logger LOG = LogManager.getLogger("TexturesPatcher");

    private static final String BARREL_TILE = "mcp.mobius.betterbarrels.common.blocks.TileEntityBarrel";
    private static final String STRUCTURAL_LEVEL = "mcp.mobius.betterbarrels.common.StructuralLevel";
    private static final String CLIENT_DATA = "mcp.mobius.betterbarrels.client.StructuralLevelClientData";

    private static final int SIDE_FRONT = 1;
    private static final int SIDE_STICKER = 2;

    private static boolean enabled;
    private static boolean reported;

    private static boolean reflectionReady;
    private static boolean reflectionFailed;
    private static Class<?> tileClass;
    private static Field fieldOverlaying;
    private static Field fieldSideUpgrades;
    private static Field fieldOrientation;
    private static Field fieldCoreUpgrades;
    private static Field fieldLevelStructural;
    private static Field fieldLevels;
    private static Field fieldClientData;
    private static Method methodGetIconSide;
    private static Method methodGetIconTop;
    private static Method methodGetIconLabel;

    private JabbaBarrelTextures() {}

    public static void onRegisterIcons() {
        boolean wasEnabled = enabled;
        boolean shouldPatch;
        try {
            shouldPatch = PatchConditions.shouldPatchJabbaBarrelTextures();
        } catch (Throwable t) {
            enabled = false;
            LOG.warn("ResourcePack status error, not gonna fix Jabba barrel textures!", t);
            return;
        }
        if (!shouldPatch) {
            enabled = false;
            if (wasEnabled) {
                LOG.info("Jabba barrel texture fix is turned off");
            }
            return;
        }
        if (!init()) {
            enabled = false;
            return;
        }
        enabled = true;
        if (!wasEnabled) {
            LOG.info("Jabba barrel texture fix turned on: top texture on the back face, side texture on the other non-front faces");
        }
    }

    private static boolean init() {
        if (reflectionReady) {
            return true;
        }
        if (reflectionFailed) {
            return false;
        }
        try {
            tileClass = Class.forName(BARREL_TILE);
            fieldOverlaying = tileClass.getField("overlaying");
            fieldSideUpgrades = tileClass.getField("sideUpgrades");
            fieldOrientation = tileClass.getField("orientation");
            fieldCoreUpgrades = tileClass.getField("coreUpgrades");
            fieldLevelStructural = fieldCoreUpgrades.getType().getField("levelStructural");
            Class<?> levelClass = Class.forName(STRUCTURAL_LEVEL);
            fieldLevels = levelClass.getField("LEVELS");
            fieldClientData = levelClass.getField("clientData");
            Class<?> dataClass = Class.forName(CLIENT_DATA);
            methodGetIconSide = dataClass.getMethod("getIconSide");
            methodGetIconTop = dataClass.getMethod("getIconTop");
            methodGetIconLabel = dataClass.getMethod("getIconLabel");
            reflectionReady = true;
            return true;
        } catch (Throwable t) {
            reflectionFailed = true;
            LOG.warn("Unable to read the Jabba barrel data, barrel texture fix turned off", t);
            return false;
        }
    }

    public static IIcon worldIcon(IBlockAccess world, int x, int y, int z, int side) {
        if (!enabled || world == null) {
            return null;
        }
        try {
            Object tile = world.getTileEntity(x, y, z);
            if (tile == null || !tileClass.isInstance(tile)) {
                return null;
            }
            // the second render pass draws the label / upgrade overlays on top of the base faces
            if (fieldOverlaying.getBoolean(tile)) {
                return null;
            }
            int front = frontSide(tile);
            if (front < 0) {
                return null;
            }
            if (side == front) {
                return null;
            }
            int back = ForgeDirection.getOrientation(front).getOpposite().ordinal();
            Object data = clientData(tile);
            IIcon icon = iconFromClientData(data, side == back ? IconKind.TOP : IconKind.SIDE);
            if (icon == null) {
                return null;
            }
            report();
            return side == 0 ? new IconFlipped(icon, true, false) : icon;
        } catch (Throwable t) {
            return null;
        }
    }

    public static boolean renderWorldBlock(RenderBlocks renderer, Block block, int x, int y, int z) {
        if (!enabled || renderer == null || block == null) {
            return renderer.renderStandardBlock(block, x, y, z);
        }
        int front = -1;
        try {
            IBlockAccess world = renderer.blockAccess;
            Object tile = world == null ? null : world.getTileEntity(x, y, z);
            if (tile != null && tileClass.isInstance(tile) && !fieldOverlaying.getBoolean(tile)) {
                front = frontSide(tile);
            }
        } catch (Throwable t) {
            front = -1;
        }

        if (front < 2 || front > 5) {
            return renderer.renderStandardBlock(block, x, y, z);
        }
        int oldBottom = renderer.uvRotateBottom;
        int oldTop = renderer.uvRotateTop;
        int oldEast = renderer.uvRotateEast;
        int oldWest = renderer.uvRotateWest;
        int oldNorth = renderer.uvRotateNorth;
        int oldSouth = renderer.uvRotateSouth;
        try {
            if (front == 4 || front == 5) {
                renderer.uvRotateBottom = 1;
                renderer.uvRotateTop = 1;
                renderer.uvRotateEast = 1;
                renderer.uvRotateWest = 1;
                renderer.uvRotateNorth = 0;
                renderer.uvRotateSouth = 0;
            } else {
                renderer.uvRotateNorth = 1;
                renderer.uvRotateSouth = 1;
                renderer.uvRotateBottom = 0;
                renderer.uvRotateTop = 0;
                renderer.uvRotateEast = 0;
                renderer.uvRotateWest = 0;
            }
            return renderer.renderStandardBlock(block, x, y, z);
        } finally {
            renderer.uvRotateBottom = oldBottom;
            renderer.uvRotateTop = oldTop;
            renderer.uvRotateEast = oldEast;
            renderer.uvRotateWest = oldWest;
            renderer.uvRotateNorth = oldNorth;
            renderer.uvRotateSouth = oldSouth;
        }
    }

    public static boolean renderInventoryBlock(Block block, RenderBlocks renderer) {
        if (!enabled || block == null || renderer == null) {
            return false;
        }
        IIcon sideIcon;
        IIcon topIcon;
        IIcon labelIcon;
        try {
            Object data = clientDataForLevel(0);
            sideIcon = iconFromClientData(data, IconKind.SIDE);
            topIcon = iconFromClientData(data, IconKind.TOP);
            labelIcon = iconFromClientData(data, IconKind.LABEL);
        } catch (Throwable t) {
            return false;
        }
        if (sideIcon == null || topIcon == null || labelIcon == null) {
            return false;
        }
        report();

        Tessellator tessellator = Tessellator.instance;
        GL11.glTranslatef(-0.5F, -0.5F, -0.5F);
        int oldBottom = renderer.uvRotateBottom;
        int oldTop = renderer.uvRotateTop;
        int oldEast = renderer.uvRotateEast;
        int oldWest = renderer.uvRotateWest;
        int oldNorth = renderer.uvRotateNorth;
        int oldSouth = renderer.uvRotateSouth;
        renderer.uvRotateBottom = 1;
        renderer.uvRotateTop = 1;
        renderer.uvRotateEast = 1;
        renderer.uvRotateWest = 1;
        renderer.uvRotateNorth = 0;
        renderer.uvRotateSouth = 0;
        try {
            tessellator.startDrawingQuads();

            tessellator.setNormal(0.0F, -1.0F, 0.0F);
            renderer.renderFaceYNeg(block, 0.0D, 0.0D, 0.0D, sideIcon);
            tessellator.setNormal(0.0F, 1.0F, 0.0F);
            renderer.renderFaceYPos(block, 0.0D, 0.0D, 0.0D, sideIcon);
            tessellator.setNormal(0.0F, 0.0F, -1.0F);
            renderer.renderFaceZNeg(block, 0.0D, 0.0D, 0.0D, sideIcon);
            tessellator.setNormal(0.0F, 0.0F, 1.0F);
            renderer.renderFaceZPos(block, 0.0D, 0.0D, 0.0D, sideIcon);
            tessellator.setNormal(-1.0F, 0.0F, 0.0F);
            renderer.renderFaceXNeg(block, 0.0D, 0.0D, 0.0D, topIcon);
            tessellator.setNormal(1.0F, 0.0F, 0.0F);
            renderer.renderFaceXPos(block, 0.0D, 0.0D, 0.0D, labelIcon);

            tessellator.draw();
        } finally {
            renderer.uvRotateBottom = oldBottom;
            renderer.uvRotateTop = oldTop;
            renderer.uvRotateEast = oldEast;
            renderer.uvRotateWest = oldWest;
            renderer.uvRotateNorth = oldNorth;
            renderer.uvRotateSouth = oldSouth;
        }
        return true;
    }

    private static int frontSide(Object tile) throws IllegalAccessException {
        Object orientation = fieldOrientation.get(tile);
        if (orientation instanceof ForgeDirection) {
            ForgeDirection direction = (ForgeDirection) orientation;
            if (direction != ForgeDirection.UNKNOWN) {
                return direction.ordinal();
            }
        }
        int[] upgrades = (int[]) fieldSideUpgrades.get(tile);
        if (upgrades == null || upgrades.length < 6) {
            return -1;
        }
        for (int i = 0; i < 6; i++) {
            if (upgrades[i] == SIDE_FRONT) {
                return i;
            }
        }
        for (int i = 0; i < 6; i++) {
            if (upgrades[i] == SIDE_STICKER) {
                return i;
            }
        }
        return -1;
    }

    private static Object clientData(Object tile) throws IllegalAccessException {
        Object core = fieldCoreUpgrades.get(tile);
        if (core == null) {
            return null;
        }
        int level = fieldLevelStructural.getInt(core);
        return clientDataForLevel(level);
    }

    private static Object clientDataForLevel(int level) throws IllegalAccessException {
        Object[] levels = (Object[]) fieldLevels.get(null);
        if (levels == null || level < 0 || level >= levels.length) {
            return null;
        }
        Object structuralLevel = levels[level];
        return structuralLevel == null ? null : fieldClientData.get(structuralLevel);
    }

    private static IIcon iconFromClientData(Object clientData, IconKind kind) {
        if (clientData == null) {
            return null;
        }
        try {
            Method method;
            switch (kind) {
                case TOP:
                    method = methodGetIconTop;
                    break;
                case LABEL:
                    method = methodGetIconLabel;
                    break;
                case SIDE:
                default:
                    method = methodGetIconSide;
                    break;
            }
            return (IIcon) method.invoke(clientData);
        } catch (Throwable t) {
            return null;
        }
    }

    private enum IconKind {
        SIDE,
        TOP,
        LABEL
    }

    private static void report() {
        if (reported) {
            return;
        }
        reported = true;
        LOG.info("Jabba barrel face mapping is active");
    }
}

package mcp.mobius.betterbarrels.common.blocks;

import net.minecraft.block.BlockContainer;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.texture.IIconRegister;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public abstract class BlockBarrel extends BlockContainer {

    protected BlockBarrel() {
        super(Material.wood);
    }

    @Override
    public TileEntity createNewTileEntity(World world, int meta) {
        return null;
    }

    @Override
    public void registerBlockIcons(IIconRegister register) {}

    @Override
    public IIcon getIcon(IBlockAccess world, int x, int y, int z, int side) {
        return null;
    }
}

package com.ripple.rippleadditions;

import net.minecraft.block.Block;
import net.minecraft.block.ITileEntityProvider;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.SoundType;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;

import javax.annotation.Nullable;

public class BlockSolarPanel extends Block implements ITileEntityProvider {

    public BlockSolarPanel() {
        super(Material.IRON);
        setRegistryName(Config.MODID, "solar_panel");
        setUnlocalizedName(Config.MODID + ".solar_panel");
        setCreativeTab(CreativeTabs.REDSTONE);
        setHardness(3.0F);
        setResistance(10.0F);
        setSoundType(SoundType.METAL);
        setHarvestLevel("pickaxe", 1);
    }

    @Nullable
    @Override
    public TileEntity createNewTileEntity(World world, int meta) {
        return new TileEntitySolarPanel();
    }
}

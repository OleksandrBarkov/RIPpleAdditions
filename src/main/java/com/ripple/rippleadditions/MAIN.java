package com.ripple.rippleadditions;

import net.minecraft.block.Block;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.ripple.rippleadditions.Config;

import java.util.Objects;

@Mod(modid = Config.MODID, name = Config.MODNAME, version = Config.MODVERSION,
        dependencies = "required-after:ic2")
@Mod.EventBusSubscriber(modid = Config.MODID)
public class MAIN {

    public static final Block SOLAR_PANEL = new BlockSolarPanel();
    public static final Item SOLAR_PANEL_ITEM =
            new ItemBlock(SOLAR_PANEL).setRegistryName(Objects.requireNonNull(SOLAR_PANEL.getRegistryName()));

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        GameRegistry.registerTileEntity(TileEntitySolarPanel.class,
                new net.minecraft.util.ResourceLocation(Config.MODID, "solar_panel"));
    }

    @SubscribeEvent
    public static void registerBlocks(RegistryEvent.Register<Block> event) {
        event.getRegistry().register(SOLAR_PANEL);
    }

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        event.getRegistry().register(SOLAR_PANEL_ITEM);
    }

    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public static void registerModels(ModelRegistryEvent event) {
        ModelLoader.setCustomModelResourceLocation(SOLAR_PANEL_ITEM, 0,
                new ModelResourceLocation(Objects.requireNonNull(SOLAR_PANEL.getRegistryName()), "inventory"));
    }
}

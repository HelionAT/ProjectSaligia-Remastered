package com.helion.saligia;

import com.helion.saligia.item.ItemSaligiaSphere;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(modid = Saligia.MODID, name = Saligia.NAME, version = Saligia.VERSION,dependencies = "required-after:flammpfeil.slashblade@[mc1.12-r32,)")
public class Saligia
{
    public static final String MODID = "saligia";
    public static final String NAME = "Saligia";
    public static final String VERSION = "1.0.0";
    //添加物品栏
    public static final CreativeTabs tabSaligia = new CreativeTabs("tabSaligia") {@Override public ItemStack getTabIconItem() {return new ItemStack(ItemSaligiaSphere.SALIGIASPHERE);}};
    public static LivingDropsHandler livingDropsHandler;
    @SuppressWarnings("unused")
    private static final Logger LOGGER = LogManager.getLogger(NAME);

    @SidedProxy(clientSide = "com.helion.saligia.ClientProxy", serverSide = "com.helion.saligia.CommonProxy")
    public static CommonProxy proxy;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        proxy.preInit(event);
        livingDropsHandler = new LivingDropsHandler();
    }
    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        proxy.init(event);
        MinecraftForge.EVENT_BUS.register(livingDropsHandler);
    }

    @Mod.EventHandler
    public void postInit(FMLPostInitializationEvent event) {
        proxy.postInit(event);
    }
}
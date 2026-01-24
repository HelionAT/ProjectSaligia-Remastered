package com.helion.saligia.item;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistry;

import static com.helion.saligia.item.ItemAcediaFragment.ACEDIA;
import static com.helion.saligia.item.ItemAvaritiaFragment.AVARITIA;
import static com.helion.saligia.item.ItemGulaFragment.GULA;
import static com.helion.saligia.item.ItemInvidiaFragment.INVIDIA;
import static com.helion.saligia.item.ItemIraFragment.IRA;
import static com.helion.saligia.item.ItemLuxuriaFragment.LUXURIA;
import static com.helion.saligia.item.ItemSaligiaFragmentEx.SALIGIAEX;
import static com.helion.saligia.item.ItemSaligiaSphere.SALIGIASPHERE;
import static com.helion.saligia.item.ItemSuperbiaFragment.SUPERBIA;

@Mod.EventBusSubscriber
public class ItemLoader {

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        IForgeRegistry<Item> registry = event.getRegistry();

        registry.register(ItemSaligiaFragmentEx.SALIGIAEX);
        registry.register(ItemAcediaFragment.ACEDIA);
        registry.register(ItemAvaritiaFragment.AVARITIA);
        registry.register(ItemGulaFragment.GULA);
        registry.register(ItemInvidiaFragment.INVIDIA);
        registry.register(ItemIraFragment.IRA);
        registry.register(ItemLuxuriaFragment.LUXURIA);
        registry.register(ItemSaligiaSphere.SALIGIASPHERE);
        registry.register(ItemSuperbiaFragment.SUPERBIA);


        }
    @SubscribeEvent
    public static void registerModels(ModelRegistryEvent event)
    {
        ModelLoader.setCustomModelResourceLocation(SALIGIAEX,0, new ModelResourceLocation("saligia:saligiaex","inventory"));
        ModelLoader.setCustomModelResourceLocation(ACEDIA,0, new ModelResourceLocation("saligia:acedia","inventory"));
        ModelLoader.setCustomModelResourceLocation(AVARITIA,0, new ModelResourceLocation("saligia:avaritia","inventory"));
        ModelLoader.setCustomModelResourceLocation(GULA,0, new ModelResourceLocation("saligia:gula","inventory"));
        ModelLoader.setCustomModelResourceLocation(INVIDIA,0, new ModelResourceLocation("saligia:invidia","inventory"));
        ModelLoader.setCustomModelResourceLocation(IRA,0, new ModelResourceLocation("saligia:ira","inventory"));
        ModelLoader.setCustomModelResourceLocation(LUXURIA,0, new ModelResourceLocation("saligia:luxuria","inventory"));
        ModelLoader.setCustomModelResourceLocation(SALIGIASPHERE,0, new ModelResourceLocation("saligia:saligiasphere","inventory"));
        ModelLoader.setCustomModelResourceLocation(SUPERBIA,0, new ModelResourceLocation("saligia:superbia","inventory"));
    }
}


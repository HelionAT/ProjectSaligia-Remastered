package com.helion.saligia.crafting;

import com.helion.saligia.item.ItemSaligiaSphere;
import net.minecraft.item.ItemStack;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;
import static com.helion.saligia.item.ItemSaligiaFragmentEx.SALIGIAEX;

@Mod.EventBusSubscriber
public class CraftingLoader {

    @SubscribeEvent
    public static void registerRecipes(RegistryEvent.Register<IRecipe> event) {

        registerShapedRecipe();


        registerSmeltingRecipe();


        registerFuel();
    }


    private static void registerShapedRecipe() {

    }

    private static void registerSmeltingRecipe() {

        GameRegistry.addSmelting(
                SALIGIAEX,          // 输入物品
                new ItemStack(ItemSaligiaSphere.SALIGIASPHERE), // 输出物品
                3.0F                                   // 经验值
        );
    }

    private static void registerFuel() {



    }
}
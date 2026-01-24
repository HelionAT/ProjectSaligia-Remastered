package com.helion.saligia;

import com.helion.saligia.se.SELoader;
import mods.flammpfeil.slashblade.ItemSlashBladeDetune;
import mods.flammpfeil.slashblade.SlashBlade;
import mods.flammpfeil.slashblade.named.event.LoadEvent;
import mods.flammpfeil.slashblade.util.ResourceLocationRaw;
import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.common.registry.GameRegistry;

import static com.helion.saligia.item.ItemAcediaFragment.ACEDIA;
import static com.helion.saligia.item.ItemAvaritiaFragment.AVARITIA;
import static com.helion.saligia.item.ItemGulaFragment.GULA;
import static com.helion.saligia.item.ItemInvidiaFragment.INVIDIA;
import static com.helion.saligia.item.ItemIraFragment.IRA;
import static com.helion.saligia.item.ItemLuxuriaFragment.LUXURIA;
import static com.helion.saligia.item.ItemSaligiaFragmentEx.SALIGIAEX;
import static com.helion.saligia.item.ItemSuperbiaFragment.SUPERBIA;
import static mods.flammpfeil.slashblade.SlashBlade.BladeRegistry;
import static mods.flammpfeil.slashblade.SlashBlade.InitEventBus;

@SuppressWarnings("InstantiationOfUtilityClass")
public class CommonProxy {
    public static ItemSlashBladeDetune blade;
    public void preInit(FMLPreInitializationEvent event) {
        new SELoader();
        new BladeLoader(event);




        blade = (ItemSlashBladeDetune) (new ItemSlashBladeDetune(
                Item.ToolMaterial.IRON,
                5.0F + Item.ToolMaterial.IRON.getAttackDamage()
        ))
                .setDestructable(false)
                .setModelTexture(new ResourceLocationRaw("flammpfeil.slashblade", "model/unnamed/evil.png"))
                .setRepairMaterialOreDic(new String[]{"ingotIron"})
                .setMaxDamage(51)
                .setUnlocalizedName("flammpfeil.slashblade.unnamed.evil")
                .setCreativeTab(SlashBlade.tab)
                .setRegistryName("evil");



        ForgeRegistries.ITEMS.register(blade);
        MinecraftForge.EVENT_BUS.register(blade);
    }


    public void init(FMLInitializationEvent event) {
        // 注册合成配方
        GameRegistry.addShapedRecipe(
                new ResourceLocation("flammpfeil.slashblade", "recipe_Evil"),
                new ResourceLocation("flammpfeil.slashblade", "slashblade_recipes"),
                new ItemStack(blade),
                new Object[] {
                        "#I#",
                        "RNR",
                        "BIB",
                        '#', ItemStack.EMPTY,
                        Character.valueOf('I'), Items.IRON_INGOT,
                        Character.valueOf('R'), Items.REDSTONE,
                        Character.valueOf('N'), new ItemStack((Item)SlashBlade.bladeNamed),
                        Character.valueOf('B'), Blocks.OBSIDIAN });

        GameRegistry.addShapedRecipe(
                new ResourceLocation("saligia", "saligiaex"),
                new ResourceLocation("saligia", "crafting"),
                new ItemStack(SALIGIAEX),
                "123",
                "#4#",
                "567",
                '1', new ItemStack(IRA),
                '2', new ItemStack(AVARITIA),
                '3', new ItemStack(SUPERBIA),
                '4', new ItemStack(GULA),
                '5', new ItemStack(INVIDIA),
                '6', new ItemStack(ACEDIA),
                '7', new ItemStack(LUXURIA),
                '#', ItemStack.EMPTY
        );



    }

    public void postInit(FMLPostInitializationEvent event) {
        InitEventBus.post(new LoadEvent.PostInitEvent(event));
    }

}

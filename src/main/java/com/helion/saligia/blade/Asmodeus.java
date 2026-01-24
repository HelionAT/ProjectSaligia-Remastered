package com.helion.saligia.blade;

import com.helion.saligia.se.SELoader;
import mods.flammpfeil.slashblade.ItemSlashBladeNamed;
import mods.flammpfeil.slashblade.RecipeAwakeBlade;
import mods.flammpfeil.slashblade.SlashBlade;
import mods.flammpfeil.slashblade.item.ItemSlashBlade;
import mods.flammpfeil.slashblade.named.event.LoadEvent;
import mods.flammpfeil.slashblade.specialeffect.SpecialEffects;
import net.minecraft.init.Blocks;
import net.minecraft.init.Enchantments;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import static com.helion.saligia.CommonProxy.blade;


@SuppressWarnings("DataFlowIssue")
public class Asmodeus {
    String name = "flammpfeil.slashblade.named.asmodeus";

    @SubscribeEvent
    public void InitKatana(LoadEvent.InitEvent event){
        ItemStack asmodeus = new ItemStack(SlashBlade.bladeNamed);
        NBTTagCompound tag = new NBTTagCompound();
        asmodeus.setTagCompound(tag);
        ItemSlashBladeNamed.CurrentItemName.set(tag, name);
        ItemSlashBladeNamed.CustomMaxDamage.set(tag, 133);
        ItemSlashBlade.AttackAmplifier.set(tag, 7.0F);
        ItemSlashBladeNamed.IsDefaultBewitched.set(tag, true);
        ItemSlashBlade.BaseAttackModifier.set(tag, 8.0F);
        ItemSlashBlade.TextureName.set(tag, "named/asmodeus/asmodeus");
        ItemSlashBlade.ModelName.set(tag, "named/asmodeus/asmodeus");
        ItemSlashBlade.SpecialAttackType.set(tag,4100);
        ItemSlashBlade.StandbyRenderType.set(tag, 3);
        SpecialEffects.addEffect(asmodeus, SELoader.SEluxuria);
        //设置修复材料和颜色
        tag.setString("RepairOreDicMaterial", "ingotIron");
        tag.setInteger("SummonedSwordColor", 10040013);

        //添加附魔
        asmodeus.addEnchantment(Enchantments.SHARPNESS, 3);
        asmodeus.addEnchantment(Enchantments.UNBREAKING, 3);
        asmodeus.addEnchantment(Enchantments.FEATHER_FALLING, 1);


        ItemStack custombladeRequired = new ItemStack(blade,1,0);

        NBTTagCompound reqTag = ItemSlashBlade.getItemTagCompound(custombladeRequired);
        // 前置刀剑要求
        ItemSlashBlade.KillCount.set(reqTag, 500);
        ItemSlashBlade.ProudSoul.set(reqTag, 1500);
        ItemSlashBlade.RepairCount.set(reqTag, 2);

        SlashBlade.registerCustomItemStack(name, asmodeus);
        ItemSlashBladeNamed.NamedBlades.add(name);
        //添加合成表
        SlashBlade.addRecipe(name,
                new RecipeAwakeBlade(new ResourceLocation("flammpfeil.slashblade", name), SlashBlade.getCustomBlade(name), custombladeRequired,
                        "RYR",
                        "SBS",
                        "DYD",
                        'S', SlashBlade.findItemStack(SlashBlade.modid, SlashBlade.SphereBladeSoulStr, 1),
                        'B', custombladeRequired,
                        'R', new ItemStack(Blocks.RED_FLOWER),
                        'Y', new ItemStack(Blocks.YELLOW_FLOWER),
                        'D', new ItemStack(Blocks.REDSTONE_LAMP)
                )
        );
    }
}
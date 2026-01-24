package com.helion.saligia.bladeex;

import com.helion.saligia.item.ItemLuxuriaFragment;
import com.helion.saligia.item.ItemSaligiaSphere;
import com.helion.saligia.se.SELoader;
import mods.flammpfeil.slashblade.ItemSlashBladeNamed;
import mods.flammpfeil.slashblade.RecipeAwakeBlade;
import mods.flammpfeil.slashblade.SlashBlade;
import mods.flammpfeil.slashblade.item.ItemSlashBlade;
import mods.flammpfeil.slashblade.named.event.LoadEvent;
import mods.flammpfeil.slashblade.specialeffect.SpecialEffects;
import net.minecraft.init.Enchantments;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@SuppressWarnings("DataFlowIssue")
public class Asmodeusex {
    String name = "flammpfeil.slashblade.bladeex.asmodeusex";
    String name2 = "flammpfeil.slashblade.named.asmodeus"; //前置刀剑
    String name3 = "flammpfeil.slashblade.bladeex.evilex";
    @SubscribeEvent
    public void InitKatana(LoadEvent.InitEvent event){
        ItemStack asmodeusex = new ItemStack(SlashBlade.bladeNamed);
        NBTTagCompound tag = new NBTTagCompound();
        asmodeusex.setTagCompound(tag);
        ItemSlashBladeNamed.CurrentItemName.set(tag, name);
        ItemSlashBladeNamed.CustomMaxDamage.set(tag, 203);
        ItemSlashBlade.AttackAmplifier.set(tag, 5.0F);
        ItemSlashBladeNamed.IsDefaultBewitched.set(tag, true);
        ItemSlashBlade.BaseAttackModifier.set(tag, 9.0F);
        ItemSlashBlade.TextureName.set(tag, "bladeex/asmodeusex/asmodeusex");
        ItemSlashBlade.ModelName.set(tag, "bladeex/asmodeusex/asmodeusex");
        ItemSlashBlade.SpecialAttackType.set(tag,4100);
        ItemSlashBlade.StandbyRenderType.set(tag, 3);
        SpecialEffects.addEffect(asmodeusex, SELoader.SEluxuria);
        SpecialEffects.addEffect(asmodeusex, SELoader.SEsaligia);
        //设置修复材料和颜色
        tag.setInteger("SummonedSwordColor", 10040013);

        //添加附魔
        asmodeusex.addEnchantment(Enchantments.SHARPNESS, 10);
        asmodeusex.addEnchantment(Enchantments.UNBREAKING, 7);
        asmodeusex.addEnchantment(Enchantments.FEATHER_FALLING, 3);


        ItemStack custombladeRequired = SlashBlade.getCustomBlade("flammpfeil.slashblade", name2);
        NBTTagCompound reqTag = ItemSlashBlade.getItemTagCompound(custombladeRequired);
        //前置刀剑属性
        ItemSlashBlade.KillCount.set(reqTag, 10000);
        ItemSlashBlade.ProudSoul.set(reqTag, 35000);
        ItemSlashBlade.RepairCount.set(reqTag, 15);

        SlashBlade.registerCustomItemStack(name, asmodeusex);
        ItemSlashBladeNamed.NamedBlades.add(name);

        SlashBlade.addRecipe(name,
                new RecipeAwakeBlade(new ResourceLocation("flammpfeil.slashblade", name), SlashBlade.getCustomBlade(name), custombladeRequired,
                        "RAR",
                        "SBS",
                        "RXR",
                        'R',new ItemStack(ItemLuxuriaFragment.LUXURIA),
                        'S', SlashBlade.findItemStack(SlashBlade.modid, SlashBlade.SphereBladeSoulStr, 1),
                        'B', custombladeRequired,
                        'A', new ItemStack(ItemSaligiaSphere.SALIGIASPHERE),
                        'X', SlashBlade.getCustomBlade(name3)
                ));
    }
}

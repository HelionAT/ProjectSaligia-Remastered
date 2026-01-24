package com.helion.saligia.bladeex;

import com.helion.saligia.item.ItemAcediaFragment;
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
public class Belphegorex {
    String name = "flammpfeil.slashblade.bladeex.belphegorex";
    String name2 = "flammpfeil.slashblade.named.belphegor";
    String name3 = "flammpfeil.slashblade.bladeex.evilex";
    @SubscribeEvent
    public void InitKatana(LoadEvent.InitEvent event){
        ItemStack belphegorex = new ItemStack(SlashBlade.bladeNamed);
        NBTTagCompound tag = new NBTTagCompound();
        belphegorex.setTagCompound(tag);
        ItemSlashBladeNamed.CurrentItemName.set(tag, name);
        ItemSlashBladeNamed.CustomMaxDamage.set(tag, 203);
        ItemSlashBlade.AttackAmplifier.set(tag, 3.0F);
        ItemSlashBladeNamed.IsDefaultBewitched.set(tag, true);
        ItemSlashBlade.BaseAttackModifier.set(tag, 1.0F);
        ItemSlashBlade.TextureName.set(tag, "bladeex/belphegorex/belphegorex");
        ItemSlashBlade.ModelName.set(tag, "bladeex/belphegorex/belphegorex");
        ItemSlashBlade.SpecialAttackType.set(tag,4102);
        ItemSlashBlade.StandbyRenderType.set(tag, 3);
        SpecialEffects.addEffect(belphegorex, SELoader.SEacedia);
        SpecialEffects.addEffect(belphegorex, SELoader.SEsaligia);

        tag.setInteger("SummonedSwordColor", 2302862);


        belphegorex.addEnchantment(Enchantments.POWER, 7);
        belphegorex.addEnchantment(Enchantments.UNBREAKING, 7);
        belphegorex.addEnchantment(Enchantments.EFFICIENCY, 3);



        ItemStack custombladeRequired = SlashBlade.getCustomBlade("flammpfeil.slashblade", name2);
        NBTTagCompound reqTag = ItemSlashBlade.getItemTagCompound(custombladeRequired);

        ItemSlashBlade.KillCount.set(reqTag, 10000);
        ItemSlashBlade.ProudSoul.set(reqTag, 35000);
        ItemSlashBlade.RepairCount.set(reqTag, 15);

        SlashBlade.registerCustomItemStack(name, belphegorex);
        ItemSlashBladeNamed.NamedBlades.add(name);

        SlashBlade.addRecipe(name,
                new RecipeAwakeBlade(new ResourceLocation("flammpfeil.slashblade", name), SlashBlade.getCustomBlade(name), custombladeRequired,
                        "RAR",
                        "SBS",
                        "RXR",
                        'R',new ItemStack(ItemAcediaFragment.ACEDIA),
                        'S', SlashBlade.findItemStack(SlashBlade.modid, SlashBlade.SphereBladeSoulStr, 1),
                        'B', custombladeRequired,
                        'A', new ItemStack(ItemSaligiaSphere.SALIGIASPHERE),
                        'X', SlashBlade.getCustomBlade(name3)
                ));
    }
}

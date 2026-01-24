package com.helion.saligia.bladeex;

import com.helion.saligia.item.ItemInvidiaFragment;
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
public class Leviathanex {
    String name = "flammpfeil.slashblade.bladeex.leviathanex";
    String name2 = "flammpfeil.slashblade.named.leviathan";
    String name3 = "flammpfeil.slashblade.bladeex.evilex";
    @SubscribeEvent
    public void InitKatana(LoadEvent.InitEvent event){
        ItemStack leviathanex = new ItemStack(SlashBlade.bladeNamed);
        NBTTagCompound tag = new NBTTagCompound();
        leviathanex.setTagCompound(tag);
        ItemSlashBladeNamed.CurrentItemName.set(tag, name);
        ItemSlashBladeNamed.CustomMaxDamage.set(tag, 203);
        ItemSlashBlade.AttackAmplifier.set(tag, 20.0F);
        ItemSlashBladeNamed.IsDefaultBewitched.set(tag, true);
        ItemSlashBlade.BaseAttackModifier.set(tag, 6.0F);
        ItemSlashBlade.TextureName.set(tag, "bladeex/leviathanex/leviathanex");
        ItemSlashBlade.ModelName.set(tag, "bladeex/leviathanex/leviathanex");
        ItemSlashBlade.SpecialAttackType.set(tag,4103);
        ItemSlashBlade.StandbyRenderType.set(tag, 1);
        SpecialEffects.addEffect(leviathanex, SELoader.SEinvidia);
        SpecialEffects.addEffect(leviathanex, SELoader.SEsaligia);

        tag.setInteger("SummonedSwordColor", 3715294);


        leviathanex.addEnchantment(Enchantments.SHARPNESS, 8);
        leviathanex.addEnchantment(Enchantments.UNBREAKING, 5);
        leviathanex.addEnchantment(Enchantments.THORNS, 7);



        ItemStack custombladeRequired = SlashBlade.getCustomBlade("flammpfeil.slashblade", name2);
        NBTTagCompound reqTag = ItemSlashBlade.getItemTagCompound(custombladeRequired);

        ItemSlashBlade.KillCount.set(reqTag, 10000);
        ItemSlashBlade.ProudSoul.set(reqTag, 35000);
        ItemSlashBlade.RepairCount.set(reqTag, 15);

        SlashBlade.registerCustomItemStack(name, leviathanex);
        ItemSlashBladeNamed.NamedBlades.add(name);

        SlashBlade.addRecipe(name,
                new RecipeAwakeBlade(new ResourceLocation("flammpfeil.slashblade", name), SlashBlade.getCustomBlade(name), custombladeRequired,
                        "RAR",
                        "SBS",
                        "RXR",
                        'R',new ItemStack(ItemInvidiaFragment.INVIDIA),
                        'S', SlashBlade.findItemStack(SlashBlade.modid, SlashBlade.SphereBladeSoulStr, 1),
                        'B', custombladeRequired,
                        'A', new ItemStack(ItemSaligiaSphere.SALIGIASPHERE),
                        'X', SlashBlade.getCustomBlade(name3)
                ));
    }
}

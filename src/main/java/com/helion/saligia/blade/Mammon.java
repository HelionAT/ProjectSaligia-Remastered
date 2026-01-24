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
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import static com.helion.saligia.CommonProxy.blade;

@SuppressWarnings("DataFlowIssue")
public class Mammon {
    String name = "flammpfeil.slashblade.named.mammon";

    @SubscribeEvent
    public void InitKatana(LoadEvent.InitEvent event) {
        ItemStack mammon = new ItemStack(SlashBlade.bladeNamed);
        NBTTagCompound tag = new NBTTagCompound();
        mammon.setTagCompound(tag);
        ItemSlashBladeNamed.CurrentItemName.set(tag, name);
        ItemSlashBladeNamed.CustomMaxDamage.set(tag, 133);
        ItemSlashBlade.AttackAmplifier.set(tag, 12.0F);
        ItemSlashBladeNamed.IsDefaultBewitched.set(tag, true);
        ItemSlashBlade.BaseAttackModifier.set(tag, 6.0F);
        ItemSlashBlade.TextureName.set(tag, "named/mammon/mammon");
        ItemSlashBlade.ModelName.set(tag, "named/mammon/mammon");
        ItemSlashBlade.SpecialAttackType.set(tag, 4105);
        ItemSlashBlade.StandbyRenderType.set(tag, 3);
        SpecialEffects.addEffect(mammon, SELoader.SEavaritia);

        tag.setString("RepairOreDicMaterial", "ingotIron");
        tag.setInteger("SummonedSwordColor", 16744192);


        mammon.addEnchantment(Enchantments.SHARPNESS, 1);
        mammon.addEnchantment(Enchantments.UNBREAKING, 2);
        mammon.addEnchantment(Enchantments.LOOTING, 2);
        mammon.addEnchantment(Enchantments.FORTUNE, 1);
        mammon.addEnchantment(Enchantments.PUNCH, 1);



        ItemStack custombladeRequired = new ItemStack(blade, 1, 0);

        NBTTagCompound reqTag = ItemSlashBlade.getItemTagCompound(custombladeRequired);

        ItemSlashBlade.KillCount.set(reqTag, 500);
        ItemSlashBlade.ProudSoul.set(reqTag, 1500);
        ItemSlashBlade.RepairCount.set(reqTag, 2);

        SlashBlade.registerCustomItemStack(name, mammon);
        ItemSlashBladeNamed.NamedBlades.add(name);

        SlashBlade.addRecipe(name,
                new RecipeAwakeBlade(new ResourceLocation("flammpfeil.slashblade", name), SlashBlade.getCustomBlade(name), custombladeRequired,
                        "GDG",
                        "SBS",
                        "#D#",
                        'S', SlashBlade.findItemStack(SlashBlade.modid, SlashBlade.SphereBladeSoulStr, 1),
                        'B', custombladeRequired,
                        'G', new ItemStack(Blocks.GOLD_BLOCK),
                        'D', new ItemStack(Items.DIAMOND),
                        '#', new ItemStack(Items.EMERALD)
                ));
    }
}
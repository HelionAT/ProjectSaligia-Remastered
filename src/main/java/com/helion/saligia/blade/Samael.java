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
public class Samael {
    String name = "flammpfeil.slashblade.named.samael";

    @SubscribeEvent
    public void InitKatana(LoadEvent.InitEvent event) {
        ItemStack samael = new ItemStack(SlashBlade.bladeNamed);
        NBTTagCompound tag = new NBTTagCompound();
        samael.setTagCompound(tag);
        ItemSlashBladeNamed.CurrentItemName.set(tag, name);
        ItemSlashBladeNamed.CustomMaxDamage.set(tag, 133);
        ItemSlashBlade.AttackAmplifier.set(tag, 12.0F);
        ItemSlashBladeNamed.IsDefaultBewitched.set(tag, true);
        ItemSlashBlade.BaseAttackModifier.set(tag, 6.0F);
        ItemSlashBlade.TextureName.set(tag, "named/samael/samael");
        ItemSlashBlade.ModelName.set(tag, "named/samael/samael");
        ItemSlashBlade.SpecialAttackType.set(tag, 4106);
        ItemSlashBlade.StandbyRenderType.set(tag, 3);
        SpecialEffects.addEffect(samael, SELoader.SEira);

        tag.setString("RepairOreDicMaterial", "ingotIron");
        tag.setInteger("SummonedSwordColor", 12326679);


        samael.addEnchantment(Enchantments.SHARPNESS, 1);
        samael.addEnchantment(Enchantments.UNBREAKING, 2);
        samael.addEnchantment(Enchantments.POWER, 2);
        samael.addEnchantment(Enchantments.FIRE_ASPECT, 2);



        ItemStack custombladeRequired = new ItemStack(blade, 1, 0);

        NBTTagCompound reqTag = ItemSlashBlade.getItemTagCompound(custombladeRequired);

        ItemSlashBlade.KillCount.set(reqTag, 500);
        ItemSlashBlade.ProudSoul.set(reqTag, 1500);
        ItemSlashBlade.RepairCount.set(reqTag, 2);

        SlashBlade.registerCustomItemStack(name, samael);
        ItemSlashBladeNamed.NamedBlades.add(name);

        SlashBlade.addRecipe(name,
                new RecipeAwakeBlade(new ResourceLocation("flammpfeil.slashblade", name), SlashBlade.getCustomBlade(name), custombladeRequired,
                        "TDT",
                        "SBS",
                        "XDX",
                        'S', SlashBlade.findItemStack(SlashBlade.modid, SlashBlade.SphereBladeSoulStr, 1),
                        'B', custombladeRequired,
                        'T', new ItemStack(Blocks.TNT),
                        'D', new ItemStack(Items.LAVA_BUCKET),
                        'X', new ItemStack(Items.BOW)
                ));
    }
}
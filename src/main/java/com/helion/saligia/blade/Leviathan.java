package com.helion.saligia.blade;

import com.helion.saligia.se.SELoader;
import mods.flammpfeil.slashblade.ItemSlashBladeNamed;
import mods.flammpfeil.slashblade.RecipeAwakeBlade;
import mods.flammpfeil.slashblade.SlashBlade;
import mods.flammpfeil.slashblade.item.ItemSlashBlade;
import mods.flammpfeil.slashblade.named.event.LoadEvent;
import mods.flammpfeil.slashblade.specialeffect.SpecialEffects;
import net.minecraft.init.Enchantments;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import static com.helion.saligia.CommonProxy.blade;

@SuppressWarnings("DataFlowIssue")
public class Leviathan {
    String name = "flammpfeil.slashblade.named.leviathan";

    @SubscribeEvent
    public void InitKatana(LoadEvent.InitEvent event) {
        ItemStack leviathan = new ItemStack(SlashBlade.bladeNamed);
        NBTTagCompound tag = new NBTTagCompound();
        leviathan.setTagCompound(tag);
        ItemSlashBladeNamed.CurrentItemName.set(tag, name);
        ItemSlashBladeNamed.CustomMaxDamage.set(tag, 133);
        ItemSlashBlade.AttackAmplifier.set(tag, 12.0F);
        ItemSlashBladeNamed.IsDefaultBewitched.set(tag, true);
        ItemSlashBlade.BaseAttackModifier.set(tag, 6.0F);
        ItemSlashBlade.TextureName.set(tag, "named/leviathan/leviathan");
        ItemSlashBlade.ModelName.set(tag, "named/leviathan/leviathan");
        ItemSlashBlade.SpecialAttackType.set(tag, 4103);
        ItemSlashBlade.StandbyRenderType.set(tag, 3);
        SpecialEffects.addEffect(leviathan, SELoader.SEinvidia);

        tag.setString("RepairOreDicMaterial", "ingotIron");
        tag.setInteger("SummonedSwordColor", 3715294);


        leviathan.addEnchantment(Enchantments.SHARPNESS, 3);
        leviathan.addEnchantment(Enchantments.UNBREAKING, 3);
        leviathan.addEnchantment(Enchantments.THORNS, 2);



        ItemStack custombladeRequired = new ItemStack(blade, 1, 0);

        NBTTagCompound reqTag = ItemSlashBlade.getItemTagCompound(custombladeRequired);

        ItemSlashBlade.KillCount.set(reqTag, 500);
        ItemSlashBlade.ProudSoul.set(reqTag, 1500);
        ItemSlashBlade.RepairCount.set(reqTag, 2);

        SlashBlade.registerCustomItemStack(name, leviathan);
        ItemSlashBladeNamed.NamedBlades.add(name);

        SlashBlade.addRecipe(name,
                new RecipeAwakeBlade(new ResourceLocation("flammpfeil.slashblade", name), SlashBlade.getCustomBlade(name), custombladeRequired,
                        "KWK",
                        "SBS",
                        "EWE",
                        'S', SlashBlade.findItemStack(SlashBlade.modid, SlashBlade.SphereBladeSoulStr, 1),
                        'B', custombladeRequired,
                        'E', new ItemStack(Items.IRON_SWORD),
                        'W', new ItemStack(Items.GHAST_TEAR),
                        'K', new ItemStack(Items.BLAZE_ROD)
                ));
    }
}
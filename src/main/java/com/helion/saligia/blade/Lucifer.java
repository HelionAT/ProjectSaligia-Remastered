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
public class Lucifer {
    String name = "flammpfeil.slashblade.named.lucifer";

    @SubscribeEvent
    public void InitKatana(LoadEvent.InitEvent event) {
        ItemStack lucifer = new ItemStack(SlashBlade.bladeNamed);
        NBTTagCompound tag = new NBTTagCompound();
        lucifer.setTagCompound(tag);
        ItemSlashBladeNamed.CurrentItemName.set(tag, name);
        ItemSlashBladeNamed.CustomMaxDamage.set(tag, 133);
        ItemSlashBlade.AttackAmplifier.set(tag, 12.0F);
        ItemSlashBladeNamed.IsDefaultBewitched.set(tag, true);
        ItemSlashBlade.BaseAttackModifier.set(tag, 6.0F);
        ItemSlashBlade.TextureName.set(tag, "named/lucifer/lucifer");
        ItemSlashBlade.ModelName.set(tag, "named/lucifer/lucifer");
        ItemSlashBlade.SpecialAttackType.set(tag, 4104);
        ItemSlashBlade.StandbyRenderType.set(tag, 3);
        SpecialEffects.addEffect(lucifer, SELoader.SEsuperbia);

        tag.setString("RepairOreDicMaterial", "ingotIron");
        tag.setInteger("SummonedSwordColor", 16776960);


        lucifer.addEnchantment(Enchantments.SHARPNESS, 2);
        lucifer.addEnchantment(Enchantments.POWER, 1);
        lucifer.addEnchantment(Enchantments.UNBREAKING, 5);
        lucifer.addEnchantment(Enchantments.KNOCKBACK, 2);



        ItemStack custombladeRequired = new ItemStack(blade, 1, 0);

        NBTTagCompound reqTag = ItemSlashBlade.getItemTagCompound(custombladeRequired);

        ItemSlashBlade.KillCount.set(reqTag, 500); // 杀敌数
        ItemSlashBlade.ProudSoul.set(reqTag, 1500); // 魂量
        ItemSlashBlade.RepairCount.set(reqTag, 2); // 修复次数

        SlashBlade.registerCustomItemStack(name, lucifer);
        ItemSlashBladeNamed.NamedBlades.add(name);

        SlashBlade.addRecipe(name,
                new RecipeAwakeBlade(new ResourceLocation("flammpfeil.slashblade", name), SlashBlade.getCustomBlade(name), custombladeRequired,
                        "HAH",
                        "SBS",
                        "EAE",
                        'S', SlashBlade.findItemStack(SlashBlade.modid, SlashBlade.SphereBladeSoulStr, 1),
                        'B', custombladeRequired,
                        'H', new ItemStack(Blocks.GLOWSTONE),
                        'A', new ItemStack(Items.NETHER_STAR),
                        'E', new ItemStack(Blocks.BOOKSHELF)
                ));
    }
}
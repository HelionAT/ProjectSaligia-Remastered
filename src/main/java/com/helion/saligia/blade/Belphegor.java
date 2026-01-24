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
public class Belphegor {
    String name = "flammpfeil.slashblade.named.belphegor";

    @SubscribeEvent
    public void InitKatana(LoadEvent.InitEvent event) {
        ItemStack belphegor = new ItemStack(SlashBlade.bladeNamed);
        NBTTagCompound tag = new NBTTagCompound();
        belphegor.setTagCompound(tag);
        ItemSlashBladeNamed.CurrentItemName.set(tag, name);
        ItemSlashBladeNamed.CustomMaxDamage.set(tag, 133);
        ItemSlashBlade.AttackAmplifier.set(tag, 2.0F);
        ItemSlashBladeNamed.IsDefaultBewitched.set(tag, true);
        ItemSlashBlade.BaseAttackModifier.set(tag, 1.0F);
        ItemSlashBlade.TextureName.set(tag, "named/belphegor/belphegor");
        ItemSlashBlade.ModelName.set(tag, "named/belphegor/belphegor");
        ItemSlashBlade.SpecialAttackType.set(tag, 4102);
        ItemSlashBlade.StandbyRenderType.set(tag, 3);
        SpecialEffects.addEffect(belphegor, SELoader.SEacedia);

        tag.setString("RepairOreDicMaterial", "ingotIron");
        tag.setInteger("SummonedSwordColor", 2302862);


        belphegor.addEnchantment(Enchantments.POWER, 4);
        belphegor.addEnchantment(Enchantments.UNBREAKING, 3);
        belphegor.addEnchantment(Enchantments.EFFICIENCY, 2);



        ItemStack custombladeRequired = new ItemStack(blade, 1, 0);

        NBTTagCompound reqTag = ItemSlashBlade.getItemTagCompound(custombladeRequired);

        ItemSlashBlade.KillCount.set(reqTag, 500);
        ItemSlashBlade.ProudSoul.set(reqTag, 1500);
        ItemSlashBlade.RepairCount.set(reqTag, 2);

        SlashBlade.registerCustomItemStack(name, belphegor);
        ItemSlashBladeNamed.NamedBlades.add(name);

        SlashBlade.addRecipe(name,
                new RecipeAwakeBlade(new ResourceLocation("flammpfeil.slashblade", name), SlashBlade.getCustomBlade(name), custombladeRequired,
                        "ERE",
                        "SBS",
                        "MRM",

                        'S', SlashBlade.findItemStack(SlashBlade.modid, SlashBlade.SphereBladeSoulStr, 1),
                        'B', custombladeRequired,
                        'E', new ItemStack(Items.BED),
                        'R', new ItemStack(Blocks.GOLDEN_RAIL),
                        'M', new ItemStack(Items.IRON_DOOR)
                ));
    }
}
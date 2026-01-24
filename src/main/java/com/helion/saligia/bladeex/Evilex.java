package com.helion.saligia.bladeex;

import com.helion.saligia.se.SELoader;
import mods.flammpfeil.slashblade.ItemSlashBladeNamed;
import mods.flammpfeil.slashblade.RecipeAwakeBlade;
import mods.flammpfeil.slashblade.SlashBlade;
import mods.flammpfeil.slashblade.item.ItemSlashBlade;
import mods.flammpfeil.slashblade.named.event.LoadEvent;
import mods.flammpfeil.slashblade.specialeffect.SpecialEffects;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import static com.helion.saligia.CommonProxy.blade;

@SuppressWarnings("DataFlowIssue")
public class Evilex {
    String name = "flammpfeil.slashblade.bladeex.evilex";

    @SubscribeEvent
    public void InitKatana(LoadEvent.InitEvent event) {
        ItemStack evilex = new ItemStack(SlashBlade.bladeNamed);
        NBTTagCompound tag = new NBTTagCompound();
        evilex.setTagCompound(tag);
        ItemSlashBladeNamed.CurrentItemName.set(tag, name);
        ItemSlashBladeNamed.CustomMaxDamage.set(tag, 133);
        ItemSlashBlade.AttackAmplifier.set(tag, 6.0F);
        ItemSlashBladeNamed.IsDefaultBewitched.set(tag, false);
        ItemSlashBlade.BaseAttackModifier.set(tag, 5.0F);
        ItemSlashBlade.TextureName.set(tag, "bladeex/evilex/evilex");
        ItemSlashBlade.ModelName.set(tag, "bladeex/evilex/evilex");
        ItemSlashBlade.SpecialAttackType.set(tag, 1);
        ItemSlashBlade.StandbyRenderType.set(tag, 3);
        SpecialEffects.addEffect(evilex, SELoader.SEsaligia);

        tag.setInteger("SummonedSwordColor", 0);




        ItemStack custombladeRequired = new ItemStack(blade, 1, 0);

        NBTTagCompound reqTag = ItemSlashBlade.getItemTagCompound(custombladeRequired);

        ItemSlashBlade.KillCount.set(reqTag, 500);
        ItemSlashBlade.RepairCount.set(reqTag, 5);

        SlashBlade.registerCustomItemStack(name, evilex);
        ItemSlashBladeNamed.NamedBlades.add(name);

        SlashBlade.addRecipe(name,
                new RecipeAwakeBlade(new ResourceLocation("flammpfeil.slashblade", name), SlashBlade.getCustomBlade(name), custombladeRequired,
                        "#O#",
                        "ZNZ",
                        "#O#",

                        'Z', SlashBlade.findItemStack(SlashBlade.modid, SlashBlade.IngotBladeSoulStr, 1),
                        'N', custombladeRequired,
                        '#', new ItemStack(Blocks.REDSTONE_BLOCK),
                        'O', new ItemStack(Blocks.OBSIDIAN)
                ));
    }
}
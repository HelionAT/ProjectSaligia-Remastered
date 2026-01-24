package com.helion.saligia.bladeex;

import com.helion.saligia.item.ItemGulaFragment;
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
public class Beelzebubex {
    String name = "flammpfeil.slashblade.bladeex.beelzebubex";
    String name2 = "flammpfeil.slashblade.named.beelzebub";
    String name3 = "flammpfeil.slashblade.bladeex.evilex";
    @SubscribeEvent
    public void InitKatana(LoadEvent.InitEvent event){
        ItemStack beelzebubex = new ItemStack(SlashBlade.bladeNamed);
        NBTTagCompound tag = new NBTTagCompound();
        beelzebubex.setTagCompound(tag);
        ItemSlashBladeNamed.CurrentItemName.set(tag, name);
        ItemSlashBladeNamed.CustomMaxDamage.set(tag, 203);
        ItemSlashBlade.AttackAmplifier.set(tag, 5.0F);
        ItemSlashBladeNamed.IsDefaultBewitched.set(tag, true);
        ItemSlashBlade.BaseAttackModifier.set(tag, 6.0F);
        ItemSlashBlade.TextureName.set(tag, "bladeex/beelzebubex/beelzebubex");
        ItemSlashBlade.ModelName.set(tag, "bladeex/beelzebubex/beelzebubex");
        ItemSlashBlade.SpecialAttackType.set(tag,4101);
        ItemSlashBlade.StandbyRenderType.set(tag, 2);
        SpecialEffects.addEffect(beelzebubex, SELoader.SEgula);
        SpecialEffects.addEffect(beelzebubex, SELoader.SEsaligia);

        tag.setInteger("SummonedSwordColor", 3329330);


        beelzebubex.addEnchantment(Enchantments.SHARPNESS, 6);
        beelzebubex.addEnchantment(Enchantments.UNBREAKING, 7);
        beelzebubex.addEnchantment(Enchantments.BANE_OF_ARTHROPODS, 5);



        ItemStack custombladeRequired = SlashBlade.getCustomBlade("flammpfeil.slashblade", name2);
        NBTTagCompound reqTag = ItemSlashBlade.getItemTagCompound(custombladeRequired);

        ItemSlashBlade.KillCount.set(reqTag, 10000);
        ItemSlashBlade.ProudSoul.set(reqTag, 35000);
        ItemSlashBlade.RepairCount.set(reqTag, 15);

        SlashBlade.registerCustomItemStack(name, beelzebubex);
        ItemSlashBladeNamed.NamedBlades.add(name);

        SlashBlade.addRecipe(name,
                new RecipeAwakeBlade(new ResourceLocation("flammpfeil.slashblade", name), SlashBlade.getCustomBlade(name), custombladeRequired,
                        "RAR",
                        "SBS",
                        "RXR",
                        'R',new ItemStack(ItemGulaFragment.GULA),
                        'S', SlashBlade.findItemStack(SlashBlade.modid, SlashBlade.SphereBladeSoulStr, 1),
                        'B', custombladeRequired,
                        'A', new ItemStack(ItemSaligiaSphere.SALIGIASPHERE),
                        'X', SlashBlade.getCustomBlade(name3)
                ));
                }
    }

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
public class Beelzebub {
    String name = "flammpfeil.slashblade.named.beelzebub";

    @SubscribeEvent
    public void InitKatana(LoadEvent.InitEvent event){
        ItemStack beelzebub = new ItemStack(SlashBlade.bladeNamed);
        NBTTagCompound tag = new NBTTagCompound();
        beelzebub.setTagCompound(tag);
        ItemSlashBladeNamed.CurrentItemName.set(tag, name);
        ItemSlashBladeNamed.CustomMaxDamage.set(tag, 133);
        ItemSlashBlade.AttackAmplifier.set(tag, 5.0F);
        ItemSlashBladeNamed.IsDefaultBewitched.set(tag, true);
        ItemSlashBlade.BaseAttackModifier.set(tag, 5.0F);
        ItemSlashBlade.TextureName.set(tag, "named/beelzebub/beelzebub");
        ItemSlashBlade.ModelName.set(tag, "named/beelzebub/beelzebub");
        ItemSlashBlade.SpecialAttackType.set(tag,4101);
        ItemSlashBlade.StandbyRenderType.set(tag, 3);
        SpecialEffects.addEffect(beelzebub, SELoader.SEgula);

        tag.setString("RepairOreDicMaterial", "ingotIron");
        tag.setInteger("SummonedSwordColor", 3329330);


        beelzebub.addEnchantment(Enchantments.SHARPNESS, 2);
        beelzebub.addEnchantment(Enchantments.UNBREAKING, 3);
        beelzebub.addEnchantment(Enchantments.BANE_OF_ARTHROPODS, 2);



        ItemStack custombladeRequired = new ItemStack(blade,1,0);

        NBTTagCompound reqTag = ItemSlashBlade.getItemTagCompound(custombladeRequired);

        ItemSlashBlade.KillCount.set(reqTag, 500);
        ItemSlashBlade.ProudSoul.set(reqTag, 1500);
        ItemSlashBlade.RepairCount.set(reqTag, 2);

        SlashBlade.registerCustomItemStack(name, beelzebub);
        ItemSlashBladeNamed.NamedBlades.add(name);

        SlashBlade.addRecipe(name,
                new RecipeAwakeBlade(new ResourceLocation("flammpfeil.slashblade", name), SlashBlade.getCustomBlade(name), custombladeRequired,
                        "PKP",
                        "SBS",
                        "CKC",
                        'S', SlashBlade.findItemStack(SlashBlade.modid, SlashBlade.SphereBladeSoulStr, 1),
                        'B', custombladeRequired,
                        'C', new ItemStack(Items.CAKE),
                        'P', new ItemStack(Items.COOKED_PORKCHOP),
                        'K', new ItemStack(Items.COOKED_BEEF)
        ));
    }
}
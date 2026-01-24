package com.helion.saligia.se;

import mods.flammpfeil.slashblade.item.ItemSlashBlade;
import mods.flammpfeil.slashblade.specialeffect.ISpecialEffect;
import mods.flammpfeil.slashblade.specialeffect.SpecialEffects;
import mods.flammpfeil.slashblade.util.SlashBladeEvent;
import mods.flammpfeil.slashblade.util.SlashBladeHooks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import static mods.flammpfeil.slashblade.specialeffect.SpecialEffects.State.*;

public class SEsuperbia implements ISpecialEffect {
    private static final String EffectKey = "SEsuperbia";

    private boolean useBlade(ItemSlashBlade.ComboSequence sequence) {
        if (sequence == null) return false;
        if (sequence.useScabbard) return false;
        if (sequence == ItemSlashBlade.ComboSequence.None) return false;
        return (sequence != ItemSlashBlade.ComboSequence.Noutou);
    }

    @SubscribeEvent
    public void onImpactEffectEvent(SlashBladeEvent.ImpactEffectEvent event) {
        if (!useBlade(event.sequence)) {
            return;
        }

        if (!(event.user instanceof EntityPlayer)) {
            return;
        }

        EntityPlayer player = (EntityPlayer) event.user;

        switch (SpecialEffects.isEffective(player, event.blade, this)) {
            case None:
                return;

            case NonEffective:
                if (event.target.getRNG().nextInt(2) == 0) {
                    event.target.addPotionEffect(new PotionEffect(
                            MobEffects.BLINDNESS,
                            50,
                            0,
                            false,
                            true
                    ));

                    player.addExperience(1);
                }
                break;

            case Effective:
                if (event.target.getRNG().nextInt(5) == 0) {
                    event.target.addPotionEffect(new PotionEffect(
                            MobEffects.BLINDNESS,
                            50,
                            0,
                            false,
                            true
                    ));

                    player.addExperience(3);
                }
                break;
        }
    }

    @Override
    public void register() {
        SlashBladeHooks.EventBus.register(this);
    }

    @Override
    public int getDefaultRequiredLevel() {
        return 30;
    }

    @Override
    public String getEffectKey() {
        return EffectKey;
    }
}
package com.helion.saligia.se;

import mods.flammpfeil.slashblade.item.ItemSlashBlade;
import mods.flammpfeil.slashblade.specialeffect.ISpecialEffect;
import mods.flammpfeil.slashblade.specialeffect.SpecialEffects;
import mods.flammpfeil.slashblade.util.SlashBladeEvent;
import mods.flammpfeil.slashblade.util.SlashBladeHooks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class SEluxuria implements ISpecialEffect {
    private static final String EffectKey = "SEluxuria";

    private boolean useBlade(ItemSlashBlade.ComboSequence sequence) {
        if (sequence.useScabbard)
            return false;
        if (sequence == ItemSlashBlade.ComboSequence.None)
            return false;
        return (sequence != ItemSlashBlade.ComboSequence.Noutou);
    }

    @SubscribeEvent
    public void onImpactEffectEvent(SlashBladeEvent.ImpactEffectEvent event) {
        if (!useBlade(event.sequence))
            return;
        if (!SpecialEffects.isPlayer((Entity)event.user))
            return;
        EntityPlayer player = (EntityPlayer)event.user;
        switch (SpecialEffects.isEffective(player, event.blade, this)) {
            case None:
                return;
            case NonEffective:
                if (event.target.getRNG().nextInt(2) == 0)
                    break;
                return;
            case Effective:
                if (event.target.getRNG().nextInt(5) == 0)
                    break;
                event.target.addPotionEffect(new PotionEffect(MobEffects.POISON, 100, 2));
                player.attackTargetEntityWithCurrentItem((Entity)event.target);
                break;
        }
    }

    public void register() {
        SlashBladeHooks.EventBus.register(this);
    }

    public int getDefaultRequiredLevel() {
        return 30;
    }

    public String getEffectKey() {
        return EffectKey;
    }
}

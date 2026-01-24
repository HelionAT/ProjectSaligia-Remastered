package com.helion.saligia.se;

import mods.flammpfeil.slashblade.item.ItemSlashBlade;
import mods.flammpfeil.slashblade.specialeffect.ISpecialEffect;
import mods.flammpfeil.slashblade.specialeffect.SpecialEffects;
import mods.flammpfeil.slashblade.util.SlashBladeEvent;
import mods.flammpfeil.slashblade.util.SlashBladeHooks;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.FoodStats;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Mod.EventBusSubscriber
public class SEgula implements ISpecialEffect {
    private static final String EffectKey = "SEgula";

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
        if (!(event.user instanceof EntityPlayer))
            return;

        EntityPlayer player = (EntityPlayer) event.user;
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
                FoodStats foodStats = player.getFoodStats();
                foodStats.addStats(2, 0.5f);
                player.attackTargetEntityWithCurrentItem(event.target);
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
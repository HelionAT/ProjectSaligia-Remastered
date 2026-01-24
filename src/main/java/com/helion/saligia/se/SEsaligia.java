package com.helion.saligia.se;

import mods.flammpfeil.slashblade.item.ItemSlashBlade;
import mods.flammpfeil.slashblade.specialeffect.ISpecialEffect;
import mods.flammpfeil.slashblade.specialeffect.SpecialEffects;
import mods.flammpfeil.slashblade.util.SlashBladeEvent;
import mods.flammpfeil.slashblade.util.SlashBladeHooks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class SEsaligia implements ISpecialEffect {
    private static final String EffectKey = "SEsaligia";

    private boolean useBlade(ItemSlashBlade.ComboSequence sequence) {
        if (sequence == null) return false;
        if (sequence.useScabbard) return false;
        if (sequence == ItemSlashBlade.ComboSequence.None) return false;
        return (sequence != ItemSlashBlade.ComboSequence.Noutou);
    }

    @SubscribeEvent
    public void onUpdateItemSlashBlade(SlashBladeEvent.OnUpdateEvent event) {
        if (!(event.entity instanceof EntityPlayer)) {
            return;
        }

        EntityPlayer player = (EntityPlayer) event.entity;
        World world = player.world;

        ItemStack blade = event.blade;
        if (blade.isEmpty()) return;

        NBTTagCompound tag = ItemSlashBlade.getItemTagCompound(blade);
        if (tag == null) return;

        if (!useBlade(ItemSlashBlade.getComboSequence(tag))) {
            return;
        }

        switch (SpecialEffects.isEffective(player, event.blade, this)) {
            case None:
                return;

            case NonEffective:
                return;

            case Effective:
                if (player.getRNG().nextInt(4) == 0) {
                    player.addPotionEffect(new PotionEffect(
                            MobEffects.SPEED,
                            75,
                            0,
                            false,
                            true
                    ));

                    player.addPotionEffect(new PotionEffect(
                            MobEffects.WATER_BREATHING,
                            75,
                            1,
                            false,
                            true
                    ));

                    player.addPotionEffect(new PotionEffect(
                            MobEffects.FIRE_RESISTANCE,
                            75,
                            1,
                            false,
                            true
                    ));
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
        return 25; }

    @Override
    public String getEffectKey() {
        return EffectKey;
    }
}
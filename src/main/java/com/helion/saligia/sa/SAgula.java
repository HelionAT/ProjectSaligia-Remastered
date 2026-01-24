package com.helion.saligia.sa;

import mods.flammpfeil.slashblade.ability.StylishRankManager;
import mods.flammpfeil.slashblade.item.ItemSlashBlade;
import mods.flammpfeil.slashblade.specialattack.SpecialAttackBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;

public class SAgula extends SpecialAttackBase {
    public static String AttackType = StylishRankManager.AttackTypes.registerAttackType("Provoke", -1.0F);

    @Override
    public String toString() {
        return "SAgula";
    }

    @Override
    public void doSpacialAttack(ItemStack stack, EntityPlayer player) {
        NBTTagCompound tag = ItemSlashBlade.getItemTagCompound(stack);
        World world = player.world;
        int cost = -20;

        if (ItemSlashBlade.ProudSoul.tryAdd(tag, cost, false)) {

            for (int i = 0; i < 20; i++) {
                double d0 = player.getRNG().nextGaussian() * 0.02D;
                double d1 = player.getRNG().nextGaussian() * 0.02D;
                double d2 = player.getRNG().nextGaussian() * 0.02D;
                double d3 = 10.0D;
                world.spawnParticle(
                        net.minecraft.util.EnumParticleTypes.SPELL_WITCH,
                        player.posX + (player.getRNG().nextFloat() * player.width * 2.0F) - player.width - d0 * d3,
                        player.posY,
                        player.posZ + (player.getRNG().nextFloat() * player.width * 2.0F) - player.width - d2 * d3,
                        d0, d1, d2
                );
            }
            StylishRankManager.setNextAttackType(player, AttackType);
            StylishRankManager.doAttack(player);
        } else {
            for (int i = 0; i < 20; i++) {
                double d0 = player.getRNG().nextGaussian() * 0.02D;
                double d1 = player.getRNG().nextGaussian() * 0.02D;
                double d2 = player.getRNG().nextGaussian() * 0.02D;
                double d3 = 10.0D;
                world.spawnParticle(
                        net.minecraft.util.EnumParticleTypes.SPELL_INSTANT,
                        player.posX + (player.getRNG().nextFloat() * player.width * 2.0F) - player.width - d0 * d3,
                        player.posY,
                        player.posZ + (player.getRNG().nextFloat() * player.width * 2.0F) - player.width - d2 * d3,
                        d0, d1, d2
                );
            }
        }



        player.addPotionEffect(new PotionEffect(MobEffects.INSTANT_HEALTH, 1, 1, true, false));
        player.addPotionEffect(new PotionEffect(MobEffects.HUNGER, 250, 3, true, false));
        player.addPotionEffect(new PotionEffect(MobEffects.RESISTANCE, 150, 1, true, false));

        ItemSlashBlade.setComboSequence(tag, ItemSlashBlade.ComboSequence.Battou);
    }
}
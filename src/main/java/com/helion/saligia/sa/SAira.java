package com.helion.saligia.sa;

import mods.flammpfeil.slashblade.entity.EntitySpearManager;
import mods.flammpfeil.slashblade.item.ItemSlashBlade;
import mods.flammpfeil.slashblade.specialattack.SpecialAttackBase;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;

public class SAira extends SpecialAttackBase {

    @Override
    public String toString() {
        return "SAira";
    }

    @Override
    public void doSpacialAttack(ItemStack stack, EntityPlayer player) {
        World world = player.world;
        NBTTagCompound tag = ItemSlashBlade.getItemTagCompound(stack);

        double playerDist = 1.1D;
        float attackDist = (float)(playerDist / 3.0D);

        if (!player.onGround) {
            playerDist *= 0.35D;
        }

        player.motionX = -Math.sin(Math.toRadians(player.rotationYaw)) * playerDist;
        player.motionZ = Math.cos(Math.toRadians(player.rotationYaw)) * playerDist;

        if (!world.isRemote) {
            final int cost = -30;

            if (!ItemSlashBlade.ProudSoul.tryAdd(tag, cost, false)) {
                ItemSlashBlade.damageItem(stack, 20, player);
            }

            ItemSlashBlade blade = (ItemSlashBlade)stack.getItem();

            player.addPotionEffect(new PotionEffect(MobEffects.STRENGTH, 120, 3, true, true));
            player.addPotionEffect(new PotionEffect(MobEffects.INSTANT_DAMAGE, 1, 1, true, true));
            player.addPotionEffect(new PotionEffect(MobEffects.RESISTANCE, 150, 1, true, true));

            EntitySpearManager entityDA = new EntitySpearManager(world, (EntityLivingBase)player, false);
            entityDA.setLifeTime(10);
            if (entityDA != null)
                world.spawnEntity(entityDA);

        ItemSlashBlade.setComboSequence(tag, ItemSlashBlade.ComboSequence.SlashEdge);
    }
}}
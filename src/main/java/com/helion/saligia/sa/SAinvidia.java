package com.helion.saligia.sa;

import mods.flammpfeil.slashblade.specialattack.SpecialAttackBase;
import mods.flammpfeil.slashblade.item.ItemSlashBlade;
import mods.flammpfeil.slashblade.entity.EntityDrive;
import mods.flammpfeil.slashblade.entity.EntityMaximumBetManager;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Enchantments;
import net.minecraft.init.MobEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;

import static mods.flammpfeil.slashblade.ability.StylishRankManager.getStylishRank;

public class SAinvidia extends SpecialAttackBase {

    private final float speed;
    private final int lifetime;
    private final boolean multihit;
    private final ItemSlashBlade.ComboSequence setCombo;

    public SAinvidia(float speed, int lifetime, boolean multihit, ItemSlashBlade.ComboSequence setCombo) {
        this.speed = speed;
        this.lifetime = lifetime;
        this.multihit = multihit;
        this.setCombo = setCombo;
    }

    @Override
    public String toString() {
        return "SAinvidia";
    }

    @Override
    public void doSpacialAttack(ItemStack stack, EntityPlayer player) {
        World world = player.world;
        NBTTagCompound tag = ItemSlashBlade.getItemTagCompound(stack);

        if (!world.isRemote) {
            int cost = -10;

            if (!ItemSlashBlade.ProudSoul.tryAdd(tag, -10, false)) {
                ItemSlashBlade.damageItem(stack, 1, player);
            }

            ItemSlashBlade blade = (ItemSlashBlade)stack.getItem();

            float baseModif = blade.getBaseAttackModifiers(tag);

            int level = EnchantmentHelper.getEnchantmentLevel(Enchantments.POWER, stack);

            float magicDamage = baseModif;

            int rank = getStylishRank(player);

            if (5 <= rank) {
                magicDamage += ItemSlashBlade.AttackAmplifier.get(tag) * (3.0F + level / 3.0F);
            }

            EntityDrive entityDrive = new EntityDrive(world, player, magicDamage, this.multihit, 90.0F - this.setCombo.swingDirection);

            if (entityDrive != null) {
                entityDrive.setInitialSpeed(this.speed);
                entityDrive.setLifeTime(this.lifetime);
                world.spawnEntity(entityDrive);
            }
        }

        if (!world.isRemote) {
            int cost = -10;

            if (!ItemSlashBlade.ProudSoul.tryAdd(tag, -1, false)) {
                ItemSlashBlade.damageItem(stack, 1, player);
            }

            ItemSlashBlade blade = (ItemSlashBlade)stack.getItem();

            EntityMaximumBetManager entityDA = new EntityMaximumBetManager(world, player);

            if (entityDA != null) {
                world.spawnEntity(entityDA);
            }
        }

        if (!world.isRemote) {
            int cost = -10;

            if (!ItemSlashBlade.ProudSoul.tryAdd(tag, -10, false)) {
                ItemSlashBlade.damageItem(stack, 10, player);
            }

            ItemSlashBlade blade = (ItemSlashBlade)stack.getItem();

            float baseModif = blade.getBaseAttackModifiers(tag);

            int level = Math.max(1, EnchantmentHelper.getEnchantmentLevel(Enchantments.POWER, stack));

            float magicDamage = baseModif / 2.0F;

            int rank = getStylishRank(player);

            if (5 <= rank) {
                magicDamage = (float)(magicDamage + ItemSlashBlade.AttackAmplifier.get(tag) * (1.0D + (level / 2.0F)));
            }

            float[] speeds = { 1.0F, 2.0F, 3.0F };

            for (int i = 0; i < speeds.length; i++) {
                EntityDrive entityDrive1 = new EntityDrive(world, player, magicDamage, true, 0.0F);
                entityDrive1.setInitialSpeed(speeds[i]);

                if (entityDrive1 != null) {
                    world.spawnEntity(entityDrive1);


                    player.addPotionEffect(new PotionEffect(MobEffects.SPEED, 150, 1, true, true));
                    player.addPotionEffect(new PotionEffect(MobEffects.WEAKNESS, 150, 1, true, true));
                }
            }

            EntityDrive entityDrive = new EntityDrive(world, player, magicDamage, true, 0.0F);
            entityDrive.setInitialSpeed(3.0F);

            if (entityDrive != null) {
                world.spawnEntity(entityDrive);
            }
        }

        ItemSlashBlade.setComboSequence(tag, ItemSlashBlade.ComboSequence.SlashEdge);
        ItemSlashBlade.setComboSequence(tag, this.setCombo);
    }
}
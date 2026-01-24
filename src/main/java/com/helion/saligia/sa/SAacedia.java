package com.helion.saligia.sa;

import mods.flammpfeil.slashblade.ability.StylishRankManager;
import mods.flammpfeil.slashblade.entity.EntityWitherSword;
import mods.flammpfeil.slashblade.item.ItemSlashBlade;
import mods.flammpfeil.slashblade.specialattack.SpecialAttackBase;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Enchantments;
import net.minecraft.init.MobEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;

public class SAacedia extends SpecialAttackBase {

    @Override
    public String toString() {
        return "SAacedia";
    }

    @Override
    public void doSpacialAttack(ItemStack stack, EntityPlayer player) {
        World world = player.world;
        NBTTagCompound tag = ItemSlashBlade.getItemTagCompound(stack);

        double playerDist = -7.0D;
        float attackDist = (float)(playerDist / 3.0D);

        if (!player.onGround) {
            playerDist *= 0.35D;
        }

        player.motionX = -Math.sin(Math.toRadians(player.rotationYaw)) * playerDist;
        player.motionZ = Math.cos(Math.toRadians(player.rotationYaw)) * playerDist;

        if (!world.isRemote) {
            int cost = -20;

            if (!ItemSlashBlade.ProudSoul.tryAdd(tag, -20, false)) {
                ItemSlashBlade.damageItem(stack, 10, player);
            }

            ItemSlashBlade blade = (ItemSlashBlade)stack.getItem();

            player.addPotionEffect(new PotionEffect(MobEffects.SLOWNESS, 100, 1, true, true));
            player.addPotionEffect(new PotionEffect(MobEffects.MINING_FATIGUE, 50, 1, true, true));

            Entity target = null;

            int entityId = ItemSlashBlade.TargetEntityId.get(tag);

            if (entityId != 0) {
                Entity tmp = world.getEntityByID(entityId);

                if (tmp != null && tmp.getDistance(player) < 30.0F) {
                    target = tmp;
                }

                if (target != null) {

                    ItemSlashBlade.setComboSequence(tag, ItemSlashBlade.ComboSequence.SlashDim);
                    StylishRankManager.setNextAttackType(player, StylishRankManager.AttackTypes.PhantomSword);
                    blade.attackTargetEntity(stack, target, player, true);
                    player.attackTargetEntityWithCurrentItem(target);
                    player.addPotionEffect(new PotionEffect(MobEffects.SLOWNESS, 100, 1, true, true));
                    player.addPotionEffect(new PotionEffect(MobEffects.MINING_FATIGUE, 100, 1, true, true));

                    target.motionX = 0.0D;
                    target.motionY = 0.7D;
                    target.motionZ = 0.0D;

                    if (target instanceof EntityLivingBase) {
                        EntityLivingBase livingTarget = (EntityLivingBase)target;
                        blade.setDaunting(livingTarget);
                        livingTarget.hurtTime = 0;
                    }

                    int level = EnchantmentHelper.getEnchantmentLevel(Enchantments.POWER, stack);
                    float magicDamage = 5.0F + ItemSlashBlade.AttackAmplifier.get(tag) * level / 2.0F;
                    int count = 1 + StylishRankManager.getStylishRank(player);

                    for (int i = 0; i < count; i++) {

                        if (!world.isRemote) {

                            boolean isBurst = (i % 2 == 0);

                            EntityWitherSword entityDrive = new EntityWitherSword(world, player, magicDamage, 12.0F);

                            if (entityDrive != null) {

                                entityDrive.setInterval(7 + i * 2);
                                entityDrive.setLifeTime(30);


                                int color = -2302862;
                                entityDrive.setColor(color);
                                entityDrive.setBurst(isBurst);
                                entityDrive.setTargetEntityId(target.getEntityId());

                                world.spawnEntity(entityDrive);
                            }
                        }
                    }
                }
            }

            ItemSlashBlade.setComboSequence(tag, ItemSlashBlade.ComboSequence.Kiriage);
        }
    }
}
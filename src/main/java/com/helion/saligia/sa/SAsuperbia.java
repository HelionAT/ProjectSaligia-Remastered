package com.helion.saligia.sa;

import mods.flammpfeil.slashblade.ability.StylishRankManager;
import mods.flammpfeil.slashblade.entity.EntityDrive;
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
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.World;

public class SAsuperbia extends SpecialAttackBase {

    @Override
    public String toString() {
        return "SAsuperbia";
    }

    @Override
    public void doSpacialAttack(ItemStack stack, EntityPlayer player) {
        World world = player.world;

        NBTTagCompound tag = ItemSlashBlade.getItemTagCompound(stack);

        if (!world.isRemote) {
            ItemSlashBlade blade = (ItemSlashBlade)stack.getItem();
            Entity target = null;

            int entityId = ItemSlashBlade.TargetEntityId.get(tag);
            if (entityId != 0) {
                Entity tmp = world.getEntityByID(entityId);
                if (tmp != null && tmp.getDistance(player) < 30.0F) {
                    target = tmp;
                }
            }

            if (target != null) {
                ItemSlashBlade.setComboSequence(tag, ItemSlashBlade.ComboSequence.SlashDim);

                int cost = -20;
                if (!ItemSlashBlade.ProudSoul.tryAdd(tag, -20, false)) {
                    ItemSlashBlade.damageItem(stack, 10, player);
                }

                StylishRankManager.setNextAttackType(player, StylishRankManager.AttackTypes.PhantomSword);

                blade.attackTargetEntity(stack, target, player, true);
                player.attackTargetEntityWithCurrentItem(target);

                target.motionX = 0.0D;
                target.motionY = 0.0D;
                target.motionZ = 0.0D;

                if (target instanceof EntityLivingBase) {
                    EntityLivingBase livingTarget = (EntityLivingBase) target;
                    blade.setDaunting(livingTarget);

                }

                int level = EnchantmentHelper.getEnchantmentLevel(Enchantments.SHARPNESS, stack);
                float magicDamage = 1.0F + ItemSlashBlade.AttackAmplifier.get(tag) * level / 5.0F;

                int count = 1 + StylishRankManager.getStylishRank(player);

                for (int i = 0; i < count; i++) {
                    boolean isBurst = (i % 2 == 0);
                    EntityWitherSword entityDrive = new EntityWitherSword(world, player, magicDamage, 90.0F);

                    if (entityDrive != null) {
                        entityDrive.setInterval(7 + i * 2);
                        entityDrive.setLifeTime(30);
                        int color = isBurst ? -16776960 : -14276889;
                        entityDrive.setColor(color);
                        entityDrive.setBurst(isBurst);
                        entityDrive.setTargetEntityId(target.getEntityId());

                        world.spawnEntity(entityDrive);

                        player.addPotionEffect(new PotionEffect(MobEffects.BLINDNESS, 100, 1, true, true));
                    }
                }

                AxisAlignedBB bb = player.getEntityBoundingBox().grow(10.0D, 0.5D, 10.0D);

                for (int j = 0; j < 6; j++) {
                    EntityDrive entityDrive = new EntityDrive(world, player, magicDamage, true, 0.0F);
                    entityDrive.setLocationAndAngles(
                            player.posX,
                            player.posY + player.getEyeHeight() / 2.0D,
                            player.posZ,
                            player.rotationYaw + (60 * j),
                            0.0F
                    );
                    entityDrive.setDriveVector(0.5F);
                    entityDrive.setLifeTime(20);
                    entityDrive.setIsMultiHit(true);
                    entityDrive.setRoll(90.0F);

                    if (entityDrive != null) {
                        world.spawnEntity(entityDrive);
                    }
                }
            }
        }

        ItemSlashBlade.setComboSequence(tag, ItemSlashBlade.ComboSequence.Battou);
    }
}
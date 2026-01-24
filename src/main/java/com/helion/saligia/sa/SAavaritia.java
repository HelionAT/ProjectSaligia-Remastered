package com.helion.saligia.sa;

import mods.flammpfeil.slashblade.ability.UntouchableTime;
import mods.flammpfeil.slashblade.entity.EntityJudgmentCutManager;
import mods.flammpfeil.slashblade.entity.EntitySakuraEndManager;
import mods.flammpfeil.slashblade.entity.EntitySlashDimension;
import mods.flammpfeil.slashblade.item.ItemSlashBlade;
import mods.flammpfeil.slashblade.specialattack.SpecialAttackBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Enchantments;
import net.minecraft.init.MobEffects;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.EntitySelectors;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import java.util.List;

public class SAavaritia extends SpecialAttackBase {

    @Override
    public String toString() {
        return "SAavaritia";
    }

    @Override
    public void doSpacialAttack(ItemStack stack, EntityPlayer player) {
        World world = player.world;
        NBTTagCompound tag = ItemSlashBlade.getItemTagCompound(stack);

        Entity target = null;
        int entityId = ItemSlashBlade.TargetEntityId.get(tag);

        if (entityId != 0) {
            Entity tmp = world.getEntityByID(entityId);
            if (tmp != null && tmp.getDistance(player) < 30.0F) {
                target = tmp;
            }
        }

        if (target == null) {
            target = getEntityToWatch(player);
        }

        if (target == null) {
            ItemSlashBlade.setComboSequence(tag, ItemSlashBlade.ComboSequence.SlashDim);
            player.playSound(SoundEvents.ENTITY_ENDERMEN_TELEPORT, 0.5F, 1.0F);

            int cost = -10;
            if (!ItemSlashBlade.ProudSoul.tryAdd(tag, -10, false)) {
                ItemSlashBlade.damageItem(stack, 5, player);
            }

            if (!world.isRemote) {
                int level = EnchantmentHelper.getEnchantmentLevel(Enchantments.POWER, stack);
                float magicDamage = 1.0F + ItemSlashBlade.AttackAmplifier.get(tag) * (0.5F + level / 5.0F);
                EntitySlashDimension dim = new EntitySlashDimension(world, player, magicDamage);

                if (dim != null) {
                    Vec3d pos = player.getLookVec();
                    float scale = 10.0F;

                    pos = new Vec3d(pos.x * scale, pos.y * scale, pos.z * scale);

                    pos = pos.addVector(player.posX, player.posY + player.getEyeHeight(), player.posZ);

                    Vec3d offset = new Vec3d(player.posX, player.posY + player.getEyeHeight(), player.posZ);
                    Vec3d look = player.getLookVec();
                    Vec3d offsettedLook = offset.addVector(look.x * 5.0D, look.y * 5.0D, look.z * 5.0D);

                    RayTraceResult movingobjectposition = world.rayTraceBlocks(offset, offsettedLook);

                    if (movingobjectposition != null && movingobjectposition.typeOfHit == RayTraceResult.Type.BLOCK) {
                        BlockPos blockPos = movingobjectposition.getBlockPos();
                        IBlockState blockState = world.getBlockState(blockPos);

                        if (blockState.isFullBlock()) {
                            Vec3d tmppos = movingobjectposition.hitVec;

                            if (1.0D < tmppos.distanceTo(new Vec3d(player.posX, player.posY, player.posZ))) {
                                pos = tmppos;
                            }
                        }
                    }

                    dim.setPosition(pos.x, pos.y, pos.z);
                    dim.setLifeTime(10);
                    dim.setIsSlashDimension(true);
                    world.spawnEntity(dim);
                }
            }
        }
        else {
            ItemSlashBlade.setComboSequence(tag, ItemSlashBlade.ComboSequence.SlashDim);
            world.playSound(null, player.posX, player.posY, player.posZ, SoundEvents.ENTITY_ENDERMEN_TELEPORT, SoundCategory.PLAYERS, 0.5F, 1.0F);

            int cost = -10;
            if (!ItemSlashBlade.ProudSoul.tryAdd(tag, -10, false)) {
                ItemSlashBlade.damageItem(stack, 5, player);
            }

            AxisAlignedBB bb = target.getEntityBoundingBox().expand(2.0D, 0.25D, 2.0D);

            List<Entity> list = world.getEntitiesWithinAABBExcludingEntity(player, bb);

            if (EntitySelectors.IS_ALIVE.and(EntitySelectors.CAN_AI_TARGET).test(target)){
                if (!list.contains(target)) {
                    list.add(target);
                }
            }

            ItemSlashBlade blade = (ItemSlashBlade)stack.getItem();

            if (!target.world.isRemote) {
                int level = EnchantmentHelper.getEnchantmentLevel(Enchantments.POWER, stack);
                float magicDamage = 0.5F + ItemSlashBlade.AttackAmplifier.get(tag) * level / 5.0F;

                EntitySlashDimension dim = new EntitySlashDimension(world, player, magicDamage);
                if (dim != null) {
                    dim.setPosition(target.posX, target.posY + target.height / 2.0D, target.posZ);
                    dim.setLifeTime(10);
                    world.spawnEntity(dim);
                }
            }
        }

        if (!world.isRemote) {
            int cost = -10;
            if (!ItemSlashBlade.ProudSoul.tryAdd(tag, -10, false)) {
                ItemSlashBlade.damageItem(stack, 10, player);
            }

            ItemSlashBlade blade = (ItemSlashBlade)stack.getItem();

            player.addPotionEffect(new PotionEffect(MobEffects.WITHER, 60, 0, true, true));

            EntitySakuraEndManager entityDA = new EntitySakuraEndManager(world, player);
            if (entityDA != null) {
                world.spawnEntity(entityDA);
            }
        }
    }

    private Entity getEntityToWatch(EntityPlayer player) {
        World world = player.world;
        Entity target = null;

        for (int dist = 2; dist < 20; dist += 2) {
            AxisAlignedBB bb = player.getEntityBoundingBox().expand(2.0D, 0.25D, 2.0D);

            Vec3d vec = player.getLookVec();
            vec = vec.normalize();

            bb = bb.offset(vec.x * dist, vec.y * dist, vec.z * dist);

            List<Entity> list = world.getEntitiesWithinAABBExcludingEntity(player, bb);

            if (!list.isEmpty()) {
                target = list.get(0);
                break;
            }
        }

        return target;
    }

    public void doSuperSpecialAttack(ItemStack stack, EntityPlayer player) {
        EntityJudgmentCutManager entityDA = new EntityJudgmentCutManager(player.world, player);
        if (entityDA != null) {
            player.world.spawnEntity(entityDA);
        }

        UntouchableTime.setUntouchableTime(player, 30, true);
    }
}
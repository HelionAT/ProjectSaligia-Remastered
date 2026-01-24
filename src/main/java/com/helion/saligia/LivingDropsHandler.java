package com.helion.saligia;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.entity.monster.*;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.DamageSource;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Random;

import static com.helion.saligia.item.ItemAcediaFragment.ACEDIA;
import static com.helion.saligia.item.ItemAvaritiaFragment.AVARITIA;
import static com.helion.saligia.item.ItemGulaFragment.GULA;
import static com.helion.saligia.item.ItemInvidiaFragment.INVIDIA;
import static com.helion.saligia.item.ItemIraFragment.IRA;
import static com.helion.saligia.item.ItemLuxuriaFragment.LUXURIA;
import static com.helion.saligia.item.ItemSuperbiaFragment.SUPERBIA;


@Mod.EventBusSubscriber
public class LivingDropsHandler {

        @SubscribeEvent
    public void onPassiveDrop(LivingDropsEvent event) {
        DamageSource source = event.getSource();
        EntityLivingBase entity = event.getEntityLiving();

        if (!(source.getTrueSource() instanceof EntityPlayer)) {
            return;
        }

        Random rand = entity.getRNG();
        float chance = rand.nextFloat();

        // 根据实体类型和概率掉落物品


            if (entity instanceof EntityEnderman && chance < 0.15F) {
                addDrop(event, SUPERBIA, 1);
            }
            else if (entity instanceof EntityBlaze && chance < 0.15F) {
                addDrop(event, IRA, 1);
            }
            else if (entity instanceof EntitySilverfish && chance < 0.15F) {
                addDrop(event, ACEDIA, 1);
            }
            else if (entity instanceof EntityZombie && chance < 0.05F) {
                addDrop(event, GULA, 1);
            }
            else if (entity instanceof EntityVillager && chance < 0.3F) {
                addDrop(event, AVARITIA, 1);
            }
            else if (entity instanceof EntityWitch && chance < 0.75F) {
                addDrop(event, LUXURIA, 1);
            }
            else if (entity instanceof EntityWither && chance <= 1.0F) {
                addDrop(event, INVIDIA, 1);
            }
        }



    private void addDrop(LivingDropsEvent event, Item item, int count) {
        ItemStack stack = new ItemStack(item, count);
        event.getEntityLiving().entityDropItem(stack, 0.0F);
    }
}

package com.helion.saligia.sa;

import mods.flammpfeil.slashblade.item.ItemSlashBlade;
import mods.flammpfeil.slashblade.named.event.LoadEvent.InitEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class SALoader {
    @SubscribeEvent
    public void InitSA(InitEvent event){
        ItemSlashBlade.specialAttacks.put(4100, new SAluxuria());
        ItemSlashBlade.specialAttacks.put(4101, new SAgula());
        ItemSlashBlade.specialAttacks.put(4102, new SAacedia());
        ItemSlashBlade.specialAttacks.put(4103, new SAinvidia(1.5F, 40, true, ItemSlashBlade.ComboSequence.SSlashBlade));
        ItemSlashBlade.specialAttacks.put(4104, new SAsuperbia());
        ItemSlashBlade.specialAttacks.put(4105, new SAavaritia());
        ItemSlashBlade.specialAttacks.put(4106, new SAira());

    }
}
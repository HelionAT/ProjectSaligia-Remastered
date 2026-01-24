package com.helion.saligia;

import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class LivingDropEvent {
    public static double rand;

    @SubscribeEvent
    public void onPassiveDrop(LivingDropsEvent event) {}
}

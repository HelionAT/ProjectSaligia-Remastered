package com.helion.saligia;

import com.helion.saligia.blade.*;
import com.helion.saligia.bladeex.*;
import com.helion.saligia.sa.SALoader;
import mods.flammpfeil.slashblade.SlashBlade;
import net.minecraft.init.Enchantments;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

public class BladeLoader {
    public BladeLoader(FMLPreInitializationEvent event) {
        SlashBlade.InitEventBus.register(new SALoader());
        SlashBlade.InitEventBus.register(new Asmodeus());
        SlashBlade.InitEventBus.register(new Beelzebub());
        SlashBlade.InitEventBus.register(new Belphegor());
        SlashBlade.InitEventBus.register(new Leviathan());
        SlashBlade.InitEventBus.register(new Lucifer());
        SlashBlade.InitEventBus.register(new Mammon());
        SlashBlade.InitEventBus.register(new Samael());
        SlashBlade.InitEventBus.register(new Evilex());
        SlashBlade.InitEventBus.register(new Asmodeusex());
        SlashBlade.InitEventBus.register(new Beelzebubex());
        SlashBlade.InitEventBus.register(new Belphegorex());
        SlashBlade.InitEventBus.register(new Leviathanex());
        SlashBlade.InitEventBus.register(new Luciferex());
        SlashBlade.InitEventBus.register(new Mammonex());
        SlashBlade.InitEventBus.register(new Samaelex());


        }
    }
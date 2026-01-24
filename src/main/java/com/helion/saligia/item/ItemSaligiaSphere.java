package com.helion.saligia.item;

import com.helion.saligia.Saligia;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class ItemSaligiaSphere extends Item
{ public static final ItemSaligiaSphere SALIGIASPHERE = new ItemSaligiaSphere();

    public ItemSaligiaSphere() {
        this.setUnlocalizedName("SaligiaSphere");
        this.setRegistryName("saligia:saligiasphere");
        this.setCreativeTab(Saligia.tabSaligia);
    }
    @Override
    @SideOnly(Side.CLIENT)
    public boolean hasEffect(ItemStack stack) {
        return true;
    }



}


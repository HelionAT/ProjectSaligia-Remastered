package com.helion.saligia.item;

import com.helion.saligia.Saligia;
import net.minecraft.item.Item;

public class ItemLuxuriaFragment extends Item
{ public static final ItemLuxuriaFragment LUXURIA = new ItemLuxuriaFragment();

    public ItemLuxuriaFragment() {
        this.setUnlocalizedName("LuxuriaFragment");
        this.setRegistryName("saligia:luxuria");
        this.setCreativeTab(Saligia.tabSaligia);
    }
}
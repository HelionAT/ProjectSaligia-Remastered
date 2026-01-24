package com.helion.saligia.item;

import com.helion.saligia.Saligia;
import net.minecraft.item.Item;

public class ItemIraFragment extends Item
{ public static final ItemIraFragment IRA = new ItemIraFragment();

    public ItemIraFragment() {
        this.setUnlocalizedName("IraFragment");
        this.setRegistryName("saligia:ira");
        this.setCreativeTab(Saligia.tabSaligia);
    }
}
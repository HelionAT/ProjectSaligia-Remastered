package com.helion.saligia.item;

import com.helion.saligia.Saligia;
import net.minecraft.item.Item;

public class ItemAcediaFragment extends Item
{ public static final ItemAcediaFragment ACEDIA = new ItemAcediaFragment();

    public ItemAcediaFragment() {
        this.setUnlocalizedName("AcediaFragment");
        this.setRegistryName("saligia:acedia");
        this.setCreativeTab(Saligia.tabSaligia);
    }
}
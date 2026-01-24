package com.helion.saligia.item;

import com.helion.saligia.Saligia;
import net.minecraft.item.Item;

public class ItemInvidiaFragment extends Item
{ public static final ItemInvidiaFragment INVIDIA = new ItemInvidiaFragment();

    public ItemInvidiaFragment() {
        this.setUnlocalizedName("InvidiaFragment");
        this.setRegistryName("saligia:invidia");
        this.setCreativeTab(Saligia.tabSaligia);
    }
}
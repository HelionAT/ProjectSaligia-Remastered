package com.helion.saligia.item;

import com.helion.saligia.Saligia;
import net.minecraft.item.Item;

public class ItemGulaFragment extends Item
{ public static final ItemGulaFragment GULA = new ItemGulaFragment();

    public ItemGulaFragment() {
        this.setUnlocalizedName("GulaFragment");
        this.setRegistryName("saligia:gula");
        this.setCreativeTab(Saligia.tabSaligia);
    }
}
package com.helion.saligia.item;

import com.helion.saligia.Saligia;
import net.minecraft.item.Item;

public class ItemSaligiaFragmentEx extends Item
{ public static final ItemSaligiaFragmentEx SALIGIAEX = new ItemSaligiaFragmentEx();

    public ItemSaligiaFragmentEx() {
        this.setUnlocalizedName("SaligiaFragmentEx");
        this.setRegistryName("saligia:saligiaex");
        this.setCreativeTab(Saligia.tabSaligia);
    }
}
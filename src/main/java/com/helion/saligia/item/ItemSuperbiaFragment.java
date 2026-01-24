package com.helion.saligia.item;

import com.helion.saligia.Saligia;
import net.minecraft.item.Item;

public class ItemSuperbiaFragment extends Item
{ public static final ItemSuperbiaFragment SUPERBIA = new ItemSuperbiaFragment();

    public ItemSuperbiaFragment() {
        this.setUnlocalizedName("SuperbiaFragment");
        this.setRegistryName("saligia:superbia");
        this.setCreativeTab(Saligia.tabSaligia);
    }
}
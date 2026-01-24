package com.helion.saligia.item;

import com.helion.saligia.Saligia;
import net.minecraft.item.Item;

public class ItemAvaritiaFragment extends Item
{ public static final ItemAvaritiaFragment AVARITIA = new ItemAvaritiaFragment();

    public ItemAvaritiaFragment() {
        this.setUnlocalizedName("AvaritiaFragment");
        this.setRegistryName("saligia:avaritia");
        this.setCreativeTab(Saligia.tabSaligia);
    }
}
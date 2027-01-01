package com.gildedrose;

import com.gildedrose.inventory.InventoryFactory;
import com.gildedrose.inventory.ItemInventory;
import com.gildedrose.items.UpdateableItem;

class GildedRose {
    ItemInventory itemInventory;
    public GildedRose(final UpdateableItem[] items) {
        this.itemInventory = InventoryFactory.daily(items);
    }

    public void updateQuality() {
        itemInventory.update();
    }
}

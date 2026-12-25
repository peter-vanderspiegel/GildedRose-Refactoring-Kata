package com.gildedrose;

import com.gildedrose.inventory.InventoryFactory;
import com.gildedrose.inventory.ItemInventory;

class GildedRose {
    ItemInventory itemInventory;
    public GildedRose(final Item[] items) {
        this.itemInventory = InventoryFactory.daily(items);
    }

    public void updateQuality() {
        itemInventory.update();
    }
}

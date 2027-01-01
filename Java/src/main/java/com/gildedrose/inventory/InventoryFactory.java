package com.gildedrose.inventory;

import com.gildedrose.items.UpdateableItem;

public class InventoryFactory {
    public static ItemInventory daily(UpdateableItem[] items) {
        return new DailyUpdatingInventory(items);
    }
}

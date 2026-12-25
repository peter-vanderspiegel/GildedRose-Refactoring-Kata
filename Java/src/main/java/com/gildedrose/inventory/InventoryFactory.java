package com.gildedrose.inventory;

import com.gildedrose.Item;

public class InventoryFactory {
    public static ItemInventory daily(Item[] items) {
        return new DailyUpdatingInventory(items);
    }
}

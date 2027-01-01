package com.gildedrose.inventory;

import com.gildedrose.items.UpdateableItem;

import java.util.Arrays;

final class DailyUpdatingInventory implements ItemInventory {
    private final UpdateableItem[] items;

    public DailyUpdatingInventory(UpdateableItem[] items) {
        this.items = items;
    }

    public void update() {
        Arrays.stream(items).forEach(UpdateableItem::update);
    }

}

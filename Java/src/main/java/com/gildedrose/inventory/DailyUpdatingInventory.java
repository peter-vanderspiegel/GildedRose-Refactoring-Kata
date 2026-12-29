package com.gildedrose.inventory;

import com.gildedrose.Item;
import com.gildedrose.updaters.ItemSellInUpdater;
import com.gildedrose.updaters.ItemUpdater;
import com.gildedrose.updaters.ItemUpdaterRegistry;
import com.gildedrose.updaters.ItemValueUpdater;

final class DailyUpdatingInventory implements ItemInventory {
    private final Item[] items;
    private final ItemUpdaterRegistry itemUpdaterRegistry = new ItemUpdaterRegistry();

    public DailyUpdatingInventory(Item[] items) {
        this.items = items;
    }

    public void update() {
        for (Item item : items) {
            ItemUpdater updater = itemUpdaterRegistry.getUpdaterFor(item);
            if (updater != null) {
                updater.update(item);
            } else {
                ItemValueUpdater.reduceItemValue(item);
                if (item.sellIn <= 0) {
                    ItemValueUpdater.reduceItemValue(item);
                }
                ItemSellInUpdater.reduceSellInDate(item);
            }

        }
    }

}

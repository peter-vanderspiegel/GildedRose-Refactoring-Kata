package com.gildedrose.inventory;

import com.gildedrose.Item;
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
                if (!item.name.equals("Aged Brie")
                    && !item.name.equals("Backstage passes to a TAFKAL80ETC concert")) {
                    ItemValueUpdater.reduceItemValue(item);
                } else {
                    if (item.quality < ItemValueUpdater.MAX_ITEM_QUALITY) {
                        item.quality = item.quality + 1;

                        if (item.name.equals("Backstage passes to a TAFKAL80ETC concert")) {
                            if (item.sellIn < 11) {
                                ItemValueUpdater.incrementItemValue(item);
                            }

                            if (item.sellIn < 6) {
                                ItemValueUpdater.incrementItemValue(item);
                            }
                        }
                    }
                }

                reduceSellInDate(item);

                if (item.sellIn < 0) {
                    if (!item.name.equals("Aged Brie")) {
                        if (!item.name.equals("Backstage passes to a TAFKAL80ETC concert")) {
                            ItemValueUpdater.reduceItemValue(item);
                        } else {
                            item.quality = 0;
                        }
                    } else {
                        ItemValueUpdater.incrementItemValue(item);
                    }
                }
            }
        }
    }

    private void reduceSellInDate(Item item) {
        item.sellIn -= 1;
    }
}

package com.gildedrose.inventory;

import com.gildedrose.Item;
import com.gildedrose.updaters.ItemUpdater;
import com.gildedrose.updaters.ItemUpdaterRegistry;

final class DailyUpdatingInventory implements ItemInventory {
    public static final int MAX_ITEM_QUALITY = 50;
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
                    reduceItemValue(item);
                } else {
                    if (item.quality < MAX_ITEM_QUALITY) {
                        item.quality = item.quality + 1;

                        if (item.name.equals("Backstage passes to a TAFKAL80ETC concert")) {
                            if (item.sellIn < 11) {
                                incrementItemValue(item);
                            }

                            if (item.sellIn < 6) {
                                incrementItemValue(item);
                            }
                        }
                    }
                }

                reduceSellInDate(item);

                if (item.sellIn < 0) {
                    if (!item.name.equals("Aged Brie")) {
                        if (!item.name.equals("Backstage passes to a TAFKAL80ETC concert")) {
                            reduceItemValue(item);
                        } else {
                            item.quality = 0;
                        }
                    } else {
                        incrementItemValue(item);
                    }
                }
            }
        }
    }

    private void reduceSellInDate(Item item) {
        item.sellIn -= 1;
    }

    private static void reduceItemValue(Item item) {
        if (item.quality > 0) {
            item.quality -= 1;
        }
    }

    private void incrementItemValue(Item item) {
        if (item.quality < 50) {
            item.quality += 1;
        }
    }
}

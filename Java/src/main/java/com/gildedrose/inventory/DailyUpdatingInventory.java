package com.gildedrose.inventory;

import com.gildedrose.Item;

final class DailyUpdatingInventory implements ItemInventory {
    private final Item[]  items;

    public DailyUpdatingInventory(Item[] items) {
        this.items = items;
    }

   public void update() {
        for (int i = 0; i < items.length; i++) {
            Item item = items[i];
            if (!item.name.equals("Aged Brie")
                && !item.name.equals("Backstage passes to a TAFKAL80ETC concert")) {
                if (item.quality > 0) {
                    if (!item.name.equals("Sulfuras, Hand of Ragnaros")) {
                        item.quality = item.quality - 1;
                    }
                }
            } else {
                if (item.quality < 50) {
                    item.quality = item.quality + 1;

                    if (item.name.equals("Backstage passes to a TAFKAL80ETC concert")) {
                        if (item.sellIn < 11) {
                            incrementItemValue(items[i]);
                        }

                        if (item.sellIn < 6) {
                            incrementItemValue(items[i]);
                        }
                    }
                }
            }

            reduceSellInDate(item);

            if (item.sellIn < 0) {
                if (!item.name.equals("Aged Brie")) {
                    if (!item.name.equals("Backstage passes to a TAFKAL80ETC concert")) {
                        if (item.quality > 0) {
                            if (!item.name.equals("Sulfuras, Hand of Ragnaros")) {
                                item.quality = item.quality - 1;
                            }
                        }
                    } else {
                        item.quality = 0;
                    }
                } else {
                    incrementItemValue(item);
                }

            }
        }
    }

    private void reduceSellInDate(Item item) {
        if (!item.name.equals("Sulfuras, Hand of Ragnaros")) {
            item.sellIn -= 1;
        }
    }

    private void incrementItemValue(Item item) {
        if (item.quality < 50) {
            item.quality += 1;
        }
    }
}

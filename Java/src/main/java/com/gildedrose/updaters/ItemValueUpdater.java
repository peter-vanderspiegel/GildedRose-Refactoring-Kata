package com.gildedrose.updaters;

import com.gildedrose.Item;

public class ItemValueUpdater {

    public static final int MAX_ITEM_QUALITY = 50;

    public static void reduceItemValue(Item item) {
        if (item.quality > 0) {
            item.quality -= 1;
        }
    }

    public static void incrementItemValue(Item item) {
        if (item.quality < MAX_ITEM_QUALITY) {
            item.quality += 1;
        }
    }
}

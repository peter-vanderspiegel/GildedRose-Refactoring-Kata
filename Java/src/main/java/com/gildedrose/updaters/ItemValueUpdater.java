package com.gildedrose.updaters;

import com.gildedrose.Item;

class ItemValueUpdater {

    public static final int MAXIMUM_ITEM_QUALITY = 50;
    public static final int MINIMUM_ITEM_QUALITY = 0;

    public static void reduceItemValue(Item item) {
        item.quality = Math.max(item.quality - 1, MINIMUM_ITEM_QUALITY);
    }

    public static void incrementItemValue(Item item) {
        item.quality = Math.min(item.quality + 1, MAXIMUM_ITEM_QUALITY);
    }
}

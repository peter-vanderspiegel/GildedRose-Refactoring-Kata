package com.gildedrose.updaters;

import com.gildedrose.Item;

class ItemQualityUpdater {

    public static final int MAXIMUM_ITEM_QUALITY = 50;
    public static final int MINIMUM_ITEM_QUALITY = 0;

    public static void updateItemQuality(Item item, int change) {
        item.quality = Math.clamp(item.quality + change, MINIMUM_ITEM_QUALITY, MAXIMUM_ITEM_QUALITY);
    }
}

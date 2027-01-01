package com.gildedrose.updaters;

import com.gildedrose.Item;

class ItemSellInUpdater {

    public static void reduceSellInDate(Item item) {
        item.sellIn -= 1;
    }
}

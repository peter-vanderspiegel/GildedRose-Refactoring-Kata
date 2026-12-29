package com.gildedrose.updaters;

import com.gildedrose.Item;

public class ItemSellInUpdater {

    public static void reduceSellInDate(Item item) {
        item.sellIn -= 1;
    }
}

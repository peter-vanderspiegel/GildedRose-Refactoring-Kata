package com.gildedrose.updaters;

import com.gildedrose.Item;

class RegularItemUpdater implements ItemUpdater {
    @Override
    public void update(Item item) {
        ItemValueUpdater.reduceItemValue(item);
        if (item.sellIn <= 0) {
            ItemValueUpdater.reduceItemValue(item);
        }
        ItemSellInUpdater.reduceSellInDate(item);
    }
}

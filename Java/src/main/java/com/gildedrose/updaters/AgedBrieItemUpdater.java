package com.gildedrose.updaters;

import com.gildedrose.Item;

class AgedBrieItemUpdater implements ItemUpdater {
    @Override
    public void update(Item item) {
        ItemValueUpdater.incrementItemValue(item);
        if (item.sellIn <= 0) {
            ItemValueUpdater.incrementItemValue(item);
        }
        ItemSellInUpdater.reduceSellInDate(item);
    }
}

package com.gildedrose.updaters;

import com.gildedrose.Item;

public class BackstagePassUpdater implements ItemUpdater {
    @Override
    public void update(Item item) {
        if (item.sellIn <= 0) {
            item.quality = 0;
        } else {
            ItemValueUpdater.incrementItemValue(item);
            if (item.sellIn < 11) {
                ItemValueUpdater.incrementItemValue(item);
            }
            if (item.sellIn < 6) {
                ItemValueUpdater.incrementItemValue(item);
            }
        }
        ItemSellInUpdater.reduceSellInDate(item);
    }
}

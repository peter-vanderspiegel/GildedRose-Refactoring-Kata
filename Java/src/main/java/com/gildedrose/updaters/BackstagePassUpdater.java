package com.gildedrose.updaters;

import com.gildedrose.Item;

class BackstagePassUpdater implements ItemUpdater {
    @Override
    public void update(Item item) {
        if (item.sellIn <= 0) {
            item.quality = 0;
        } else {
            ItemQualityUpdater.updateItemQuality(item, 1);
            if (item.sellIn < 11) {
                ItemQualityUpdater.updateItemQuality(item, 1);
            }
            if (item.sellIn < 6) {
                ItemQualityUpdater.updateItemQuality(item, 1);
            }
        }
        ItemSellInUpdater.reduceSellInDate(item);
    }
}

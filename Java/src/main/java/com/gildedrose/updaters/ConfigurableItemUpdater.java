package com.gildedrose.updaters;

import com.gildedrose.Item;

public class ConfigurableItemUpdater implements ItemUpdater {
    private final int quantity;

    ConfigurableItemUpdater(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public void update(Item item) {
        ItemQualityUpdater.updateItemQuality(item, quantity);
        if (item.sellIn <= 0) {
            ItemQualityUpdater.updateItemQuality(item, quantity);
        }
        ItemSellInUpdater.reduceSellInDate(item);
    }
}

package com.gildedrose.updaters;

import com.gildedrose.Item;

public class ItemUpdaterRegistry {
    public ItemUpdater getUpdaterFor(Item item) {
        if (item.name.equals("Sulfuras, Hand of Ragnaros")) {
            return new LegendaryItemUpdater();
        }
        return null;
    }
}

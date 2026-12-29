package com.gildedrose.updaters;

import com.gildedrose.Item;

public class ItemUpdaterRegistry {
    private final AgedBrieItemUpdater agedBrieItemUpdater = new AgedBrieItemUpdater();
    private final LegendaryItemUpdater legendaryItemUpdater = new LegendaryItemUpdater();

    public ItemUpdater getUpdaterFor(Item item) {
        if (item.name.equals("Sulfuras, Hand of Ragnaros")) {
            return legendaryItemUpdater;
        } else  if (item.name.equals("Aged Brie")) {
            return agedBrieItemUpdater;
        }
        return null;
    }
}

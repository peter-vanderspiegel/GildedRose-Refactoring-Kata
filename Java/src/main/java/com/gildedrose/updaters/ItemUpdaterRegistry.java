package com.gildedrose.updaters;

import com.gildedrose.Item;

public class ItemUpdaterRegistry {
    private final AgedBrieItemUpdater agedBrieItemUpdater = new AgedBrieItemUpdater();
    private final LegendaryItemUpdater legendaryItemUpdater = new LegendaryItemUpdater();
    private final BackstagePassUpdater backstagePassUpdater = new BackstagePassUpdater();
    private final RegularItemUpdater regularItemUpdater = new RegularItemUpdater();
    private final ConjuredItemUpdater conjuredItemUpdater = new ConjuredItemUpdater();

    public ItemUpdater getUpdaterFor(Item item) {
        if (item.name.equals("Sulfuras, Hand of Ragnaros")) {
            return legendaryItemUpdater;
        } else  if (item.name.equals("Aged Brie")) {
            return agedBrieItemUpdater;
        } else if (item.name.equals("Backstage passes to a TAFKAL80ETC concert")) {
            return backstagePassUpdater;
        } else if (item.name.startsWith("Conjured")) {
            return conjuredItemUpdater;
        }
        return regularItemUpdater;
    }
}

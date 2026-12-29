package com.gildedrose.updaters;

import com.gildedrose.Item;

public class LegendaryItemUpdater implements ItemUpdater {
    @Override
    public void update(Item item) {
        // Intentional no-op: legendary items don't change in quality, nor do they expire.
    }
}

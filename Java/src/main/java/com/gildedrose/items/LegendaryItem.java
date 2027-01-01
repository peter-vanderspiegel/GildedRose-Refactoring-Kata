package com.gildedrose.items;

public class LegendaryItem extends UpdateableItem {

    public LegendaryItem(String name, int sellIn, int quality) {
        super(name, sellIn, quality, 0);
    }

    @Override
    public void update() {
        // Legendary items are not updated.
    }
}

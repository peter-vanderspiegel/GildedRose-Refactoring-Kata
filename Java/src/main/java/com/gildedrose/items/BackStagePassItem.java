package com.gildedrose.items;

public class BackStagePassItem extends UpdateableItem {
    public BackStagePassItem(String name, int sellIn, int quality) {
        super(name, sellIn, quality, 1);
    }

    @Override
    protected void updateQuality() {
        if (sellIn <= 0) {
            quality = 0;
        } else {
            applyQualityChange();
            if (sellIn < 11) {
                applyQualityChange();
            } if (sellIn < 6) {
                applyQualityChange();
            }
        }
    }
}

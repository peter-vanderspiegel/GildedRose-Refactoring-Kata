package com.gildedrose.items;

import com.gildedrose.Item;

public abstract class UpdateableItem extends Item {
    public static final int MAXIMUM_ITEM_QUALITY = 50;
    public static final int MINIMUM_ITEM_QUALITY = 0;

    private final int qualityChangeStep;

    public UpdateableItem(String name, int sellIn, int quality, int qualityChangeStep) {
        super(name, sellIn, quality);
        this.qualityChangeStep = qualityChangeStep;
    }

    public void update() {
        updateQuality();
        reduceSellInDate();
    }

    protected void updateQuality() {
        applyQualityChange();
        if (sellIn <= 0) {
            applyQualityChange();
        }
    }

    protected void applyQualityChange() {
        quality = Math.clamp(quality + qualityChangeStep, MINIMUM_ITEM_QUALITY, MAXIMUM_ITEM_QUALITY);
    }

    protected void reduceSellInDate() {
        sellIn -= 1;
    }
}

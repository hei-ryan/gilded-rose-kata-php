package com.gildedrose;

/**
 * Conjured items degrade twice as fast as normal items.
 */
class ConjuredItemUpdater extends BaseItemUpdater {

    @Override
    protected void updateQualityForTheDay(Item item) {
        decreaseQuality(item);
        decreaseQuality(item);
    }

    @Override
    protected void updateQualityOnceExpired(Item item) {
        decreaseQuality(item);
        decreaseQuality(item);
    }
}

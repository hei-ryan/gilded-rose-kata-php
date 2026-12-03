package com.gildedrose;

class NormalItemUpdater extends BaseItemUpdater {

    @Override
    protected void updateQualityForTheDay(Item item) {
        decreaseQuality(item);
    }

    @Override
    protected void updateQualityOnceExpired(Item item) {
        decreaseQuality(item);
    }
}

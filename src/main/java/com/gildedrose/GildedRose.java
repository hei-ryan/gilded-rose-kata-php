package com.gildedrose;

class GildedRose {
    private static final String AGED_BRIE = "Aged Brie";
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    private static final String BACKSTAGE_PASSES = "Backstage passes to a TAFKAL80ETC concert";

    private static final int MIN_QUALITY = 0;
    private static final int MAX_QUALITY = 50;
    private static final int BACKSTAGE_DOUBLE_INCREASE_THRESHOLD = 11;
    private static final int BACKSTAGE_TRIPLE_INCREASE_THRESHOLD = 6;

    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (Item item : items) {
            updateItem(item);
        }
    }

    private void updateItem(Item item) {
        if (isSulfuras(item)) {
            return;
        }

        updateQualityForTheDay(item);
        decreaseSellIn(item);

        if (isExpired(item)) {
            updateQualityOnceExpired(item);
        }
    }

    private void updateQualityForTheDay(Item item) {
        switch (item.name) {
            case AGED_BRIE:
                increaseQuality(item);
                break;
            case BACKSTAGE_PASSES:
                increaseBackstagePassesQuality(item);
                break;
            default:
                decreaseQuality(item);
        }
    }

    private void updateQualityOnceExpired(Item item) {
        switch (item.name) {
            case AGED_BRIE:
                increaseQuality(item);
                break;
            case BACKSTAGE_PASSES:
                item.quality = MIN_QUALITY;
                break;
            default:
                decreaseQuality(item);
        }
    }

    private void increaseBackstagePassesQuality(Item item) {
        increaseQuality(item);

        if (item.sellIn < BACKSTAGE_DOUBLE_INCREASE_THRESHOLD) {
            increaseQuality(item);
        }

        if (item.sellIn < BACKSTAGE_TRIPLE_INCREASE_THRESHOLD) {
            increaseQuality(item);
        }
    }

    private static void decreaseSellIn(Item item) {
        item.sellIn = item.sellIn - 1;
    }

    private static boolean isSulfuras(Item item) {
        return item.name.equals(SULFURAS);
    }

    private static boolean isExpired(Item item) {
        return item.sellIn < 0;
    }

    private static void increaseQuality(Item item) {
        if (item.quality < MAX_QUALITY) {
            item.quality = item.quality + 1;
        }
    }

    private static void decreaseQuality(Item item) {
        if (item.quality > MIN_QUALITY) {
            item.quality = item.quality - 1;
        }
    }
}

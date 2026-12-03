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
            if (!isAgedBrie(item) && !isBackstagePasses(item)) {
                if (!isSulfuras(item)) {
                    decreaseQuality(item);
                }
            } else {
                increaseQuality(item);

                if (isBackstagePasses(item)) {
                    if (item.sellIn < BACKSTAGE_DOUBLE_INCREASE_THRESHOLD) {
                        increaseQuality(item);
                    }

                    if (item.sellIn < BACKSTAGE_TRIPLE_INCREASE_THRESHOLD) {
                        increaseQuality(item);
                    }
                }
            }

            if (!isSulfuras(item)) {
                item.sellIn = item.sellIn - 1;
            }

            if (isExpired(item)) {
                if (!isAgedBrie(item)) {
                    if (!isBackstagePasses(item)) {
                        if (!isSulfuras(item)) {
                            decreaseQuality(item);
                        }
                    } else {
                        item.quality = MIN_QUALITY;
                    }
                } else {
                    increaseQuality(item);
                }
            }
        }
    }

    private static boolean isAgedBrie(Item item) {
        return item.name.equals(AGED_BRIE);
    }

    private static boolean isSulfuras(Item item) {
        return item.name.equals(SULFURAS);
    }

    private static boolean isBackstagePasses(Item item) {
        return item.name.equals(BACKSTAGE_PASSES);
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

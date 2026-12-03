package com.gildedrose;

class GildedRose {
    private final ItemUpdaterFactory updaterFactory = new ItemUpdaterFactory();

    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (Item item : items) {
            updaterFactory.updaterFor(item).update(item);
        }
    }
}

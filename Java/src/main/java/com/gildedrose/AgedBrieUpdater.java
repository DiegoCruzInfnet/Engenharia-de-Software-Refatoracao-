package com.gildedrose;

public class AgedBrieUpdater implements ItemUpdater {
    @Override
    public void updateItem(Item item) {
        increaseQuality(item, 1);
        item.sellIn--;

        if (item.sellIn < 0) {
            increaseQuality(item, 1);
        }
    }

    protected void increaseQuality(Item item, int amount) {
        item.quality = Math.min(50, item.quality + amount);
    }

}

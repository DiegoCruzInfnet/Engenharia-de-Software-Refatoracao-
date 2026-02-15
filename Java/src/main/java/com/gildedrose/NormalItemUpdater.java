package com.gildedrose;

public class NormalItemUpdater implements ItemUpdater {
    @Override
    public void updateItem(Item item) {
        decreaseQuality(item, 1);
        item.sellIn--;
    }
    protected void decreaseQuality(Item item, int amount) {
        item.quality = Math.max(0, item.quality - amount);
    }
}

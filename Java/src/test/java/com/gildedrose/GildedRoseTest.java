package com.gildedrose;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GildedRoseTest {

    @Test
    void agedBrie_NaoDeveUltrapassarQualidade50() {
        // Arrange: Qualidade já está no limite
        Item[] items = new Item[] { new Item("Aged Brie", 10, 50) };
        GildedRose app = new GildedRose(items);

        // Act
        app.updateQuality();

        // Assert
        assertEquals(50, app.items[0].quality, "A qualidade do Aged Brie nunca deve passar de 50");
    }

    @Test
    void sulfuras_NaoDeveMudarAtributos() {
        // Arrange
        Item[] items = new Item[] { new Item("Sulfuras, Hand of Ragnaros", 10, 80) };
        GildedRose app = new GildedRose(items);

        // Act
        app.updateQuality();

        // Assert
        assertEquals(80, app.items[0].quality, "Sulfuras não deve mudar a qualidade");
        assertEquals(10, app.items[0].sellIn, "Sulfuras não deve mudar o tempo de venda");
    }

    @Test
    void backstagePass_DeveZerarQualidadeAposVencimento() {
        // Arrange: sellIn = 0 significa que hoje é o último dia, após isso ( < 0) vira zero
        Item[] items = new Item[] { new Item("Backstage passes to a TAFKAL80ETC concert", 0, 20) };
        GildedRose app = new GildedRose(items);

        // Act
        app.updateQuality();

        // Assert
        assertEquals(0, app.items[0].quality, "A qualidade do Backstage Pass deve ser 0 após o show");
    }

    @Test
    void conjured_DevePerderQualidadeDuasVezesMaisRapido() {
        // Arrange: Item normal perde 1, Conjured deve perder 2
        Item[] items = new Item[] { new Item("Conjured", 10, 20) };
        GildedRose app = new GildedRose(items);

        // Act
        app.updateQuality();

        // Assert
        assertEquals(18, app.items[0].quality, "Itens Conjured devem perder 2 pontos de qualidade por dia");
    }

}

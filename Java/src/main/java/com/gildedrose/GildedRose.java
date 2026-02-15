/*
* A estrutura atual facilita a adição de novos tipos de item? Justifique com base no Princípio Aberto-Fechado.
*
* Sim, a estrutura atual facilita a adição de novos tipos, a classe GildedRose segue o Princípio Aberto-Fechado (OCP),
* pois novas regras de atualização podem ser adicionadas criando novas implementações de ItemUpdater, sem modificar o
* código existente.
* */

/*
* A implementação dos ItemUpdater respeita o Princípio da Responsabilidade Única? Explique.
*
* Sim, respeita o Princípio da Responsabilidade Única (SRP), pois cada classe ItemUpdater
* é responsável apenas por atualizar um tipo específico de item.
* */

/*
* Alguma violação do Princípio de Substituição de Liskov pode ser identificada em sua hierarquia? Se sim, corrija-a.
*
* Não há violação do Princípio de Substituição de Liskov (LSP).
* */
package com.gildedrose;

import java.util.HashMap;
import java.util.Map;

public class GildedRose {
    Item[] items;
    private final Map<String, ItemUpdater> updaters = new HashMap<>();

    public GildedRose(Item[] items) {
        this.items = items;

        updaters.put("Aged Brie", new AgedBrieUpdater());
        updaters.put("Sulfuras, Hand of Ragnaros", new SulfurasUpdater());
        updaters.put("Backstage passes to a TAFKAL80ETC concert", new BackstagePassUpdater());
        updaters.put("Conjured", new ConjuredUpdater());
        // Add other specific updaters as needed
    }

    public void updateQuality() {
        for (Item item : items) {
            ItemUpdater updater = updaters.getOrDefault(item.name, new NormalItemUpdater());
            updater.updateItem(item);
        }
    }
}

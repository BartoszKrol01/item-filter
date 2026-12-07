package com.example.itemfilter;

import java.util.List;
import java.util.function.Supplier;

public class ItemService {

    /// W prawdziwej aplikacji np. `repository::findAll`.
    private final Supplier<List<Item>> source;

    public ItemService(Supplier<List<Item>> source) {
        this.source = source;
    }

    public List<Item> find(ItemFilter filter) {
        return source.get().stream()
                .filter(filter.toPredicate())
                .toList();
    }
}

package com.example.itemfilter;

import java.util.Objects;
import java.util.function.Predicate;

/// Niemutowalny filtr listy [Item].
///
/// - `owner` jest wymagany zawsze (patrz [#forOwner(String)]).
/// - Pozostale filtry sa opcjonalne: domyslnie przepuszczaja wszystko.
///
/// @param owner    wlasciciel, wymagany
/// @param types    dozwolone typy; `null` oznacza [Selection#any()]
/// @param statuses dozwolone statusy; `null` oznacza [Selection#any()]
public record ItemFilter(
        String owner,
        Selection<ItemType> types,
        Selection<Status> statuses
) {

    public ItemFilter {
        Objects.requireNonNull(owner, "owner is required");
        types = types != null ? types : Selection.any();
        statuses = statuses != null ? statuses : Selection.any();
    }

    /// Jedyny punkt wejscia: kompilator wymusza podanie ownera.
    ///
    /// @param owner wlasciciel, nie moze byc `null`
    /// @return filtr, ktory poza ownerem przepuszcza wszystko
    public static ItemFilter forOwner(String owner) {
        return new ItemFilter(owner, Selection.any(), Selection.any());
    }

    public ItemFilter withOwner(String owner) {
        return new ItemFilter(owner, types, statuses);
    }

    public ItemFilter withTypes(Selection<ItemType> types) {
        return new ItemFilter(owner, types, statuses);
    }

    public ItemFilter withStatuses(Selection<Status> statuses) {
        return new ItemFilter(owner, types, statuses);
    }

    public Predicate<Item> toPredicate() {
        return item -> owner.equals(item.owner())
                && types.matches(item.type())
                && statuses.matches(item.status());
    }
}

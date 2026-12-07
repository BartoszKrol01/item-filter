package com.example.itemfilter;

import java.util.Collection;
import java.util.EnumSet;
import java.util.Set;

/// Filtr po wartosciach enuma: albo przepuszcza wszystko ([Any]),
/// albo tylko wskazany podzbior ([OneOf]).
///
/// "Wszystko" jest osobnym przypadkiem, a nie lista wszystkich stalych, wiec nowa stala
/// w enumie jest automatycznie przepuszczana przez [Any].
public sealed interface Selection<E extends Enum<E>> {

    boolean matches(E value);

    static <E extends Enum<E>> Selection<E> any() {
        return new Any<>();
    }

    @SafeVarargs
    static <E extends Enum<E>> Selection<E> of(E first, E... rest) {
        return new OneOf<>(EnumSet.of(first, rest));
    }

    static <E extends Enum<E>> Selection<E> of(Collection<E> values) {
        return new OneOf<>(Set.copyOf(values));
    }

    record Any<E extends Enum<E>>() implements Selection<E> {
        @Override
        public boolean matches(E value) {
            return true;
        }
    }

    record OneOf<E extends Enum<E>>(Set<E> values) implements Selection<E> {
        public OneOf {
            if (values == null || values.isEmpty()) {
                throw new IllegalArgumentException(
                        "OneOf requires at least one value; use Selection.any() to match everything");
            }
            values = Set.copyOf(values);
        }

        @Override
        public boolean matches(E value) {
            return values.contains(value);
        }
    }
}

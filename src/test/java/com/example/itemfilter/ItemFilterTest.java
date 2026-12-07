package com.example.itemfilter;

import static org.junit.jupiter.api.Assertions.*;

import java.util.EnumSet;
import java.util.List;
import org.junit.jupiter.api.Test;

class ItemFilterTest {

    private static final Item BOOK_JAN_ACTIVE = new Item("a", "jan", ItemType.BOOK, Status.ACTIVE);
    private static final Item TOOL_JAN_ARCHIVED = new Item("b", "jan", ItemType.TOOL, Status.ARCHIVED);
    private static final Item TOY_JAN_DELETED = new Item("c", "jan", ItemType.TOY, Status.DELETED);
    private static final Item TOOL_ANNA_ACTIVE = new Item("d", "anna", ItemType.TOOL, Status.ACTIVE);

    private final ItemService service = new ItemService(() -> List.of(
            BOOK_JAN_ACTIVE, TOOL_JAN_ARCHIVED, TOY_JAN_DELETED, TOOL_ANNA_ACTIVE));

    @Test
    void ownerOnlyPassesAllTypesAndStatuses() {
        assertEquals(
                List.of(BOOK_JAN_ACTIVE, TOOL_JAN_ARCHIVED, TOY_JAN_DELETED),
                service.find(ItemFilter.forOwner("jan")));
    }

    @Test
    void filtersByStatusSubset() {
        var filter = ItemFilter.forOwner("jan")
                .withStatuses(Selection.of(Status.ACTIVE, Status.ARCHIVED));

        assertEquals(List.of(BOOK_JAN_ACTIVE, TOOL_JAN_ARCHIVED), service.find(filter));
    }

    @Test
    void combinesTypeAndStatusFilters() {
        var filter = ItemFilter.forOwner("jan")
                .withTypes(Selection.of(ItemType.TOOL, ItemType.TOY))
                .withStatuses(Selection.of(Status.DELETED));

        assertEquals(List.of(TOY_JAN_DELETED), service.find(filter));
    }

    @Test
    void ownerIsRequired() {
        assertThrows(NullPointerException.class, () -> ItemFilter.forOwner(null));
        assertThrows(NullPointerException.class, () -> new ItemFilter(null, null, null));
    }

    @Test
    void nullSelectionsDefaultToAny() {
        var filter = new ItemFilter("jan", null, null);

        assertEquals(Selection.any(), filter.types());
        assertEquals(Selection.any(), filter.statuses());
    }

    @Test
    void emptySelectionIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> Selection.of(EnumSet.noneOf(Status.class)));
    }

    @Test
    void anyMatchesEveryConstantOfTheEnum() {
        Selection<Status> any = Selection.any();
        for (Status s : Status.values()) {
            assertTrue(any.matches(s), "Any should match " + s);
        }
    }
}

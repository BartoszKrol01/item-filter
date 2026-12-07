import com.example.itemfilter.Item;
import com.example.itemfilter.ItemFilter;
import com.example.itemfilter.ItemService;
import com.example.itemfilter.ItemType;
import com.example.itemfilter.Selection;
import com.example.itemfilter.Status;

void main() {
    ItemService service = new ItemService(() -> List.of(
            new Item("Clean Code", "jan", ItemType.BOOK, Status.ACTIVE),
            new Item("Mlotek", "jan", ItemType.TOOL, Status.ARCHIVED),
            new Item("Klocki", "jan", ItemType.TOY, Status.ACTIVE),
            new Item("Wiertarka", "anna", ItemType.TOOL, Status.ACTIVE)
    ));

    System.out.println("Wszystko jana:");
    service.find(ItemFilter.forOwner("jan")).forEach(System.out::println);

    System.out.println("\nAktywne rzeczy jana:");
    service.find(ItemFilter.forOwner("jan")
            .withStatuses(Selection.of(Status.ACTIVE))).forEach(System.out::println);

    System.out.println("\nKsiazki i narzedzia jana:");
    service.find(ItemFilter.forOwner("jan")
            .withTypes(Selection.of(ItemType.BOOK, ItemType.TOOL))).forEach(System.out::println);
}

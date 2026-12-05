import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/**
 * Manages the item catalog, registered members, and lending operations.
 */
public class Library {
    private final Map<String, LibraryItem> catalog = new LinkedHashMap<>();
    private final Map<String, Member> members = new LinkedHashMap<>();
    private final Set<String> borrowedIds = new LinkedHashSet<>();

    public void addItem(LibraryItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null.");
        }
        if (catalog.containsKey(item.getId())) {
            throw new IllegalArgumentException("An item with this ID already exists.");
        }
        catalog.put(item.getId(), item);
    }

    public void addMember(Member member) {
        if (member == null) {
            throw new IllegalArgumentException("Member cannot be null.");
        }
        if (members.containsKey(member.getMemberId())) {
            throw new IllegalArgumentException("Member ID already exists.");
        }
        members.put(member.getMemberId(), member);
    }

    public void borrowItem(String memberId, String itemId) throws LibraryException {
        Member member = members.get(memberId);
        LibraryItem item = catalog.get(itemId);

        if (member == null) {
            throw new LibraryException("member " + memberId + " does not exist.");
        }
        if (item == null) {
            throw new LibraryException("item " + itemId + " does not exist.");
        }
        if (item.isBorrowed() || borrowedIds.contains(itemId)) {
            throw new LibraryException("item " + itemId + " is already out.");
        }
        if (!member.canBorrowMore()) {
            throw new LibraryException("member " + memberId + " has reached the borrowing limit.");
        }

        item.markBorrowed();
        member.addBorrowedItem(item);
        borrowedIds.add(itemId);
    }

    public void returnItem(String memberId, String itemId) throws LibraryException {
        Member member = members.get(memberId);
        LibraryItem item = catalog.get(itemId);

        if (member == null) {
            throw new LibraryException("member " + memberId + " does not exist.");
        }
        if (item == null) {
            throw new LibraryException("item " + itemId + " does not exist.");
        }
        if (!member.hasBorrowedItem(itemId)) {
            throw new LibraryException("member " + memberId + " does not have item " + itemId + ".");
        }

        member.removeBorrowedItem(item);
        item.markReturned();
        borrowedIds.remove(itemId);
    }

    public void listCatalog() {
        if (catalog.isEmpty()) {
            System.out.println("The catalog is empty.");
            return;
        }
        for (LibraryItem item : catalog.values()) {
            item.displayInfo();
        }
    }

    public void listAvailableItems() {
        boolean found = false;
        for (LibraryItem item : catalog.values()) {
            if (!item.isBorrowed()) {
                item.displayInfo();
                found = true;
            }
        }
        if (!found) {
            System.out.println("There are no available items.");
        }
    }

    public void searchItemByTitle(String title) {
        boolean found = false;
        for (LibraryItem item : catalog.values()) {
            if (item.getTitle().toLowerCase().contains(title.toLowerCase())) {
                item.displayInfo();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No item found with title containing: " + title);
        }
    }

    public void printReport() {
        Map<String, Integer> typeCounts = new TreeMap<>();
        for (LibraryItem item : catalog.values()) {
            typeCounts.put(item.getType(), typeCounts.getOrDefault(item.getType(), 0) + 1);
        }

        System.out.println("---------- REPORT ----------");
        System.out.println("Total items : " + catalog.size());
        System.out.println("Currently out : " + borrowedIds.size());
        System.out.println("Borrowed ids : " + borrowedIds);
        System.out.println("Items by type : " + typeCounts);
        System.out.println("Total created : " + LibraryItem.getTotalItemsCreated());
        System.out.println("----------------------------");
    }
}

import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Library library = new Library();

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt("Enter choice: ");

            try {
                switch (choice) {
                    case 1:
                        addItem();
                        break;
                    case 2:
                        addMember();
                        break;
                    case 3:
                        borrowItem();
                        break;
                    case 4:
                        returnItem();
                        break;
                    case 5:
                        library.listCatalog();
                        break;
                    case 6:
                        library.printReport();
                        break;
                    case 7:
                        running = false;
                        System.out.println("Thank you for using the Library Lending System.");
                        break;
                    case 8:
                        searchItem();
                        break;
                    case 9:
                        library.listAvailableItems();
                        break;
                    default:
                        System.out.println("Invalid choice. Please select 1 to 9.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid input: " + e.getMessage());
            }
            System.out.println();
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("===== Library Lending System =====");
        System.out.println("1. Add Item");
        System.out.println("2. Add Member");
        System.out.println("3. Borrow Item");
        System.out.println("4. Return Item");
        System.out.println("5. List Catalog");
        System.out.println("6. Report");
        System.out.println("7. Exit");
        System.out.println("8. Search Item by Title (Bonus)");
        System.out.println("9. Show Available Items (Bonus)");
    }

    private static void addItem() {
        System.out.println("Choose item type: 1. Book  2. Magazine  3. DVD");
        int type = readInt("Type: ");
        String title = readLine("Title: ");

        LibraryItem item;
        switch (type) {
            case 1:
                String author = readLine("Author: ");
                int pages = readInt("Number of pages: ");
                item = new Book(title, author, pages);
                break;
            case 2:
                int issueNumber = readInt("Issue number: ");
                item = new Magazine(title, issueNumber);
                break;
            case 3:
                int runtime = readInt("Runtime in minutes: ");
                item = new DVD(title, runtime);
                break;
            default:
                System.out.println("Invalid item type.");
                return;
        }

        library.addItem(item);
        System.out.println(item.getType() + " added successfully. Item ID: " + item.getId());
    }

    private static void addMember() {
        String id = readLine("Member ID: ");
        String name = readLine("Member name: ");
        int maxAllowed = readInt("Maximum items allowed: ");

        Member member = new Member(id, name, maxAllowed);
        library.addMember(member);
        System.out.println("Member registered successfully.");
    }

    private static void borrowItem() {
        String memberId = readLine("Member id: ");
        String itemId = readLine("Item id: ");

        try {
            library.borrowItem(memberId, itemId);
            System.out.println("Borrowed " + itemId + " to " + memberId + ".");
        } catch (LibraryException e) {
            System.out.println("Could not borrow: " + e.getMessage());
        }
    }

    private static void returnItem() {
        String memberId = readLine("Member id: ");
        String itemId = readLine("Item id: ");

        try {
            library.returnItem(memberId, itemId);
            System.out.println("Returned " + itemId + " from " + memberId + ".");
        } catch (LibraryException e) {
            System.out.println("Could not return: " + e.getMessage());
        }
    }

    private static void searchItem() {
        String title = readLine("Enter title or part of title: ");
        library.searchItemByTitle(title);
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
}

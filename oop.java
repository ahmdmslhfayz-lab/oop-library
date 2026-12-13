import Classes.Library;
import Classes.LibraryItem;
import Enums.ItemStatus;
import Enums.MembershipType;
import Classes.Book;
import Classes.DVD;
import Classes.Magazine;
import Classes.Member;

void main() {
    Scanner scanner = new Scanner(System.in);

    Library library = new Library(10, 10);

    Book book1 = new Book(101, "Java Basics", "James Gosling", 350);
    Book book2 = new Book(102, "OOP in Java", "Robert Martin", 420);
    Magazine magazine1 = new Magazine(103, "Tech Monthly", 25);
    DVD dvd1 = new DVD(104, "Java Programming Course", 120);


    library.registerItem(book1);
    library.registerItem(book2);
    library.registerItem(magazine1);
    library.registerItem(dvd1);


    Member member1 = new Member("Ahmed", 1, MembershipType.BASIC);
    Member member2 = new Member("Sara", 2, MembershipType.PREMIUM);
    Member member3 = new Member("Omar", 3, MembershipType.VIP);

    library.registerMember(member1);
    library.registerMember(member2);
    library.registerMember(member3);


    boolean running = true;

    while (running) {

        System.out.println("\n===== Library Menu =====");
        System.out.println("1. View catalogue");
        System.out.println("2. Register member");
        System.out.println("3. Borrow item");
        System.out.println("4. Return item");
        System.out.println("5. Renew loan");
        System.out.println("6. Search item by ID");
        System.out.println("7. View items by status");
        System.out.println("8. Pay outstanding fines");
        System.out.println("9. View all members");
        System.out.println("10. Library report");
        System.out.println("11. Mark item as lost");
        System.out.println("0. Exit");

        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();

        switch (choice) {

            case 1:
                library.displayCatalogue();
                break;

            case 2: {
                scanner.nextLine();

                System.out.print("Enter member name: ");
                String name = scanner.nextLine();

                System.out.print("Enter membership ID: ");
                int membershipId = scanner.nextInt();

                System.out.print("Enter membership type (BASIC, PREMIUM, VIP): ");
                MembershipType membershipType = MembershipType.valueOf(scanner.next().toUpperCase());

                Classes.Member member = new Classes.Member(name, membershipId, membershipType);

                if (library.registerMember(member)) {
                    System.out.println("Member registered successfully.");
                } else {
                    System.out.println("Could not register member.");
                }

                break;
            }

            case 3: {
                System.out.print("Enter catalogue ID: ");
                int catalogueId = scanner.nextInt();

                System.out.print("Enter membership ID: ");
                int membershipId = scanner.nextInt();

                if (library.lendItem(catalogueId, membershipId)) {
                    System.out.println("Item borrowed successfully.");
                } else {
                    System.out.println("Could not borrow item.");
                }

                break;
            }

            case 4: {
                System.out.print("Enter catalogue ID: ");
                int catalogueId = scanner.nextInt();

                System.out.print("Enter overdue days: ");
                int overdueDays = scanner.nextInt();

                if (library.returnItem(catalogueId, overdueDays)) {
                    System.out.println("Item returned successfully.");
                } else {
                    System.out.println("Could not return item.");
                }

                break;
            }

            case 5: {
                System.out.print("Enter catalogue ID: ");
                int catalogueId = scanner.nextInt();

                if (library.renewItem(catalogueId)) {
                    System.out.println("Loan renewed successfully.");
                } else {
                    System.out.println("Could not renew the loan.");
                }

                break;
            }

            case 6: {
                System.out.print("Enter catalogue ID: ");
                int catalogueId = scanner.nextInt();

                LibraryItem item = library.findItem(catalogueId);

                if (item != null) {
                    item.displayInfo();
                } else {
                    System.out.println("Item not found.");
                }
                break;
            }

            case 7: {
                System.out.print( "Enter status (AVAILABLE, ON_LOAN, LOST): " );

                ItemStatus status = ItemStatus.valueOf( scanner.next().toUpperCase() );

                library.displayItemsByStatus(status);

                break;
            }

            case 8: {
                System.out.print("Enter membership ID: ");
                int membershipId = scanner.nextInt();

                System.out.print("Enter payment amount: ");
                double payment = scanner.nextDouble();

                if (library.payOutstanding(membershipId, payment)) {
                    System.out.println("Payment successful.");
                } else {
                    System.out.println("Could not process payment.");
                }

                break;
            }

            case 9: {
                library.displayMembers();
                break;
            }

            case 10: {
                library.displayReport();
                break;
            }

            case 11: {
                System.out.print("Enter catalogue ID: ");
                int catalogueId = scanner.nextInt();

                if (library.markItemAsLost(catalogueId)) {
                    System.out.println("Item marked as LOST.");
                } else {
                    System.out.println("Could not mark item as LOST.");
                }

                break;
            }

            case 0:
                running = false;
                System.out.println("bye bye");
                break;

            default:
                System.out.println("Invalid choice.");
        }
    }

}
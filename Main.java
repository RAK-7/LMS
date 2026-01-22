import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library library = new Library();
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n--- Library Management System ---");
            System.out.println("1. Get the available books list");
            System.out.println("2. Add a new book");
            System.out.println("3. Add user");
            System.out.println("4. Show payments");
            System.out.println("5. Reserve a book");
            System.out.println("6. Return a book");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    library.showAvailableBooks();
                    break;

                case 2:
                    System.out.print("Book ID: ");
                    int bid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Book Name: ");
                    String bname = sc.nextLine();
                    System.out.print("Author: ");
                    String author = sc.nextLine();
                    System.out.print("Total Copies: ");
                    int copies = sc.nextInt();

                    library.addBook(new Book(bid, bname, author, copies));
                    break;

                case 3:
                    System.out.print("User ID: ");
                    int uid = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Username: ");
                    String uname = sc.nextLine();
                    System.out.print("Phone Number: ");
                    String phone = sc.nextLine();

                    library.addUser(new User(uid, uname, phone));
                    break;

                case 4:
                    library.showPayments();
                    break;

                case 5:
                    System.out.print("User ID: ");
                    int ru = sc.nextInt();
                    System.out.print("Book ID: ");
                    int rb = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Payment Status (PAID / NOT_PAID): ");
                    String ps = sc.nextLine();

                    library.reserveBook(ru, rb, ps);
                    break;

                case 6:
                    System.out.print("Reservation ID: ");
                    int rid = sc.nextInt();
                    library.returnBook(rid);
                    break;

                case 0:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
    }
}

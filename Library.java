import java.util.ArrayList;

public class Library {
    
  private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<User> users = new ArrayList<>();
    private ArrayList<Payment> payments = new ArrayList<>();
    private ArrayList<Reservation> reservations = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        BookFileHandler.addBook(book);
        System.out.println("Book added successfully.");
    }

    public void addUser(User user) {
        users.add(user);
        UserFileHandler.addUser(user);
        System.out.println("User added successfully.");
    }

    public void showAvailableBooks() {
        System.out.println("\nAvailable Books:");
        for (Book book : books) {
            book.displayBook();
        }
    }

    public void showPayments() {
        System.out.println("\nPayments:");
        for (Payment p : payments) {
            p.displayPayment();
        }
    }

    public void reserveBook(int userId, int bookId, String paymentStatus) {

        User user = null;
        Book book = null;

        for (User u : users) {
            if (u.getUserId() == userId) {
                user = u;
                break;
            }
        }

        for (Book b : books) {
            if (b.getBookId() == bookId && b.isAvailable()) {
                book = b;
                break;
            }
        }

        if (user == null || book == null) {
            System.out.println("Invalid user or book unavailable.");
            return;
        }

        int paymentId = payments.size() + 1;
        Payment payment = new Payment(paymentId, 200, paymentStatus);
        payments.add(payment);
        PaymentFileHandler.addPayment(payment);   


        if (!paymentStatus.equalsIgnoreCase("PAID")) {
            System.out.println("Payment NOT PAID. Reservation cancelled.");
            return;
        }

        int reservationId = reservations.size() + 1;
        Reservation reservation = new Reservation(reservationId, user, book);
        reservations.add(reservation);
        book.reserveCopy();

        ReservationFileHandler.addReservation(reservation, paymentId);
        BookFileHandler.updateAvailableCopies(
        book.getBookId(),
        book.getAvailableCopies()
        );

        System.out.println("Book reserved successfully.");
    }

    public void returnBook(int reservationId) {
        for (Reservation r : reservations) {
            if (r.getReservationId() == reservationId && !r.isReturned()) {
                r.returnBook();
                BookFileHandler.updateAvailableCopies(
                r.getBook().getBookId(),
                r.getBook().getAvailableCopies()
        );

                System.out.println("Book returned successfully.");
                return;
            }
        }
        System.out.println("Invalid reservation ID.");
    }
}

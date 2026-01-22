import java.time.LocalDate;

public class Reservation {
    
    private int reservationId;
    private User user;
    private Book book;
    private LocalDate reservedDate;
    private LocalDate returnDate;

    public Reservation(int reservationId, User user, Book book) {
        this.reservationId = reservationId;
        this.user = user;
        this.book = book;
        this.reservedDate = LocalDate.now();
        this.returnDate = null;
    }

    public int getReservationId() {
        return reservationId;
    }

    public User getUser() { 
        return user; 
    }

    public Book getBook() { 
        return book; 
    }
    public String getReservedDate() { 
        return reservedDate.toString(); 
    }

    public boolean isReturned() {
        return returnDate != null;
    }

    public void returnBook() {
        returnDate = LocalDate.now();
        book.returnCopy();
    }

    public void displayReservation(String paymentStatus) {
        System.out.println(
                reservationId + " | " +
                user.getUsername() + " | " +
                book.getName() + " | " +
                paymentStatus + " | " +
                reservedDate + " | " +
                (returnDate == null ? "Not Returned" : returnDate)
        );
    }
}

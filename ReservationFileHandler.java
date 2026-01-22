import java.io.RandomAccessFile;

public class ReservationFileHandler {
     private static final String FILE = "reservations.txt";

    public static void addReservation(Reservation r, int paymentId) {
        try {
            RandomAccessFile f = new RandomAccessFile(FILE, "rw");
            f.seek(f.length());
            f.writeBytes(
                r.getReservationId() + "," +
                r.getUser().getUserId() + "," +
                r.getBook().getBookId() + "," +
                paymentId + "," +
                r.getReservedDate() + "," +
                "NOT_RETURNED\n"
            );
            f.close();
        } catch (Exception e) {
            System.out.println("Reservation file write error");
        }
    }
}

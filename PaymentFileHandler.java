import java.io.RandomAccessFile;

public class PaymentFileHandler {
     private static final String FILE = "payments.txt";

    public static void addPayment(Payment p) {
        try {
            RandomAccessFile f = new RandomAccessFile(FILE, "rw");
            f.seek(f.length());
            f.writeBytes(
                p.getPaymentId() + "," +
                p.getAmount() + "," +
                p.getPaymentStatus() + "," +
                p.getPaymentDate() + "\n"
            );
            f.close();
        } catch (Exception e) {
            System.out.println("Payment file write error");
        }
    }
}

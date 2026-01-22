import java.time.LocalDate;

public class Payment {
    
   private int paymentId;
    private double amount;
    private LocalDate paymentDate;
    private String paymentStatus;

    public Payment(int paymentId, double amount, String paymentStatus) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.paymentStatus = paymentStatus;
        this.paymentDate = LocalDate.now();
    }

    public double getAmount() { 
        return amount; 
    }

    public String getPaymentDate() { 
        return paymentDate.toString(); 
    }

    public int getPaymentId() {
        return paymentId;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void displayPayment() {
        System.out.println(paymentId + " | " + amount + " | " +
                paymentStatus + " | " + paymentDate);
    }
}

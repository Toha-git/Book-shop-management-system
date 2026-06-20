package entity;
public class Payment {
    private int paymentId;
    private String paymentDate;
    private String method;
    private float amount;

    public Payment() {
        System.out.println("E-Payment");
    }

    public Payment(int paymentId, String paymentDate, String method, float amount) {
        System.out.println("P-Payment");
        this.paymentId = paymentId;
        this.paymentDate = paymentDate;
        this.method = method;
        this.amount = amount;
    }

    public int getPaymentId() {
        return paymentId;
    }

    public String getPaymentDate() {
        return paymentDate;
    }

    public String getMethod() {
        return method;
    }

    public float getAmount() {
        return amount;
    }

    public void showPaymentDetails() {
        System.out.println("Payment ID: " + paymentId);
        System.out.println("Payment Date: " + paymentDate);
        System.out.println("Payment Method: " + method);
        System.out.println("Payment Amount: " + amount);
    }
}

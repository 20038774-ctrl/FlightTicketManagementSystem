package flightticket;

public class Payment {
    private String paymentId;
    private double amount;
    private String method;
    private String paymentStatus;

    public Payment(String paymentId, double amount, String method, String paymentStatus) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.method = method;
        this.paymentStatus = paymentStatus;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public double getAmount() {
        return amount;
    }

    public String getMethod() {
        return method;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public void displayPayment() {
        System.out.println("Payment ID        : " + paymentId);
        System.out.println("Amount            : $" + amount);
        System.out.println("Method            : " + method);
        System.out.println("Payment Status    : " + paymentStatus);
    }
}
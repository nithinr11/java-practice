public class Payment {
    double amount;
    String transactionId;
    String paymentMode;

    void makePayment(double amount) {
        makePayment(amount, "Not Provided", "Not Specified");
    }

    void makePayment(double amount, String transactionId) {
        makePayment(amount, transactionId, "Not Specified");
    }

    void makePayment(double amount, String transactionId, String paymentMode) {
        this.amount = amount;
        this.transactionId = transactionId;
        this.paymentMode = paymentMode;
    }

    void displayDetails() {
        System.out.printf("Amount: Rs. %.2f%n", amount);
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Payment Mode: " + paymentMode);
        System.out.println("--------------------------");
    }
}
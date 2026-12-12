public class Main {
    public static void main(String[] args) {
        Payment payment = new Payment();

        System.out.println("PAYMENT PROCESSING SYSTEM");

        payment.makePayment(1500);
        payment.displayDetails();

        payment.makePayment(2500.50, "TXN1001");
        payment.displayDetails();

        payment.makePayment(799, "TXN1002", "UPI");
        payment.displayDetails();
    }
}
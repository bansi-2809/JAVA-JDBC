package dao;

import model.Payment;
import java.util.ArrayList;
import java.util.List;

public class PaymentDAO {
    private List<Payment> payments = new ArrayList<>();

    public void addPayment(Payment payment) {
        payments.add(payment);
        System.out.println("Payment recorded successfully!");
    }

    public void viewPayments() {
        if (payments.isEmpty()) {
            System.out.println("No payments found.");
        } else {
            for (Payment p : payments) {
                System.out.println(p);
            }
        }
    }
}

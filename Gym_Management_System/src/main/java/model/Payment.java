package model;

import java.util.Date;

public class Payment {
    private int id;
    private int memberId;
    private double amount;
    private Date paymentDate;

    public Payment(int id, int memberId, double amount, Date paymentDate) {
        this.id = id;
        this.memberId = memberId;
        this.amount = amount;
        this.paymentDate = paymentDate;
    }

    public int getId() { return id; }
    public int getMemberId() { return memberId; }
    public double getAmount() { return amount; }
    public Date getPaymentDate() { return paymentDate; }

    @Override
    public String toString() {
        return "Payment{" +
                "id=" + id +
                ", memberId=" + memberId +
                ", amount=" + amount +
                ", paymentDate=" + paymentDate +
                '}';
    }
}

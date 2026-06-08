package business;

import model.Payment;

public class PaymentManager {
    private Payment[] payments;

    public PaymentManager(Payment[] payments) {
        this.payments = payments;
    }

    public Payment[] getPayments() {
        return payments;
    }
}
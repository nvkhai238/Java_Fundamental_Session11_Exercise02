package presentation;

import business.PaymentManager;
import model.CashPayment;
import model.CreditCardPayment;
import model.EWalletPayment;
import model.Payment;
import model.Refundable;

public class Main {
    public static void main(String[] args) {
        Payment[] initialPayments = new Payment[3];
        initialPayments[0] = new CashPayment(150000.0);
        initialPayments[1] = new CreditCardPayment(2500000.0);
        initialPayments[2] = new EWalletPayment(500000.0);

        PaymentManager manager = new PaymentManager(initialPayments);

        System.out.println("--- HE THONG QUAN LY THANH TOAN ---");
        for (Payment payment : manager.getPayments()) {
            payment.printAmount();
            payment.pay();

            if (payment instanceof Refundable) {
                ((Refundable) payment).refund();
            }
            System.out.println("------------------------------------");
        }
    }
}
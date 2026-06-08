package model;

public class CreditCardPayment extends Payment implements Refundable {
    public CreditCardPayment(double amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.printf("Thanh toan bang the tin dung voi so tien: %.2f\n", amount);
    }

    @Override
    public void refund() {
        System.out.printf("Hoan tien vao the tin dung so tien: %.2f\n", amount);
    }
}
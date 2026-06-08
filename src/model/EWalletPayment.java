package model;

public class EWalletPayment extends Payment implements Refundable {
    public EWalletPayment(double amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.printf("Thanh toan bang vi dien tu voi so tien: %.2f\n", amount);
    }

    @Override
    public void refund() {
        System.out.printf("Hoan tien vao vi dien tu so tien: %.2f\n", amount);
    }
}
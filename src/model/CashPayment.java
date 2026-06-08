package model;

public class CashPayment extends Payment {
    public CashPayment(double amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.printf("Thanh toan bang tien mat voi so tien: %.2f\n", amount);
    }
}
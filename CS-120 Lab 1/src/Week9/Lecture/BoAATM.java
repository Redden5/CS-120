package Week9.Lecture;

public class BoAATM implements ATM, ATMSpace{

    @Override
    public boolean deposit(double amount) {
        return false;
    }

    @Override
    public double withdraw(double amount) {
        return 0;
    }

    @Override
    public boolean depositDigitalCoin(double amount) {
        return ATM.super.depositDigitalCoin(amount);
    }

    public boolean depositToMarsAccount(double amount) {
        return false;
    }

    public boolean depositToEarthAccount(double amount) {
        return false;
    }
}

package Week9.Lecture;

public class ChaseATM implements ATM{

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
}

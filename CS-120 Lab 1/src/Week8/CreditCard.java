package Week8;

public class CreditCard {

    public Money getBalance() {
        return new Money(balance);
    }

    private Money balance;

    public Money getCreditLimit() {
        return new Money(creditLimit);
    }

    private Money creditLimit;

    public Person getOwner() {
        return owner;
    }

    private Person owner;

    public CreditCard(Person newCardHolder, Money creditLimit) {
        this.owner = newCardHolder;
        this.balance = new Money(0);
        this.creditLimit = new Money(creditLimit);


    }

    public String getPersonals() {
        return owner.toString();
    }

    public void charge (Money amount) {
        Money newBalance = new Money (balance.add(amount));

        if (newBalance.compareTo(creditLimit) == -1 || newBalance.compareTo(creditLimit) == 0) {
            balance = newBalance;
            System.out.println("Charge: " + amount);
        } else {
            System.out.println("Exceeds credit limit.");
        }
    }

    public void payment (Money amount) {
        balance = balance.subtract(amount);
        System.out.println("Payment: " + amount);
    }
}

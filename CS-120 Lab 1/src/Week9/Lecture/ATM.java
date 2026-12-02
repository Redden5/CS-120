package Week9.Lecture;

public interface ATM {

    public static final double FEE = 0.03;

    /**
     * This method adds money to the account.
     * @param amount The amount to be added, needs to be positive.
     * @return True if it adds, return false if not.
     */
    public abstract boolean deposit(double amount);

    /**
     * This method removes money from the account.
     * @param amount needs to be positive.
     * @return The amount of money removed from the account.
     */
    double withdraw (double amount);

    /**
     * This method adds digital coin to the account.
     * @param amount Needs to be positive.
     * @return True if it is successful.
     */
    default boolean depositDigitalCoin(double amount){
        throw new UnsupportedOperationException();
    }

}

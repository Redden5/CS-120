package Week9.Lecture;

public interface ATMSpace {

    double MARS_FEE = 0.03;
    double EARTH_FEE = 0.01;

    boolean depositToMarsAccount (double amount);
    boolean depositToEarthAccount (double amount);

    /**
     * This method adds digital coin to the account.
     * @param amount Needs to be positive.
     * @return True if it is successful.
     */
    default boolean depositDigitalCoin(double amount){
        throw new UnsupportedOperationException();
    }


}

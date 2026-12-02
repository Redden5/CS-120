package Week11;

public class SoSecException extends Exception {

    public SoSecException (String error) {
        super("Invalid social security number: " + error);

    }
}

public class Payroll {

    public static void main(String[] args) {
        int hours = 40;
        double payRate = 25.0;

        double grossPay = hours * payRate;
        System.out.println("Your gross pay is $" + grossPay);
    }
}

package Week10;

public class Employee extends Person implements Comparable{
    private String employer;
    public String getEmployer() {
        return employer;
    }

    private int payRate;
    public int getPayRate() {
        return payRate;
    }

    protected Employee(String name, int age, char gender, String employer, int payRate) {
        super(name, age, gender);
        this.employer = employer;
        this.payRate = payRate;
    }

    @Override
    public int compareTo(Object o) {
        return 0;
    }
    @Override
    public String toString() {
        return getName() + " " + getAge() + " " + getGender() + " " + getEmployer() + " " + getPayRate();
    }

}

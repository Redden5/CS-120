package Week9.Lecture;

import java.time.LocalDate;
import java.util.ArrayList;

public class Employee extends Person implements Comparable<Person>{
    private double salary;
    private String occupation;
    private LocalDate hireDate;
    private ArrayList<Person> dependants;

    public Employee(String name, LocalDate birthday) {
        super(name, birthday);
        dependants = new ArrayList<>();

    }

    public Employee(String name, LocalDate birthday, double salary, LocalDate hireDate) {
        super(name, birthday, salary, hireDate);

    }

    public String getOccupation() {
        return occupation;
    }

    public void setOccupation(String occupation) {
        this.occupation = occupation;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public LocalDate getHireDate() {
        return hireDate;
    }

    public void setHireDate(LocalDate hireDate) {
        this.hireDate = hireDate;
    }

    public ArrayList<Person> getDependants() {
        return dependants;
    }

    public void setDependants(ArrayList<Person> dependants) {
        this.dependants = dependants;
    }

    @Override
    public double getSSB() {
        return super.getSSB() + 0.20 * salary;
    }

}

package Week11;

import java.io.Serializable;

public class Employee implements Serializable, Comparable {

    private String name;
    private String ssn;
    private int age;

    public Employee (String name, String ssn, int age) {
        this.name = name;
        this.ssn = ssn;
        this.age = age;
    }

    public boolean ageCheck(int age) {
        return (age >= 18 && age <= 65);
    }

    @Override
    public int compareTo(Object o) {
        return 0;
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }
}

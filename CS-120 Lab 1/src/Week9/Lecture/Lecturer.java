package Week9.Lecture;

import Week9.Lecture.Employee;

import java.time.LocalDate;

public class Lecturer extends Employee {

    public Lecturer(String name, LocalDate birthday, double salary, LocalDate hireDate) {
        super(name, birthday, salary, hireDate);
    }
}

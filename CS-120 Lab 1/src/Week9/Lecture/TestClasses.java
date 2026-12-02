package Week9.Lecture;

import Week9.Lecture.Employee;
import Week9.Lecture.Person;

import java.time.LocalDate;
import java.time.Month;

public class TestClasses {

    public static void main(String[] args) {

        Person p = new Person("Husnu", LocalDate.of(1999, Month.APRIL, 1));
        System.out.println(p);
        Person e = new Person("Husnu", LocalDate.of(1999, Month.APRIL, 1), 1000, LocalDate.of(2017, Month.JANUARY, 1));
        System.out.println(e);

        Person e2 = new Employee("Husnu", LocalDate.of(1999, Month.APRIL, 1), 1000, LocalDate.of(2017, Month.JANUARY, 1));
        System.out.println(e2);

        ATM atm = new BoAATM();
        ATMSpace atms = new BoAATM();

    }
}

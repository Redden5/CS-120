package Week9.Lecture;

import java.time.LocalDate;
import java.util.Objects;

public class Person implements Comparable<Person> {

    private String name;

    public Person(String name, LocalDate birthday, double salary, LocalDate hireDate) {

    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null) {
            name = name.toUpperCase();
        }
        this.name = name;
    }

    private LocalDate birthday;

    public LocalDate getBirthday() {
        return birthday;
    }

    public void setBirthday(LocalDate birthday) {
        this.birthday = birthday;
    }

    public Person (String name, LocalDate birthday){

    }

    @Override
    public String toString() {
        return "Name: " + name + "birth day: " + birthday.toString();
    }

    @Override
    public boolean equals(Object obj) { //Object is not the same as "Objects" this is a method library.
        if (this == obj) return true;
        if (obj instanceof Person p) {
            return (Objects.equals(name, p.name) && Objects.equals(birthday, p.birthday));
        }
        return false;
    }

    @Override
    public int compareTo(Person o) {
        return birthday.compareTo(o.birthday);
    }

    public String getOccupation() { //Gets override by the getOccupation method in Employee class.
        return "";
    }

    public double getSSB() {
        return 1200;
    }

    public final void changeName(String name) {
        this.name = name;
    }

    protected void helplerForChangeName() {

    }
}

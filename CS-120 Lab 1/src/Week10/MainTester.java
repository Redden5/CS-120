package Week10;

import java.util.Arrays;

public class MainTester {
    public static void main(String[] args) {

        Employee[] employeeArray = new Employee[17];

        employeeArray[0] = new Employee("Brandon", 19, 'M', "HomeDepot", 18);
        employeeArray[1] = new Employee("Elise", 17, 'F', "Fireside", 9);
        employeeArray[2] = new Employee("Grayson", 18, 'M', "Palmer Engineering", 17);
        employeeArray[3] = new Employee("Zoe", 20, 'F', "HomeDepot", 15);
        employeeArray[4] = new Employee("Taylor", 18, 'M', "HomeDepot", 18);
        employeeArray[5] = new Employee("Nick", 19, 'M', "Walmart", 15);
        employeeArray[6] = new Employee("Will", 18, 'M', "Pita Pit", 12);
        employeeArray[7] = new Employee("Mike", 42, 'M', "Walmart", 20);
        employeeArray[8] = new Employee("Jeremy", 48, 'M', "Holiday Inn", 24);
        employeeArray[9] = new Employee("Sarah", 32, 'F', "Salon", 20);
        employeeArray[10] = new Employee("Jamin", 21, 'M', "Barber", 20);
        employeeArray[11] = new Employee("Connor", 19, 'M', "Toyota", 25);
        employeeArray[12] = new Employee("Michelle", 56, 'F', "Target", 14);
        employeeArray[13] = new Employee("Dylan", 24, 'M', "Target", 15);
        employeeArray[14] = new Employee("Brad", 34, 'M', "Mattress Firm", 30);
        employeeArray[15] = new Employee("Leah", 39, 'F', "Kepro", 40);
        employeeArray[16] = new Employee("Leah", 39, 'F', "Kepro", 40);

        Arrays.sort(employeeArray);
        for (Employee employee : employeeArray) {
            System.out.println(employee.toString());
        }

        Arrays.parallelSort(employeeArray);
        for (Employee employee : employeeArray) {
            System.out.println(employee.toString());
        }
    }

}

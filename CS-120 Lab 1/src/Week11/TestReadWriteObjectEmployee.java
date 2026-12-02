package Week11;

public class TestReadWriteObjectEmployee {
    public static void main(String[] args) {

        Employee employee1 = new Employee("Brandon Redden", "573-56-3839", 19);
        Employee employee2 = new Employee("Elise Pye", "573-57-0193", 17);
        Employee employee3 = new Employee("Grayson Maddox", "567-58-295856", 18);
        Employee employee4 = new Employee("Zoe Green", "568-68-1102", 20);
        Employee employee5 = new Employee("Taylor Blake", "673-0-49856", 18);
        Employee employee6 = new Employee("Linda Blake", "583-10-1857", 72);
        Employee employee7 = new Employee("Sarah Pye", "111-11-1111", 34);
        Employee employee8 = new Employee("Leah Redden", "745-64-0173", 39);
        Employee employee9 = new Employee("Matt Winfree", "573-432234", 40);
        Employee employee10 = new Employee("Harris Coulter", "583-12-2829", 16);
        Employee employee11 = new Employee("Gavin Cole", "582-19-3937", 19);
        Employee employee12 = new Employee("Seth Casto", "235897", 17);
        Employee employee13 = new Employee("Trey Ambrose", "482-10-2826", 18);
        Employee employee14 = new Employee("Brynn Winfree", "482-14-1038", 8);
        Employee employee15 = new Employee("Bailey Winfree", "183-23-4820", 1);
        Employee[] employees = {employee1, employee2, employee3, employee4, employee5, employee6,
                employee7, employee8, employee9, employee10, employee11, employee12, employee13,
                employee14, employee15};

        EmployeeWriter employeeFile = new EmployeeWriter("employee.ser");
        employeeFile.openFile();

        for (Employee employee : employees) {
            employeeFile.writeEmployee(employee);
        }

        System.out.println();

        EmployeeReader employeeRead = new EmployeeReader("employee.ser");
        employeeRead.openFile();

        System.out.println(employeeRead.readEmployee());

    }
}

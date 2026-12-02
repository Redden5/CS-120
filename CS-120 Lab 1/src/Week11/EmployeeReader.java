package Week11;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class EmployeeReader {

    public String filePath;
    public EmployeeReader (String filePath) {
        this.filePath = filePath;
    }

    public Employee readEmployee() {
        try {
            FileInputStream fileInput = new FileInputStream(filePath);
            ObjectInputStream objectInput = new ObjectInputStream(fileInput);
            Employee employee = (Employee) objectInput.readObject();
            objectInput.close();
            fileInput.close();
            return employee;
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error occurred while reading employees: " + e.getMessage());
            return null;
        }
    }

    public void openFile() {
        try {
            FileInputStream fileInput = new FileInputStream(filePath);
            fileInput.close();
        } catch (IOException e) {
            System.out.println("Error occurred while opening file: " + e.getMessage());
        }
    }
}

package Week11;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class EmployeeWriter {

    public String filePath;

    public EmployeeWriter (String filePath) {
        this.filePath = filePath;
    }

    public void writeEmployee (Employee employee) {
        try {
            FileOutputStream fileOutput = new FileOutputStream(filePath);
            ObjectOutputStream objectOutput = new ObjectOutputStream(fileOutput);
            objectOutput.writeObject(employee);
            objectOutput.close();
            fileOutput.close();
            System.out.println("Employee has been written to the file successfully");

        } catch (IOException e) {
            System.out.println("Error while writing employee: " + e.getMessage());
        }
    }

    public void openFile() {
        try {
            FileOutputStream fileOutput = new FileOutputStream(filePath);
            fileOutput.close();
        } catch (IOException e) {
            System.out.println("Error occurred while opening file: " + e.getMessage());
        }
    }
}

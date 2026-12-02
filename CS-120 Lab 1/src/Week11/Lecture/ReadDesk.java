package Week11.Lecture;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class ReadDesk {
    public static void main(String[] args) {
        ArrayList<Desk> desks = new ArrayList<>();
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the file path");
        String path = in.nextLine();
        try {
            BufferedReader bf = new BufferedReader(new FileReader(path));
            String header = bf.readLine();
            String line = "";
            while((line = bf.readLine()) != null){
                String [] values = line.split("\\s+");
                Desk d = new Desk(values[0], values[1], Integer.parseInt(values[2]));
                desks.add(d);
            }

        } catch (FileNotFoundException e) {
            System.out.println("File not found");;
        } catch (IOException e) {
            System.out.println("Cannot read the file");
        }

        System.out.println(desks);
    }
}

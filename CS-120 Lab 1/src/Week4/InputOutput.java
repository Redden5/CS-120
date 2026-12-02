package Week4;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.Scanner;
import java.io.*;

public class InputOutput {
    public static void main(String[] args) throws IOException {
        String filePath = "Numbers.txt";
        File file = new File(filePath);
        Scanner in = new Scanner(file);
        while(in.hasNextLine()) {
            System.out.println(in.nextLine());
        }
        in.close();

        System.out.println("\n\n\n");

        BufferedReader br = new BufferedReader((new FileReader(filePath)));
        String line = "";
        while((line = br.readLine()) != null){
            System.out.println(line);
        }
        br.close();

        PrintWriter writer = new PrintWriter(new FileWriter(filePath, true));
        writer.append(90 + "");
        writer.flush();
        writer.close();

    }
}

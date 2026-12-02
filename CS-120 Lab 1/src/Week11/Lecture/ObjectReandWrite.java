package Week11.Lecture;

import java.io.*;
import java.util.ArrayList;

public class ObjectReandWrite {
    public static void main(String[] args) {
        Desk [] desks = new Desk[1];
        Desk d = new Desk("wood", "red", 100);
        desks [0] = d;
        writeObject(desks);
        ArrayList<Desk> listDesks = readObject();
        System.out.println(listDesks);
    }

    private static ArrayList<Desk> readObject() {
        ArrayList<Desk> toReturn = new ArrayList<>();
        Desk desk;
        boolean endOfTheFile = false;

        FileInputStream fstream = null;
        try {
            fstream = new FileInputStream("desk.dat");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            System.out.println("File not found.");
        }
        ObjectInputStream inputFile = null;
        try {
            inputFile = new ObjectInputStream(fstream);
        } catch (IOException e) {
            e.printStackTrace();
        }

        while (!endOfTheFile) {
            try {
                desk = (Desk) inputFile.readObject();
                toReturn.add(desk);
            } catch (EOFException e) {
                endOfTheFile = true;
            } catch (IOException e) {
                e.printStackTrace();
                System.out.println("Cannot read the file");
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
                System.out.println("Cannot find the class");
            }
        }

        try {
            inputFile.close();
        } catch (IOException e) {
            System.out.println("Object stream is null");
        }
        return toReturn;
    }

    private static void writeObject(Desk[] desks) {
        FileOutputStream fstream = null;
        try {
            fstream = new FileOutputStream("desk.dat");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            System.out.println("File not found.");
        }

        ObjectOutputStream outputFile = null;
        try {
            outputFile = new ObjectOutputStream(fstream);
        } catch (IOException e) {
             e.printStackTrace();
        }

        for (int i = 0; i < desks.length; i++) {
            try {
                outputFile.writeObject(desks[i]);
            } catch (IOException e) {
                e.printStackTrace();
                System.out.println("Cannot write in file.");
            }
        }

        try {
            outputFile.flush();
            outputFile.close();
        } catch (IOException e) {
            System.out.println("Could not close file");
        }
    }
}

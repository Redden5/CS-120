package Week9;

import java.io.*;
import java.util.Scanner;
import java.util.StringTokenizer;

public class SecretDemo {
    public static void main(String[] args) {

        String file = "secret.txt";
        try (BufferedReader reader = new BufferedReader((new FileReader(file)))) {
            StringBuilder fileContent = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                fileContent.append(line).append(" ");
            }
            reader.close();

            String[] wordSplit = fileContent.toString().split("\\s+");
            processTokens(wordSplit);

            StringTokenizer tokenizer = new StringTokenizer(fileContent.toString());
            String[] wordsTokenizer = new String[tokenizer.countTokens()];
            int index = 0;
            while (tokenizer.hasMoreTokens()) {
                wordsTokenizer[index++] = tokenizer.nextToken();
            }
            processTokens(wordsTokenizer);

        } catch (IOException e) {
            System.err.println("Error reading the file: " + file);
        }
    }

    private static void processTokens(String[] words) {
        StringBuilder secretMessage = new StringBuilder();
        for (int i = 0; i < words.length; i+= 5) {
            if (i < words.length) {
                String word = words[i];
                char firstLetter = word.charAt(0);
                secretMessage.append(Character.toUpperCase(firstLetter));
            }
        }
        System.out.println("Secret Message: " + secretMessage.toString());
    }
}

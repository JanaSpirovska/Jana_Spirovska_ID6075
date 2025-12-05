import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        String n;
        int weight = 0;
        InputStreamReader inputStreamReader = new InputStreamReader(System.in);
        BufferedReader bufferedReader = new BufferedReader(inputStreamReader);

        try {
            while (true) {
                System.out.println("Input some string or 'exit' to exit.");
                n = bufferedReader.readLine();
                if (n.equalsIgnoreCase("exit")) {
                    break;
                }
                System.out.println("The length of the string " + n + " is: " + n.length());
                for (int i = 0; i < n.length(); i++) {
                    weight += n.charAt(i);
                }
                System.out.println("The weight of the word is (sum of the ASCII character representing each character in the string): " + weight);
            }

        } catch (IOException exception) {
            exception.printStackTrace();
        } //catch (NumberFormatException e) {
           // System.out.println("Invalid input...");
       // } // This is not needed as we have a string, and we do not need to check for numbers.

    }
}
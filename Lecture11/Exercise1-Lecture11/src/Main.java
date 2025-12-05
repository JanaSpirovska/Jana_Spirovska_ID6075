import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) {
       String name = "";
       int year = 0;
       double height = 0;
       int weight = 0;

        InputStreamReader inputStreamReader = new InputStreamReader(System.in);
        BufferedReader bufferedReader = new BufferedReader(inputStreamReader);

        try {
            System.out.println("What is your name? ");
            name = bufferedReader.readLine();

            System.out.println("Which year were you born in? ");
            year = Integer.parseInt(bufferedReader.readLine());

            System.out.println("What is your height? ");
            height = Double.parseDouble(bufferedReader.readLine());

            System.out.println("What is your weight? ");
            weight = Integer.parseInt(bufferedReader.readLine());

            System.out.println("Name: " + name);
            System.out.println("This year you're gonna turn " + (2025 - year));
            System.out.println("Body mass index (BMI): " + (weight / (height * height)));
        } catch(IOException exception) {
            exception.printStackTrace();
        } catch(NumberFormatException e) {
            System.out.println("Invalid input...");
        }


    }
}
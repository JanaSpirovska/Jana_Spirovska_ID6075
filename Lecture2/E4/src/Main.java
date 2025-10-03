import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //The Weather Oracle
        System.out.println("Hello world!");
        int temperature;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the current temperature: ");
        try {
            temperature = scanner.nextInt();

            switch (temperature) {
                case 30:
                    System.out.println("It is very hot!");
                    break;
                case 20:
                    System.out.println("It's warm");
                    break;
                case 10:
                    System.out.println("It's ok");
                    break;
                case 0:
                    System.out.println("It's cold");
                default:
                    if (temperature > 30) {
                        System.out.println("It's freezing");
                    } else {
                        System.out.println("It is " + temperature + " degrees");
                    }
            }
        } catch (Exception e) {
            System.out.println("Invalid input");
      }
    }
}
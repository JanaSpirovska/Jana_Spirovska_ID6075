import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        Scanner scanner = new Scanner(System.in);
        String name;

        System.out.println("Enter your name: ");
        name = scanner.nextLine();

        int length = name.length();
        System.out.println("Length of name: " + length);

        char middleChar;
        if (length % 2 == 0) {
            middleChar = name.charAt(length/2 - 1); // length is divided by two to find the middle char, 1 is then subtracted since the index starts from 0
        }
        else {
            middleChar = name.charAt(length/2);
        }
        System.out.println("Middle character is: " + middleChar);
    }
}
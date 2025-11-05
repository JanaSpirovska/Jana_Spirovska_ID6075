import java.util.Scanner;


public class Main {
    int fibonacci(int n) {
        if (n == 1 || n == 2) {
            return 1;
        }
        int f = 0;
        int f1 = 1;
        int f2 = 1;
        for (int i = 3; i <= n; i++) {
            f = f1 + f2;
            f1 = f2;
            f2 = f;
        }
        return f;
    }

    public static void main(String[] args) {
        System.out.println("Enter a number to display the first n numbers in the Fibonacci sequence: ");
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        fibonacci(n);

    }
}
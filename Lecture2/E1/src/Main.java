public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        int a = 12;
        int b = 5;

        int addition = a + b;
        int subtraction = a - b;
        int product = a * b;
        double division = (double) a / b; // We need to cast this because sometimes the result will be an integer and sometimes the result will be a double

        System.out.println("The sum of the numbers is: " + addition);
        System.out.println("The difference of the numbers is: " + subtraction);
        System.out.println("The product of the numbers is: " + product);
        System.out.println("The result of dividing the first number by the second one is: " + division);
    }
}
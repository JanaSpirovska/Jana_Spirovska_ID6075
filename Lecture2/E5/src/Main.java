import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("Welcome to the academy!");
        Random random = new Random();
        int score = random.nextInt(0, 101);
        String grade, message;
        if(score >= 90) {
            grade = "A";
        }
        if(score >= 80) {
            grade = "B";
        }
        if (score >= 70) {
            grade = "C";
        }
        if (score >= 60) {
            grade = "D";
        }
        else {
            grade = "F";
        }
        switch(grade) {
            case "A":
                message = ("Excellent work!");
                break;
            case "B":
                message = ("Good work!");
                break;
            case "C":
                message = ("Good effort!");
                break;
            case "D":
                message = ("Need more work!");
                break;
            case "F":
                message = ("Better luck next time!");
                break;
            default:
                message = ("Not present");
                break;
        }
        System.out.println("You've earned a " + grade + "! " + message);
    }
}
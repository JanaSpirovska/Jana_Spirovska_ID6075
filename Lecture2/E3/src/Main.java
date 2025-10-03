import java.util.Random;

public class Main {
    public static void main(String[] args) {

        System.out.println("Welcome to the guessing game!!!");
        Random random = new Random();
        int score;
        score = random.nextInt(0, 101);
        System.out.println("The score that was generated is: " + score);
        if(score >= 60) {
            System.out.println("You have passed the exam!");
        }
        else {
            System.out.println("You have failed the exam...");
        }
    }
}
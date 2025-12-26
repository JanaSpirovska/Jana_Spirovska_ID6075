import java.util.List;
import java.util.Scanner;
public class Demo {
    public static void main(String[] args) {
        List<String> SFBooks  = new List<String>();
        List<String> AdventureBooks = new List<String>();

        Scanner scanner = new Scanner(System.in);
        System.out.println("-----------Menu-----------");
        System.out.println("Options: ");
        System.out.println("1. Input SF book.");
        System.out.println("2. Input Adventure book.");
        System.out.println("3. List all books.");
        System.out.println("4. List the oldest book.");
        System.out.println("5. List the most expensive book.");
        System.out.println("6. List the average price of all books.");
        System.out.println("7. Exit the program");
        int optionChosen = scanner.nextInt();

        switch(optionChosen) {
            case 1:
                System.out.println("Input the details for the SF book: ");
                break;
            case 2:
                System.out.println("Input the details for the Adventure book: ");
                break;
            case 3:
                System.out.println("List of all the books: ");
                break;
            case 4:
                System.out.println("Oldest book in the list: ");
                break;
            case 5:
                System.out.println("Most expensive book in the list: ");
                break;
            case 6:
                System.out.println("Average price of all the books: ");
                break;
            case 7:
                System.out.println("Exiting the program...");
                break;
            default:
                System.out.println("Unknown option.");
                break;
        }
    }

}

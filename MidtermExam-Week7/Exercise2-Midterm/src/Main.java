import java.util.ArrayList;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Contact> contacts = new ArrayList<>();



        for (int i = 1; i <= 5; i++) {
            System.out.println("Enter details for contact " + i + ":");
            System.out.print("Name: ");
            String name = scanner.nextLine();
            System.out.print("Phone number: ");
            String phoneNumber = scanner.nextLine();
            System.out.print("Email: ");
            String email = scanner.nextLine();

            Contact contact = new Contact(name,phoneNumber,email);
            contacts.add(contact);

        }



        scanner.close();
    }
}
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Demo {
    public static void main(String[] args) {
        ArrayList<String> SFBooks  = new ArrayList<String>();
        ArrayList<String> AdventureBooks = new ArrayList<String>();
        List<String> Books = new List<String>();
        Scanner scanner = new Scanner(System.in);

        int input = 0;
        while(true) {
            System.out.println("-----------Menu-----------");
            System.out.println("Options: ");
            System.out.println("1. Input SF book.");
            System.out.println("2. Input Adventure book.");
            System.out.println("3. List all books.");
            System.out.println("4. List the oldest book.");
            System.out.println("5. List the most expensive book.");
            System.out.println("6. List the average price of all books.");
            System.out.println("7. Exit the program");

            try {
                input = Integer.parseInt(scanner.nextLine());

                switch (input) {
                    case 1:
                        System.out.println("Input the details for the SF book: ");
                        System.out.println("Enter the title for the SF book: ");
                        String title1 = scanner.nextLine();
                        System.out.println("Enter the author for the SF book: ");
                        String author1 = scanner.nextLine();
                        System.out.println("Enter the price for the SF book: ");
                        double price1 = Double.parseDouble(scanner.nextLine());
                        System.out.println("Enter the language for the SF book: ");
                        String language1 = scanner.nextLine();
                        System.out.println("Enter the publishYear for the SF book: ");
                        int publishYear1 = Integer.parseInt(scanner.nextLine());
                        System.out.println("Is it a bestseller?: ");
                        boolean bestSeller1 = Boolean.parseBoolean(scanner.nextLine());

                        SFBook sfBook = new SFBook(title1,author1,price1,language1,publishYear1,bestSeller1);
                        SFBooks.add(sfBook);
                        break;
                    case 2:
                        System.out.println("Input the details for the Adventure book: ");
                        System.out.println("Input the details for the adventure book: ");
                        System.out.println("Enter the title for the adventure book: ");
                        String title2 = scanner.nextLine();
                        System.out.println("Enter the author for the adventure book: ");
                        String author2 = scanner.nextLine();
                        System.out.println("Enter the price for the adventure book: ");
                        double price2 = Double.parseDouble(scanner.nextLine());
                        System.out.println("Enter the language for the adventure book: ");
                        String language2 = scanner.nextLine();
                        System.out.println("Enter the publishYear for the adventure book: ");
                        int publishYear2 = Integer.parseInt(scanner.nextLine());
                        System.out.println("Is it a children's book??: ");
                        boolean childrenBook2 = Boolean.parseBoolean(scanner.nextLine());

                        AdventureBook adventureBook = new AdventureBook(title2,author2,price2,language2,publishYear2,childrenBook2);
                        AdventureBooks.add(adventureBook);
                        break;
                    case 3:
                        System.out.println("List of all the books: ");
                        Books = Stream.concat(SFBooks.stream(), AdventureBooks.stream()).collect(Collectors.toList());
                        Books.stream().forEach(Book -> book.printAttributes());
                        break;
                    case 4:
                        System.out.println("Oldest book in the list: ");
                        Books = Stream.concat(SFBooks.stream(), AdventureBooks.stream()).collect(Collectors.toList());
                        books.stream().min(Comparator.comparingInt(book -> {
                            if (book instanceOf SFBook) {
                                return ((SFBook) book).getPublishYear();
                            } else {
                                return (AdventureBook) book).
                            }
                        }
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
                        System.out.println("Invalid option.");
                        break;
                }

            } catch (NumberFormatException e){
                e.printStackTrace();
            }
        }



    }

}

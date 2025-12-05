import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Book> books = new ArrayList<>();
        books.add(new Book("BTitle", "Author2", 4324, 222));
        books.add(new Book("ATitle", "Author5", 1232, 332));
        books.add(new Book("DTitle", "Author3", 4434, 122));
        books.add(new Book("ETitle", "Author1", 2333, 421));
        books.add(new Book("CTitle", "Author4", 4545, 344));

        books = books.stream().sorted(Comparator.comparing(book -> book.getTitle())).collect(Collectors.toList());

        books.stream().forEach(book -> book.printAttributes());

        Book cheapestBook =  books.stream().min(Comparator.comparingDouble(book -> book.getPrice())).orElse(null);
        cheapestBook.printAttributes();

        books.stream().min(Comparator.comparingDouble(book -> book.getPrice())).ifPresent(book
                -> {
                    System.out.println("Cheapest book: ");
                    book.printAttributes();
                }
        );

        System.out.println();

        Book mostExpensive =  books.stream().max(Comparator.comparingDouble(book -> book.getPrice())).orElse(null);
        mostExpensive.printAttributes();

        books.stream().max(Comparator.comparingDouble(book -> book.getPrice())).ifPresent(book
                -> {
                   System.out.println("Most Expensive book: ");
                   book.printAttributes();
                 }
        );

        boolean result = books.stream().anyMatch(book -> book.getQuantity() > 1000);
        System.out.println("Is there at least one book with a quantity over 1000? " + result);

        books.stream().filter(book -> book.getQuantity() > 1000).forEach(book -> book.printAttributes());
    }
}
public class SFBook extends Book {
    private int publishYear;
    private boolean bestSeller;

    public SFBook(String title, String author, double price, String language, int publishYear, boolean bestSeller) {
        super(title,author,price,language);
        this.publishYear = publishYear;
        this.bestSeller = bestSeller;
    }

    public SFBook() {
    }

    @Override
    public void printAttributes() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
        System.out.println("Language: " + language);
        System.out.println("Publish Year: " + publishYear);
        System.out.println("Is this book a best seller? " + bestSeller);
    }

    @Override
    public double getPrice() {
        return price;
    }
}

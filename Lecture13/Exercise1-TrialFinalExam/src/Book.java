public abstract class Book {
    public String title;
    public String author;
    public double price;
    public String language;
    public abstract void printAttributes();
    public abstract double getPrice();

    public Book(String title, String author, double price, String language) {
        this.title = title;
        this.author = author;
        this.price = price;
        this.language = language;
    }

    public Book() {
    }
}

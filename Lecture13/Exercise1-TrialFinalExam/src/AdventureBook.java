public class AdventureBook extends Book {
    private int publishYear;

    public AdventureBook(int publishYear) {
        this.publishYear = publishYear;
    }

    public AdventureBook() {
    }

    @Override
    public void printAttributes() {
        System.out.println("Publish Year: " + publishYear);
    }

    @Override
    public double getPrice() {
        return price;
    }
}

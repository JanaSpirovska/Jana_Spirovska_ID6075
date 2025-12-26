public class SFBook extends Book {
    private int publishYear;
    private boolean bestSeller;

    public SFBook(int publishYear, boolean bestSeller) {
        this.publishYear = publishYear;
        this.bestSeller = bestSeller;
    }

    public SFBook() {
    }

    @Override
    public void printAttributes() {
        System.out.println("Publish Year: " + publishYear);
        System.out.println("Is this book a best seller? " + bestSeller);
    }

    @Override
    public double getPrice() {
        return price;
    }
}

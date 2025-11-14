public class Main {
    public static void main(String[] args) {
        EBook eBook = new EBook("Java java", "Java Master", 3, 34, 345);
        Movie movie = new Movie("The story of Java", "James Anderson", 23, 34);


        eBook.download();
        eBook.open();
        eBook.readPage(2);
        eBook.readPage(4);
        eBook.close();
        System.out.println();

        movie.play();
        movie.pause();
        movie.stop();
    }
}
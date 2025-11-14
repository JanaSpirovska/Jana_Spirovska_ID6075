public class EBook implements MediaItem, Readable, Downloadable{
    private String title;
    private String creator;
    private int pageNumber;

    private int numberOfPages;
    private int fileSize;

    public EBook(String title, String creator, int pageNumber, int fileSize, int numberOfPages) {
        this.title = title;
        this.creator = creator;
        this.pageNumber = pageNumber;
        this.numberOfPages = numberOfPages;
        this.fileSize = fileSize;
    }

    @Override
    public String getTitle() {
        return title;
    }

    @Override
    public String getCreator() {
        return creator;
    }

    @Override
    public void open() {
        System.out.println("The e-book is opened.");
    }

    @Override
    public void readPage(int pageNumber) {
        if (pageNumber > 0 && pageNumber < numberOfPages) {
            System.out.println("Opening at page " + pageNumber);
            System.out.println("Page " + pageNumber + " is being read.");
        } else {
            System.out.println("That page does not exist.");
        }
    }

    @Override
    public void close() {
        System.out.println("The e-book is closed.");
    }

    @Override
    public void download() {
        System.out.println("The e-book with size " + fileSize + " is being downloaded.");
    }
}

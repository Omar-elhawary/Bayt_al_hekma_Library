public class Book extends LibraryItem {
    private String author;

    public Book(int id, String title, String author) {
        super(id, title, "Book", 0.50);
        this.author = author;
    }

    @Override
    public String getExtraDetail() {
        return "Author: " + author;
    }
}

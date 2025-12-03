public class Book {
    private String title;
    private String author;
    private String code;

    public Book(String title, String author, String code) {
        this.title=title;
        this.author = author;
        this.code = code;
    }

    @Override
    public String toString() {
        return title + " (" + code + ")";
    }
}

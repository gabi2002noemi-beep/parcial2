public class Book {
    private String title;
    private String author;
    private String code;

    public Book(String title, String author, String code) {
        this.title=title;
        this.author = author;
        this.code = code;
    }
    //// Devuelve el título y el código del libro en texto
    @Override
    public String toString() {
        return title + " (" + code + ")";
    }
}

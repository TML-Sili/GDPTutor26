package bibliothek;

public class Book {
    String title;
    String author;
    boolean isBorrowed;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.isBorrowed = false; // neues Buch ist nicht ausgeliehen
    }
}

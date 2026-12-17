package bibliothek;

import java.util.ArrayList;

public class Customer {
    String name;
    int numberBorrowed;
    ArrayList<Book> listBorrowed;

    public Customer(String name) {
        this.name = name;
        this.numberBorrowed = 0;
        this.listBorrowed = new ArrayList<>();
    }

    public void borrow(Book book) {
        // Nicht möglich, wenn das Buch schon ausgeliehen ist oder bereits 5 Bücher ausgeliehen sind
        if (book.isBorrowed || numberBorrowed >= 5) {
            System.out.println("Ausleihe nicht möglich");
            return;
        }
        listBorrowed.add(book);
        numberBorrowed++;
        book.isBorrowed = true;
        System.out.println("Ausleihe erfolgreich");
    }
}

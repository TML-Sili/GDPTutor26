package bibliothek;

// Entfernen Sie /* und */, sobald Sie diese Aufgabe implementiert haben.
/*
import org.junit.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.Assert.*;

public class BibliothekTests {

    private String captureBorrow(Customer c, Book b) {
        PrintStream orig = System.out;
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(out));
            c.borrow(b);
        } finally {
            System.setOut(orig);
        }
        return out.toString().trim();
    }

    @Test
    public void testKonstruktoren() {
        Book b = new Book("Titel", "Autor");
        assertEquals("Titel", b.title);
        assertEquals("Autor", b.author);
        assertFalse(b.isBorrowed);

        Customer c = new Customer("Alice");
        assertEquals("Alice", c.name);
        assertEquals(0, c.numberBorrowed);
        assertNotNull(c.listBorrowed);
        assertTrue(c.listBorrowed.isEmpty());
    }

    @Test
    public void testAusleiheErfolgreichUndBereitsAusgeliehen() {
        Book harry = new Book("Harry Potter", "J.K. Rowling");
        Customer alice = new Customer("Alice");
        Customer bob = new Customer("Bob");

        assertEquals("Ausleihe erfolgreich", captureBorrow(alice, harry));
        assertTrue(harry.isBorrowed);
        assertEquals(1, alice.numberBorrowed);
        assertTrue(alice.listBorrowed.contains(harry));

        assertEquals("Ausleihe nicht möglich", captureBorrow(bob, harry));
        assertEquals(0, bob.numberBorrowed);
    }

    @Test
    public void testMaximalFuenfBuecher() {
        Customer c = new Customer("Clara");
        for (int i = 0; i < 5; i++) {
            assertEquals("Ausleihe erfolgreich", captureBorrow(c, new Book("Buch " + i, "Autor")));
        }
        Book sechstes = new Book("Buch 6", "Autor");
        assertEquals("Ausleihe nicht möglich", captureBorrow(c, sechstes));
        assertEquals(5, c.numberBorrowed);
        assertFalse(sechstes.isBorrowed);
    }
}
*/

package inherit;

public class QuotePrinter extends Printer {

    // Nutzt super.print(...), um die bestehende Methode der Oberklasse wiederzuverwenden.
    @Override
    void print(String text) {
        super.print("Zitat: ");
        super.print(text);
    }
}

package overlap;

public class Overlap {

    // Prüft, ob es eine Zahl gibt, die in beiden Arrays vorkommt.
    public static boolean overlap(int[] a, int[] b) {
        for (int x : a) {
            for (int y : b) {
                if (x == y) {
                    return true; // erstes gemeinsames Element gefunden -> sofort abbrechen
                }
            }
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(overlap(new int[]{1, 2, 18}, new int[]{3, 7, 2})); // sollte true ergeben
        System.out.println(overlap(new int[]{1, 2, 18}, new int[]{3, 7}));    // sollte false ergeben
    }
}

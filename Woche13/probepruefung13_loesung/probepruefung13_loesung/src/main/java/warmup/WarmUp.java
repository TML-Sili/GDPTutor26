package warmup;

public class WarmUp {

    // Entfernt alle Vorkommen von ch aus text.
    public static String replace(String text, char ch) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c != ch) {
                sb.append(c);
            }
        }
        return sb.toString();
        // Alternative mit der Standardbibliothek:
        // return text.replace(String.valueOf(ch), "");
    }

    public static void main(String[] args) {
        System.out.println(replace("adam", 'a'));        // sollte "dm" ergeben
        System.out.println(replace("mississippi", 's')); // sollte "miiippi" ergeben
        System.out.println(replace("mississippi", 'a')); // sollte "mississippi" ergeben
    }
}

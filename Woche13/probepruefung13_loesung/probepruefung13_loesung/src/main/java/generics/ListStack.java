package generics;

public interface ListStack<T extends Comparable<T>> {

    // Die Anzahl in Liste 1 gespeicherten Elemente
    public int size1();

    // Die Anzahl in Liste 2 gespeicherten Elemente
    public int size2();

    // fügt ein neues Element am Ende von Liste 1 ein
    public void append1(T element);

    // fügt ein neues Element am Ende von Liste 2 ein
    public void append2(T element);

    // vergleicht die letzten Elemente von Liste 1 und 2, gibt das grössere der zwei zurück,
    // und löscht das zurückgegebene Element aus der Liste.
    // Sind beide Elemente gleich gross, wird das Element aus Liste 2 zurückgegeben und gelöscht.
    // Wenn eine oder beide Listen leer sind, wird null zurückgegeben.
    public T pop();
}

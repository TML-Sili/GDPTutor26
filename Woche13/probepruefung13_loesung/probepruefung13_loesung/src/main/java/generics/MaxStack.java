package generics;

import java.util.ArrayList;

public class MaxStack<T extends Comparable<T>> implements ListStack<T> {

    private final ArrayList<T> list1 = new ArrayList<>();
    private final ArrayList<T> list2 = new ArrayList<>();

    @Override
    public int size1() {
        return list1.size();
    }

    @Override
    public int size2() {
        return list2.size();
    }

    @Override
    public void append1(T element) {
        list1.add(element);
    }

    @Override
    public void append2(T element) {
        list2.add(element);
    }

    @Override
    public T pop() {
        if (list1.isEmpty() || list2.isEmpty()) {
            return null;
        }
        T last1 = list1.get(list1.size() - 1);
        T last2 = list2.get(list2.size() - 1);

        // Nur wenn last1 echt grösser als last2 ist, aus Liste 1 entfernen;
        // bei Gleichheit (compareTo == 0) oder last2 > last1 aus Liste 2 entfernen.
        if (last1.compareTo(last2) > 0) {
            return list1.remove(list1.size() - 1);
        } else {
            return list2.remove(list2.size() - 1);
        }
    }
}

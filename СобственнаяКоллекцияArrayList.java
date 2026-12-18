import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

public class СобственнаяКоллекцияArrayList<E> extends AbstractList<E> implements RandomAccess {
    private Object[] elements;
    private int size;

    public СобственнаяКоллекцияArrayList() {
        this(10);
    }

    public СобственнаяКоллекцияArrayList(int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException();
        }
        elements = new Object[capacity];
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    @SuppressWarnings("unchecked")
    public E get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException();
        }
        return (E) elements[index];
    }

    @Override
    public E set(int index, E element) {
        E previous = get(index);
        elements[index] = element;
        return previous;
    }

    @Override
    public void add(int index, E element) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException();
        }
        if (size == elements.length) {
            int capacity = Math.max(size + 1, elements.length * 2);
            elements = Arrays.copyOf(elements, capacity);
        }

        System.arraycopy(elements, index, elements, index + 1, size - index);
        elements[index] = element;
        size++;
        modCount++;
    }

    @Override
    public E remove(int index) {
        E previous = get(index);
        System.arraycopy(elements, index + 1, elements, index, size - index - 1);
        size--;
        elements[size] = null;
        modCount++;
        return previous;
    }

    @Override
    public void clear() {
        Arrays.fill(elements, 0, size, null);
        size = 0;
        modCount++;
    }

    public static void main(String[] args) {
        СобственнаяКоллекцияArrayList<String> cities = new СобственнаяКоллекцияArrayList<>(2);
        cities.add("Москва");
        cities.add("Казань");
        cities.add(1, "Тула");
        cities.addAll(Arrays.asList("Омск", "Томск"));

        System.out.println(cities);
        System.out.println(cities.get(1));
        System.out.println(cities.contains("Казань"));

        cities.set(1, "Пермь");
        cities.remove("Омск");
        cities.remove(0);
        cities.sort(String::compareTo);

        System.out.println(Arrays.toString(cities.toArray()));
        cities.clear();
        System.out.println(cities.isEmpty());
    }
}

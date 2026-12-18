import java.util.LinkedList;

public class ТестированиеLinkedList {
    public static void main(String[] args) {
        LinkedList<String> cities = new LinkedList<>();
        cities.add("Казань");
        cities.addFirst("Москва");
        cities.addLast("Омск");
        cities.add(1, "Тула");

        System.out.println(cities);
        System.out.println(cities.size());
        System.out.println(cities.getFirst());
        System.out.println(cities.getLast());
        System.out.println(cities.get(1));

        cities.set(1, "Пермь");
        System.out.println(cities.contains("Пермь"));
        System.out.println(cities.removeFirst());
        System.out.println(cities.removeLast());
        cities.remove("Казань");

        System.out.println(cities);
        cities.clear();
        System.out.println(cities.isEmpty());
    }
}

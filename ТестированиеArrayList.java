import java.util.ArrayList;
import java.util.Arrays;

public class ТестированиеArrayList {
    public static void main(String[] args) {
        ArrayList<String> cities = new ArrayList<>();
        cities.add("Москва");
        cities.add("Казань");
        cities.add(1, "Тула");
        cities.addAll(Arrays.asList("Омск", "Томск"));

        System.out.println(cities);
        System.out.println(cities.size());
        System.out.println(cities.get(1));
        System.out.println(cities.contains("Казань"));
        System.out.println(cities.indexOf("Омск"));

        cities.set(1, "Пермь");
        cities.remove("Омск");
        cities.remove(0);
        cities.sort(String::compareTo);

        System.out.println(Arrays.toString(cities.toArray()));
        System.out.println(cities.subList(0, 2));

        cities.clear();
        System.out.println(cities.isEmpty());
    }
}

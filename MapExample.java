import java.util.Map;
import java.util.HashMap;

public class MapExample {
    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();

        map.put("Apple",1);
        map.put("Banana",2);
        map.put("Cherry",3);

        System.out.println("Vakue for key 'Apple':" +map.get("Apple"));

        map.remove("Banana");
        System.out.println("Map after removing 'Banana':" +map);

        System.out.println("Map contains key 'Cherry': " +map.containsKey("Cherry"));

        System.out.println("Map contains value 2: "+map.containsValue(2));

        System.out.println("Map entries: ");
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " = " + entry.getValue());


    }
    System.out.println("Size of he map: "+map.size());
    
}
}

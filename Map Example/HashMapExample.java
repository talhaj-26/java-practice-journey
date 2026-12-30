import java.util.HashMap;
import java.util.Map;

public class HashMapExample {

    public static void hashMapExample() {

        System.out.println("\n====== HashMap Example =======");

        Map<Integer, String> map = new HashMap<>();

        map.put(101, "A");
        map.put(102, "B");
        map.put(103, "C");
        map.put(104, "D");
        map.put(105, "E");

        // duplicate key
        map.put(101, "F");

        // Null key
        map.put(null, "Null Key Updated");

        // Duplicate Null key
        map.put(null, "Duplicate Null Key Updated");

        // Null value
        map.put(106, null);

        // Duplicate Null value
        map.put(107, null);

        System.out.println(map);

        // get value
        System.out.println("\n====== Get Value =======");
        System.out.println("Value for 101 is " + map.get(101));
        System.out.println("Value for 106 is " + map.get(106));
        System.out.println("Value for 107 is " + map.get(107));

        // get key
        System.out.println("\n====== Get Key =======");
        System.out.println("Key for A is " + map.keySet().toArray()[0]);
        System.out.println("Key for Null Key Updated is " + map.keySet().toArray()[1]);
        System.out.println("Key for Duplicate Null Key Updated is " + map.keySet().toArray()[2]);

        // getorDefault()
        System.out.println("\n====== Get or Default =======");
        System.out.println("Value for 108 is " + map.getOrDefault(108, "Default Value"));

        // containsKey()
        System.out.println("\n====== Contains Key =======");
        System.out.println("Contains 101 key " + map.containsKey(101));
        System.out.println("Contains 108 key " + map.containsKey(108));

        // containsValue()
        System.out.println("\n====== Contains Value =======");
        System.out.println("Contains A value " + map.containsValue("A"));
        System.out.println("Contains Default Value value " + map.containsValue("Default Value"));

        // putIfAbsent()
        System.out.println("\n====== Put If Absent =======");
        map.putIfAbsent(108, "New Value");
        System.out.println("Value for 108 is " + map.get(108));

        // replace()
        System.out.println("\n====== Replace =======");
        map.replace(101, "New Value");
        System.out.println("Value for 101 is " + map.get(101));

        // replaceAll()
        System.out.println("\n====== Replace All =======");
        map.replaceAll((key, value) -> value + " Updated");
        System.out.println("Value for 101 is " + map.get(101));

        // size()
        System.out.println("\n====== Size =======");
        System.out.println("Size of map is " + map.size());

        // remove()
        System.out.println("\n====== Remove =======");
        map.remove(101);
        System.out.println("Value for 101 is " + map.get(101));

        // clear()
        System.out.println("\n====== Clear =======");
        map.clear();
        System.out.println("Size of map is " + map.size());

        // isEmpty()
        System.out.println("\n====== Is Empty =======");
        System.out.println("Is map empty " + map.isEmpty());

        // values()
        System.out.println("\n====== Values =======");
        for (String value : map.values()) {
            System.out.println("Value: " + value);
        }

        // keySet()
        System.out.println("\n====== Key Set =======");
        for (Integer key : map.keySet()) {
            System.out.println("Key: " + key + ", Value: " + map.get(key));
        }

        // entrySet()
        System.out.println("\n====== Entry Set =======");
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
        }
    }
}

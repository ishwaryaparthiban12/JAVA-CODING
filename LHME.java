import java.util.LinkedHashMap;
import java.util.Map;

public class LHME {
    public static void main(String[] args) {
        // LinkedHashMap<Integer, String> map = new LinkedHashMap<>();
        // // 1.put()->add the keys and values to the map
        // map.put(303, "Villupuram");
        // map.put(301, "Cuddalore");
        // map.put(302, "ooty");
        // System.out.println(map);

        // 2.keys must be unique but values can be duplicate
        // map.put(303,"Kumbakonam");
        // System.out.println(map);

        // 3.get(key)->return the value by using key
        // System.out.println(map.get(302));

        // 4.containsKey()&containsValue()->returns True or false
        // System.out.println("containsKey:"+map.containsKey(301));
        // System.out.println("containsValue:"+map.containsValue("ooty"));

        // 5.remove(key)->remove the vakue by using key
        // System.out.println("Remove by using key:"+map.remove(303));

        // 6.size()->check size of the map
        // System.out.println("Size of the map:"+map.size());

        // 7.clear()&isEmpty()->clear the map&check map is empty or not return true or false
        // map.clear();
        // System.out.println(map);
        // System.out.println("map is empty:"+map.isEmpty());
        // System.out.println(map);

        // 8.keySet()&values()->return key & values respectively
        // System.out.println("key only :"+map.keySet());
        // System.out.println("value only:"+map.values());

        // 9.for each
        // map.forEach((k,v)->System.out.println(k+":"+v));

        // 10.entrySet()->Returns key-value pairs.(using getKey()&getvalue())
        // for (Map.Entry<Integer, String> entry : map.entrySet()) {
        //     System.out.println(entry.getKey() + " = " + entry.getValue());
        // }

        // 11.getOrDefault( key, V defaultValue)->Returns default if key not found.
        // System.out.println(map.getOrDefault(328, "Not Found"));
        // System.out.println(map.getOrDefault(303,"Not Found"));

        // 12.replaceAll()->replace values to uppercase
        // map.replaceAll((k, v) -> v.toUpperCase());
        // System.out.println(map);

        // 13.removeEldestEntry->Used to remove oldest entry automatically (LRU behavior->least recently used)
        LinkedHashMap<Integer, String> Map =new LinkedHashMap<Integer, String>(3, 0.75f, true) {
            protected boolean removeEldestEntry(Map.Entry<Integer, String> eldest) {
                return size() > 3;
            }
        };
        Map.put(1, "A");
        Map.put(2, "B");
        Map.put(3, "C");
        Map.put(4, "D");  
        System.out.println(Map);


    }
}


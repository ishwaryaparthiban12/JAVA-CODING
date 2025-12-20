import java.util.TreeMap;
public class TME {
    public static void main(String[] args) {
        // TreeMap<String,String>map=new TreeMap<>();
        // // 1.put()->add the elements to the map
        // map.put("Tamilnadu","Chennai");
        // map.put("Kerala","Thiruvananthapuram");
        // map.put("Karnataka","Bangalore");
        // System.out.println(map);

        // 2.get()->get the value by using key
        // System.out.println(map.get("Kerala"));

        // 3.containsKey()->check the key present or not ->returns True or False
        // System.out.println(map.containsKey("Karnataka"));

        // 4.remove()->remove the value by using key in the map
        // System.out.println(map.remove("Tamilnadu"));
        // System.out.println(map);

        // 5.clear()&isEmpty()
        // map.clear();
        // System.out.println(map);
        // System.out.println(map.isEmpty());

        // 6.size()
        // System.out.println(map.size());

        // 7.pollFirstEntry()&PollLastEntry->delete first&last entry
        // System.out.println(map.pollFirstEntry());
        // System.out.println(map.pollLastEntry());
        // System.out.println(map);

        // 8.firstKey()&lastKey()->returns first &last key in the map
        // System.out.println(map.firstKey());
        // System.out.println(map.lastKey());

        // 9.descendingMap()
        // System.out.println(map.descendingMap());

        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(10, "Java");
        map.put(20, "Python");
        map.put(30, "C");
        map.put(40, "C++");
        System.out.println("Map:"+map);
        // 11.ceilingEntry(K key)->Returns entry with smallest key ≥ given key.
        // System.out.println(map.ceilingEntry(25));

        // 12. ceilingKey(K key)-> Returns key only.
        // System.out.println(map.ceilingKey(35));

        // 13. clone()->creates a copy.
        // TreeMap<Integer,String> copy = (TreeMap<Integer,String>) map.clone();
        // System.out.println(copy);

        // 14. comparator()->Returns comparator used for sorting.(natural ordering -null)
        // System.out.println(map.comparator());

        // 15. descendingKeySet()->Keys in reverse order.
        // System.out.println(map.descendingKeySet());

        // 16. entrySet()-> Returns all entries.
        // System.out.println(map.entrySet());

        // 17. firstEntry()-> First (lowest) entry.
        // System.out.println(map.firstEntry());

        // 18.firstKey()->First key only.
        // System.out.println(map.firstKey());

        // 19.floorEntry(K key)->Greatest key<= given key.
        // System.out.println(map.floorEntry(25));

        // 20. floorKey(K key)->Greastes key in the map<=given key
        // System.out.println(map.floorKey(25));

        //  21. forEach()
        // map.forEach((k,v)->System.out.println(k+"="+v));

        // 22.get(Object key)
        // System.out.println(map.get(20));

        // 23. headMap(K toKey)-> return Keys < given Key.
        // System.out.println(map.headMap(30));

        // 24.headMap(K toKey, boolean inclusive)
        // System.out.println(map.headMap(30, true));

        // 25.higherEntry(K key)->Smallest key > given key.
        // System.out.println("HigherEntry key:"+map.higherEntry(20));

        // 26. higherKey(K key)->higher key compared to given key
        // System.out.println("HigherKey :"+map.higherKey(20));

        // 27. keySet()->returns full map
        // System.out.println("KeySet:"+map.keySet());

        // 28. lastEntry()->returns last key
        // System.out.println("last entry :"+map.lastEntry());

        // 29. lowerEntry(K key)->return lowerentry than given key
        // System.out.println("lowerEntry compared to given key:"+map.lowerEntry(30));

        // 30. lowerKey(K key)->return lower key than given key
        // System.out.println("lowerKey compared to given key:"+map.lowerKey(30));

        // 31.putAll(Map m)->add two map
        // TreeMap<Integer,String> map1 = new TreeMap<>();
        // map1.put(50,"Java Script");
        // map1.put(60,"Spring Boot");
        // System.out.println("Map1:"+map1);
        // map.putAll(map1);
        // System.out.println(map);

        // 32. replace(K key, V value)->replace value by using key
        // map.replace(10,"React Js");
        // System.out.println("Replace value:"+map); 

        // 33. replace(K key, V old, V new)->by using key replace old value to new value
        // map.replace(30,"C","Node Js");
        // System.out.println("Replace new value:"+map);

        // 34. replaceAll()->replace the value to uppercase
        // map.replaceAll((k,v)->v.toUpperCase());
        // System.out.println("ReplaceAll:"+map);

        // 35.subMap(fromKey, toKey)->returns value between key
        // System.out.println("Value between given key:"+map.subMap(10,30)); 

        // 36.tailMap(K fromKey)->returns value start from given key
        // System.out.println("value start from given key:"+map.tailMap(20)); 

        // 37.values()->returns values only
        // System.out.println("values:"+map.values());

        // 38.equals()->compare two map
        // TreeMap<Integer, String> map1 = new TreeMap<>();
        // map1.put(10, "Java");
        // map1.put(20, "Python");
        // System.out.println("Map1:"+map);
        // System.out.println("map=map1:"+map.equals(map1));

        // 39.toString()
        // System.out.println(map.toString());

        // 40.compute()->concatenate two value
        map.compute(10,(k,v)->v+" Updated");
        System.out.println("compute:"+map);

        // 41.computeIfAbsent()->if key not present -print the given value at given key
        map.computeIfAbsent(60,k->"oracle");
        System.out.println("computeIfAbsent:"+map);

        // 42.computeIfPresent()->even if key present -concatenate the values
        map.computeIfPresent(40,(k,v)->v+" Language");
        System.out.println("computeIfPresent:"+map);
        
        // 43.getOrDefault()->if key present return given key value-key not present returns not found
        System.out.println("getOrDefault:"+map.getOrDefault(99,"Not Found"));

        // 44.merge()
        map.merge(10,"!",(oldV,newV)->oldV+newV);
        System.out.println("merge:"+map);

        // 45.putIfAbsent()->add value not in the key
        map.putIfAbsent(70,"BackEnd");
        System.out.println("putIfAbsent:"+map);


        


        
    }
    
}

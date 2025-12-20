import java.util.HashMap;

public class HME{
    public static void main(String[] args) {
        // HashMap<Integer,String>map=new HashMap<>();
        // // 1.put()->add the keys and values to the map.
        // map.put(1,"Aeroplane");
        // map.put(2,"Car");
        // map.put(3,"Bus");
        // map.put(4,"Bicycle");
        // System.out.println("List of Toys:"+map);
    
        // 2.get(int key)->get the value at key number
        // System.out.println("4 th toy :"+map.get(4));

        // 3.Allow one null key&multiple null values
        // map.put(null,"null key");
        // map.put(null,"null key");
        // map.put(6,null);
        // map.put(5,null);
        // System.out.println(map);

        // 4.remove()->delete the value by using  key 
        // System.out.println(map.remove(2));
        // System.out.println(map);

        // 5.containsKey()->check key is present or not->returns True or False Respectively.
        // 6.containsValue()->check value is present or not->return True or False Respectively.
        // System.out.println("key is present at 1:"+map.containsKey(1));
        // System.out.println("Bus is present at value :"+map.containsValue("Bus"));
         
        // 7.size()->check size of the map
        // System.out.println("Size of the map:"+map.size());

        // 8.clear()->delte the full map&isEmpty()->check map empty or not ->returns True or False
        // map.clear();
        // System.out.println("clear the map:"+map);
        // System.out.println("Map is Empty or Not:"+map.isEmpty());

        // 9.keySet()->returns full key set
        // 10.values()->returns full value set
        // 11.entrySet()->returns entire map
        // System.out.println("Key set only:"+map.keySet());
        // System.out.println("Value set only:"+map.values());
        // System.out.println("Entire set:"+map.entrySet());

        // 12.replace()->replace the value by using key
        // map.replace(2,"Musical Toys");
        // System.out.println("Revised list:"+map);

        // 13. clone()->Creates a copy of the HashMap
        // HashMap<Integer, String> map1 = new HashMap<>();        
        // map1.put(1, "Apple");
        // map1.put(2,"Mango");
        // map1.put(3,"Papaya");
        // System.out.println("original map1:"+map1);
        // HashMap<Integer, String> map2 = (HashMap<Integer, String>) map1.clone();
        // System.out.println("copy of Map1:"+map2);
        
        // 14.compute()->Updates value using key and old value(add or sub or mul or div the old  value ,new value)
        // HashMap<Integer, Integer> map = new HashMap<>();
        // map.put(1, 10);
        // map.put(2,60);
        // System.out.println(map);
        // map.compute(1, (k, v) -> v /5);
        // System.out.println(map); 

        // 15. computeIfPresent()->Updates value only if key exists.
        // HashMap<Integer, Integer> map = new HashMap<>();
        // map.put(1, 100);
        // map.computeIfPresent(1, (k, v) -> v + 50);
        // System.out.println(map);

        // // 16.computeIfAbsent()->Adds value only if key is absent.
        // HashMap<Integer, String> map1 = new HashMap<>();
        // map1.computeIfAbsent(1, k -> "Java");
        // System.out.println(map1);

        // 17.forEach()->Iterates through map.
        // HashMap<Integer, String> map = new HashMap<>();
        // map.put(1, "India");
        // map.put(2, "Dubai");
        // map.forEach((k, v) -> System.out.println(k + " : " + v));

        // 18.getOrDefault()->Returns default value if key not found.if key found returns value
        // HashMap<Integer, String> map = new HashMap<>();
        // map.put(1, "Java");
        // map.put(2,"Python");
        // map.put(3,"C/C++");
        // System.out.println(map.getOrDefault(3, "Not Found"));

        // 19.merge()->Merges new value with old value.
        // HashMap<Integer, String> map = new HashMap<>();
        // map.put(1, "Welcome to");
        // map.merge(1, " Disney world", (oldVal, newVal) -> oldVal + newVal);
        // System.out.println(map);

        // 20.putAll()->Copies all entries from the  map.
        // HashMap<Integer, String> map1 = new HashMap<>();
        // map1.put(1, "Apple");
        // map1.put(2,"Mango");
        // System.out.println("original value:"+map1);
        
        // HashMap<Integer, String> map2 = new HashMap<>();
        // map2.putAll(map1);
        // System.out.println("copied value:"+map2);

        // 21.putIfAbsent()->Adds key only if absent.
        // HashMap<Integer, String> map = new HashMap<>();
        // map.put(1, "Java");        
        // map.putIfAbsent(1, "Python");
        // map.putIfAbsent(2,"c++");
        // System.out.println(map);

        // 22.replace()->Replaces value for a key.
        // HashMap<Integer, String> map = new HashMap<>();
        // map.put(1, "Java");
        // map.replace(1, "Python");
        // System.out.println(map);

        // 23.replaceAll()->Replaces all values by add/sub/mul/div
        // HashMap<Integer, Integer> map = new HashMap<>();
        // map.put(1, 10);
        // map.put(2, 20);
        // map.replaceAll((k, v) -> v * 2);
        // System.out.println("value multiplied bye 2:"+map);

        // 24.values()->Returns all values.
        // HashMap<Integer, String> map = new HashMap<>();
        // map.put(1, "Kidrich");
        // map.put(2, "Ferium Xt");
        // System.out.println(map.values());

        // 25.equals()->Checks map equals->return true /false
        // HashMap<Integer, String> map1 = new HashMap<>();
        // map1.put(1, "Java");
        // HashMap<Integer, String> map2 = new HashMap<>();
        // map2.put(1, "python");
        // System.out.println(map1.equals(map2));


        // 26.hashCode()->Returns hash code.
        // HashMap<Integer, String> map = new HashMap<>();
        // map.put(1, "Java");
        // System.out.println(map.hashCode());

        // 27.toString()->Returns string representation.
        // HashMap<Integer, String> map = new HashMap<>();
        // map.put(1, "Java");
        // System.out.println(map.toString());

        // 28. getClass()->Returns runtime class.
        HashMap<Integer, String> map = new HashMap<>();
        System.out.println(map.getClass());





        



    }
}
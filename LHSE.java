import java.util.LinkedHashSet;
public class LHSE{
    public static void main(String[] args) {
        LinkedHashSet<String>set=new LinkedHashSet<>();
        // 1.add()
        // set.add("Chennai");
        // set.add("Madurai");
        // set.add("Mayiladuthurai");
        // set.add("Trichy");
        // System.out.println("List of places:"+set);
        // ------------------------------------------------------------------------
        // 2.contains()->check present or not ->returns true/false
        // System.out.println(set.contains("Chennai"));
        // ------------------------------------------------------------------------
        // 3.  size()&isEmpty()->check size&list empty->returns true /false
        // System.out.println("Size: " + set.size()); 
        // System.out.println("Is Empty: " + set.isEmpty());
        // -------------------------------------------------------------------------
        // 4.iterator()->Iterates in insertion order
        // System.out.println("Iterating using iterator():");
        // Iterator<String> itr = set.iterator();
        // while (itr.hasNext()) {
        //     System.out.println(itr.next());
        // }
        // -----------------------------------------------------------------------------
        // 5.remove()->remove specific element
        // set.remove("Trichy");
        // System.out.println("After remove('Trichy'): " + set);
        // ------------------------------------------------------------------------------
        // 6.clear()->clear all
        // set.clear();
        // System.out.println("After clear(): " + set);
        // System.out.println("Is Empty after clear(): " + set.isEmpty());
        // -------------------------------------------------------------------------------
        //7.First LinkedHashSet
        // LinkedHashSet<String> set1 = new LinkedHashSet<>();
        // set1.add("JAMMU");
        // set1.add("LADAKH");
        // set1.add("PUNJAB");
        // System.out.println(set1);

        // // Second LinkedHashSet
        // LinkedHashSet<String> set2 = new LinkedHashSet<>();
        // set2.add("JAMMU");
        // set2.add("LADAKH");
        // set2.add("PUNJAB");
        // System.out.println(set2);

        // // equals()
        // System.out.println("set1 equals set2: " + set1.equals(set2));
        // // ------------------------------------------------------------------------------------------

        // //8. hashCode()->if two set equal has code must be same.
        // System.out.println("set1 hashCode: " + set1.hashCode());
        // System.out.println("set2 hashCode: " + set2.hashCode());
        // ----------------------------------------------------------------------------------------
        // 9. addAll()->add two list
        // LinkedHashSet<String> set1 = new LinkedHashSet<>();
        // set1.add("APPLE");
        // set1.add("BANANA");
        // set1.add("CUCUMBER");

        // // Another LinkedHashSet
        // LinkedHashSet<String> set2 = new LinkedHashSet<>();
        // set2.add("CARROT");
        // set2.add("DRAGONFRUIT");
        // set2.add("CHICKO");

        // // addAll()
        // System.out.println("Before addAll: " + set1);
        // set1.addAll(set2);
        // System.out.println("After addAll: " + set1);
        // // --------------------------------------------------------------------------------------------------------------------

        // //10. containsAll()->Checks whether the set contains every element of another collection.
        // LinkedHashSet<String> Set = new LinkedHashSet<>();
        // Set.add("BANANA");
        // Set.add("CUCUMBER");

        // System.out.println("set1 containsAll checkSet: " + set1.containsAll(Set));
        // // --------------------------------------------------------------------------------------------

        // //11. toArray() - Object[]
        // Object[] arr1 = set1.toArray();
        // System.out.println("toArray() Object[]: " + Arrays.toString(arr1));
        // // -----------------------------------------------------------------------------------------

        // //12. toArray(T[]) - String[]
        // String[] arr2 = set1.toArray(new String[0]);
        // System.out.println("toArray(new String[0]): " + Arrays.toString(arr2));
        // // ------------------------------------------------------------------------------------------

        // //13. toString()
        // System.out.println("toString(): " + set1.toString());
        // ------------------------------------------------------------------------------------------------
        // 14.getClass()->runtime class of an object
        // set.add("A");
        // set.add("B");
        // System.out.println("Class: " + set.getClass().getName());
        // ----------------------------------------------------------------------------------------------------
        // 15.enhanced loop
        // for(String i :set){
        //     System.out.println(i);
        // }
        // ------------------------------------------------------------------------------------------------------
        // 16.null values ->only one value  allowed
        set.add(null);
        set.add(null);
        System.out.println(set);
    


    }
}
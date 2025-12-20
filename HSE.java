import java.util.HashSet;
public class HSE {
    public static void main(String[]args){
        // HashSet<Integer>set=new HashSet<>();
        // // // 1.add()
        // set.add(25);
        // set.add(50);
        // // set.add(75);
        // set.add(100);
        // System.out.println(set);
        // -----------------------------------------------------
        // 2. duplicate values one time
        // set.add(75);
        // set.add(75);
        // System.out.println(set);
        // ------------------------------------------------------- 
        // 3.add(null)->allow one null value only
        // System.out.println(set.add(null)); 
        // System.out.println(set.add(null)); 
        // --------------------------------------------------------------
        // 4.remove()->value deleted->print true
        // System.out.println(set.remove(100));
        // System.out.println(set.remove(75));
        // System.out.println(set); 
        // ---------------------------------------------------------------
        // 5.contains()->yes->print true/no->print false
        // System.out.println(set.contains(25));
        // System.out.println(set.contains(200));
        // System.out.println(set); 
        // ----------------------------------------------------------------
        // 6.size()->print size of set
        // System.out.println(set.size()); 
        // -----------------------------------------------------------------
        // 7.clear()->delete all values&isEmpty()->yes-print true/no->print false
        // set.clear();
        // System.out.println("Deleted set:"+set.isEmpty());
        // --------------------------------------------------------------------------------
        // 8.addAll()
        // HashSet<Integer>set=new HashSet<>();
        // set.add(25);
        // set.add(50);
        // set.add(75);
        // set.add(100);
        // System.out.println("set:"+set);

        // HashSet<Integer>set1=new HashSet<>();
        // set1.add(25);
        // set1.add(50);
        // set1.add(75);
        // set1.add(100);
        // System.out.println("set1:"+set1);
        // set.addAll(set1);
        // System.out.println("Added set:"+ set);
        // -----------------------------------------------------------------------------
        // 10.for each loop
        // for(Integer i:set){
        //     System.out.println(i);
        // }
        // -----------------------------------------------------------------------------------
        // 11.String
        HashSet<String>set=new HashSet<>();
        set.add("Java");
        set.add("python");
        set.add("JavaScript");
        System.out.println(set);


    }
     
}   

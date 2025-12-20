import java.util.LinkedList;
public class LLE{
    public static void main(String[] args) {
        // LinkedList<String>list=new LinkedList<>();
        // // 1.add()
        // list.add("KitKat");
        // list.add("DiaryMilk");
        // list.add("Munch");
        // System.out.println("list of chocolates:"+list);
        // ----------------------------------------------------------------------
        // 2.add(Index,value)
        // list.add(2,"MilkyBar");
        // System.out.println("Ater adding the chocolate:"+list);
        // ----------------------------------------------------------------------
        // 3.addFirst()->add value at first&addLast()->add value at last
        // list.addFirst("lollipop");
        // list.addLast("FiveStar");
        // System.out.println("After adding First and last:"+list); 
        // ------------------------------------------------------------------------
        // 4.addAll()->add the two list 
        // LinkedList<String>list1=new LinkedList<>();
        // list1.add("KitKat");
        // list1.add("DiaryMilk"); 
        // list1.add("Munch");
        // System.out.println("chocolate list1:"+list1); 
        // LinkedList<String>list2=new LinkedList<>();
        // list2.add("lollipop");
        // list2.add("lindtle");
        // list2.add("MilkyBar");
        // System.out.println("chocolate list2:"+list2); 
        // list1.addAll(list2);
        // System.out.println("combine of two list:"+list1); 
        // --------------------------------------------------------------------------------
        // 5.addAll()->add the two list at specific index
        // LinkedList<String>list1=new LinkedList<>();
        // list1.add("KitKat");
        // list1.add("DiaryMilk"); 
        // list1.add("Munch");
        // System.out.println("chocolate list1:"+list1); 
        // LinkedList<String>list2=new LinkedList<>();
        // list2.add("lollipop");
        // list2.add("lindtle");
        // list2.add("MilkyBar");
        // System.out.println("chocolate list2:"+list2); 
        // list1.addAll(0,list2);
        // System.out.println("combine of two list at specific index:"+list1); 
        // ------------------------------------------------------------------------------------
        // 6.get()->get the value of specific index
        // LinkedList<String>list=new LinkedList<>(); 
        // list.add("Ferium xt");
        // list.add("Kidrich");
        // list.add("calcimax");
        // System.out.println("list of Medicines:"+list);
        // list.get(2);
        // list.get(5);       
        // System.out.println("Get the  value from a list:"+list.get(2));
        // System.out.println("Get the value from a list:"+list.get(5));
        // --------------------------------------------------------------------------------------
        // 7.getFirst()->het the first value&getLast()->get the last value
        // LinkedList<String>list=new LinkedList<>(); 
        // list.add("Ferium xt");
        // list.add("Kidrich");
        // list.add("Ferium xt");
        // list.add("calcimax");
        // System.out.println("list of Medicines:"+list);
        // System.out.println("First Medicine:"+list.getFirst());
        // System.out.println("last Medicine:"+list.getLast());
        // ---------------------------------------------------------------------------------------
        // 8.set()->update the value at given index
        // list.set(4,"Crocin");
        // System.out.println("New Medicine list:"+list);
        // ---------------------------------------------------------------------------------------
        // 9.remove()->remove the value 
        // list.remove(0);
        // System.out.println("Removed medicine list:"+list);
        // -----------------------------------------------------------------------------------------
        // 10.removeFirst()&removeLast()->remove the first and last value
        // System.out.println(list.removeFirst());
        // System.out.println(list.removeLast());
        // System.out.println(list);
        // -------------------------------------------------------------------------------------------
        // 11.contains()->check data is present or not
        // System.out.println("Is kidrich is present:"+list.contains("Kidrich"));
        // -----------------------------------------------------------------------------------------
        // 12.size()->get the size of the list(size starts from 1)
        // System.out.println("size of the list:"+list.size());
        // ------------------------------------------------------------------------------------------
        // 13.clear()->clear the entire list
        // list.clear();
        // System.out.println("After clearing the list:"+list);
        // -------------------------------------------------------------------------------------------
        // 14.isEmpty()->check the list is empty or not
        // System.out.println("Medicine list is empty or nor:"+list.isEmpty());
        // ------------------------------------------------------------------------------------------
        // 15.Enhanced loop
        // for(String medicine:list){
        //     System.out.println("medicine list:"+medicine);
        // }
        // ---------------------------------------------------------------------------------------------
        // 16.indexOf(value)&LastIndexOf(value)->get the first and last ocuurence index of the data(if the data is not present it will return -1)
        // System.out.println("First index of Ferium xt:"+list.indexOf("Ferium xt"));
        // System.out.println("last Index of Ferium xt:"+list.lastIndexOf("Ferium xt")); 
        // ------------------------------------------------------------------------------------------------------------------------------------------
        // 17.removeFirstOccurrence(),removeLastOccurrence(),toArray()
        LinkedList<String> list = new LinkedList<>();
        list.add("apple");
        list.add("banana");
        list.add("apple");
        list.add("cherry");
        list.add("apple");
        System.out.println("List of Fruits: " + list);

        // Remove first occurrence 
        list.removeFirstOccurrence("apple");
        System.out.println("After removeFirstOccurrence: " + list);

        // Remove last occurrence 
        list.removeLastOccurrence("apple");
        System.out.println("After removeLastOccurrence: " + list);

        // Convert to array
        Object[] arr = list.toArray();
        System.out.print("Array elements: ");
        for (Object obj : arr) {
            System.out.print(obj + " ");
        }
    } 
}

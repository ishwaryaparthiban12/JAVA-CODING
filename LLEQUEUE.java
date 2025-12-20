import java.util.LinkedList;
public class LLEQUEUE {
    public static void main(String[]args){
        LinkedList<Integer>list=new LinkedList<>();
        // // 1.offer()->add the elements
        // list.offer(100);
        // list.offer(200);
        // list.offer(300);
        // list.offer(400);
        // System.out.println(list); 
        // -----------------------------------------------------------
        // 2.peek()->get the first element
        // System.out.println("First element:"+list.peek()); 
        // -----------------------------------------------------------
        // 3.peekFirst()&peekLast()->get the first and last element respecctively
        // System.out.println("First element:"+list.peekFirst());
        // System.out.println("Last element:"+list.peekLast());  
        // ----------------------------------------------------------------------------------
        // 4.poll()->remove the first element
        // pollFirst()-->remove the first element&pollLast()->remove the last element
        // System.out.println("Removed element:"+list.poll());
        // System.out.println(list);
        // System.out.println(" Removing first element:"+list.pollFirst());
        // System.out.println(list);
        // System.out.println(" Removing last element:"+list.pollLast());
        // System.out.println(list);
        // -----------------------------------------------------------------------------------------------------
        // 5.allow duplicate values
        list.offer(100);
        list.offer(200);
        list.offer(300);
        list.offer(400);

        list.offer(100);
        list.offer(200);
        list.offer(300);
        list.offer(400);
        
        System.out.println(list); 
    }
    
}

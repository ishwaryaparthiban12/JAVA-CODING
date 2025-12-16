  public class Main{
      public static void main(String[] args) {
        // 1.StringBuffer
        // StringBuffer result=new StringBuffer("Hello Ishwarya");
        // System.out.println(result);
        // ---------------------------------------------------------------
        // 2.append()-> Add text to the existing StringBuffer at the end
        // StringBuffer app=new StringBuffer("Full");
        // app.append(" Stack");
        // System.out.println(app);
        // ----------------------------------------------------------------
        // 3.insert()->Add text at the position
        // StringBuffer inser =new StringBuffer("Full  Development");
        // inser.insert(5,"Stack");
        // System.out.println(inser);
        // -----------------------------------------------------------------
        // 4.replace()-> replace character between indexes
        // StringBuffer rep = new StringBuffer("Full Development");
        // System.out.println(rep);
        // rep.replace(5, 15, "Stack");
        // System.out.println(rep);
        // -----------------------------------------------------------------
        // 5.delete()->remove character between indexes
        // StringBuffer del=new StringBuffer("Development");
        // System.out.println(del);
        // // 4<7=4,5,6
        // del.delete(4,7);
        // System.out.println(del);
        // ------------------------------------------------------------------
        // 6.deleteCharAt()-> delete one character 
        // StringBuffer delcharAt=new StringBuffer("python");
        // System.out.println(delcharAt);
        // delcharAt.deleteCharAt(2);
        // System.out.println(delcharAt);
        // ------------------------------------------------------------------
        // 7.reverse() - reverse entire string
        // StringBuffer rev = new StringBuffer("Stack");
        // System.out.println(rev);
        // rev.reverse();
        // System.out.println(rev);
        // ------------------------------------------------------------------
        // 8. charAt() - get character at index
        // StringBuffer answer = new StringBuffer("Java");
        // System.out.println(answer.charAt(2));
        // --------------------------------------------------------------------
        // 9. setCharAt() - chage character at index (index=0)
        // StringBuffer set = new StringBuffer("mango");
        // System.out.println(set);
        // set.setCharAt(0, 'D');
        // System.out.println(set);
        // ---------------------------------------------------------------------
        // 10. length() -  length of string (length=1)
        // StringBuffer len = new StringBuffer("Development");
        // System.out.println(len.length());
        // ---------------------------------------------------------------------
        // 11.substring() - returns part of the string
        // StringBuffer answer = new StringBuffer("Python Programming");
        // System.out.println(answer.substring(7, 18));
        // ----------------------------------------------------------------------
        // 12. capacity()-> internal buffer size - default capacity -> 16   
        // StringBuffer cap=new StringBuffer("Hello pranitha prithvi");
        // System.out.println(cap.capacity());
        // ----------------------------------------------------------------------
        // 13.ensureCapacity() - increase buffer size    new capacity=(old capacity*2)+2
        // StringBuffer ens = new StringBuffer("Hello");
        // System.out.println("Initial:"+ ens);
        // System.out.println("Initial Length: " + ens.length());
        // System.out.println("Initial Capacity: " + ens.capacity()); 
        // // capacity = 16 (default) | length("Hello") = 21
        // // Ensure capacity of at least 30
        // ens.ensureCapacity(30);
        // System.out.println("After ensureCapacity(30):");
        // System.out.println("Capacity: " + ens.capacity()); 
        // // (21*2)+2 = 44
        // ens.append(" Java Programming Language");
        // System.out.println("After append:");
        // System.out.println("String: " + ens);
        // System.out.println("Length: " + ens.length());
        // System.out.println("Capacity: " + ens.capacity());
        // ens.ensureCapacity(10);
        // System.out.println("After ensureCapacity(10):");
        // System.out.println("Capacity: " + ens.capacity()); 
        // -------------------------------------------------------------------------
        // 14.ensureCapacity()
        //  StringBuffer ens = new StringBuffer("Hello");
        //  System.out.println(ens);
        //  System.out.println(ens.capacity()); 
        //  ens.ensureCapacity(30);
        // // (16+5) _>21*2+2=42+2=44
        //  System.out.println( ens.capacity()); 
        // ------------------------------------------------------------------------------
        // 15.generate 8 digit random password using string buffer
// import java.util.Random;
// public class Main{
//     public static void main(String[] args) {
//         int length = 8;
//         String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz+-/*!@#$%^&";
//         StringBuffer password = new StringBuffer();
//         Random rand = new Random();
//         for (int i = 0; i < length; i++) {
//             int index = rand.nextInt(characters.length());
//             password.append(characters.charAt(index));
//         }
//            System.out.println("Generated Password: " + password.toString());
    
//     }
    
//     ----------------------------------------------------------------------------------------------
// 16.some more examples using stringbuffer method
StringBuffer sb = new StringBuffer("Hello Travel");
System.out.println(sb);
// 1.toString() -> Converts StringBuffer to a String
String str = sb.toString();
System.out.println("toString(): " + str);
// 2.subSequence(start, end) -> Returns a CharSequence between indices
CharSequence subSeq = sb.subSequence(0, 5);
System.out.println("subSequence(0,5): " + subSeq);
// 3.substring(start, end) -> Returns a String between indices
String subStr = sb.substring(6, 12); 
System.out.println("substring(6,12): " + subStr);
// 4.setCharAt(index, ch) -> Replaces character at given index
sb.setCharAt(6, 't'); 
System.out.println("After setCharAt(6,'t'): " + sb);
// 5.lastIndexOf(str) -> Finds last occurrence of substring
int lastIndex = sb.lastIndexOf("o");
System.out.println(lastIndex);
// 6.lastIndexOf(str, fromIndex) -> Finds last occurrence searching backward from given index
int lastIndexFrom = sb.lastIndexOf("o", 5); 
System.out.println(lastIndexFrom);
// 7.insert(offset, str) -> Inserts text at given position
sb.insert(5, " Happy");
System.out.println("After insert: " + sb);
// 8.append(double/float) -> Adds numeric values at the end
sb.append(3.14d);
System.out.println("After append(3.14d): " + sb);
sb.append(2.71f);
System.out.println("After append(2.71f): " + sb);
// 9.trimToSize() -> reduces capacity to current length
sb.trimToSize();
System.out.println("After trimToSize(): " + sb.capacity());
  }
}
    

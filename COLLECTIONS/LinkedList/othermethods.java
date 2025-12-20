// 1. descendingIterator(). Method Type: Iterator.Iterator<E>-> Traverse elements from last to first

// import java.util.Iterator;
// import java.util.LinkedList;

// public class othermethods {
//     public static void main(String[] args) {
//         LinkedList<Integer> list = new LinkedList<>();

//         list.add(10);
//         list.add(20);
//         list.add(30);

//         Iterator<Integer> it = list.descendingIterator();

//         while (it.hasNext()) {
//             System.out.println(it.next());
//         }
//     }
// }
// -------------------------------------------------------------------------------------------------------------------------
//  2.listIterator(int index)-// Method Type: ListIterator// ListIterator<E>//  Traverse list starting from a given index (forward & backward)
// import java.util.LinkedList;
// import java.util.ListIterator;

// public class othermethods {
//     public static void main(String[] args) {
//         LinkedList<String> list = new LinkedList<>();

//         list.add("A");
//         list.add("B");
//         list.add("C");
//         list.add("D");

//         ListIterator<String> li = list.listIterator(2);

//         while (li.hasNext()) {
//             System.out.println(li.next());
//         }
//     }
// }
// ------------------------------------------------------------------------------------------------------------------------
// 3.push()-Method Type: Stack operation-/Insert element at front of the list- Same as addFirst()
// import java.util.LinkedList;

// public class othermethods {
//     public static void main(String[] args) {
//         LinkedList<Integer> list = new LinkedList<>();

//         list.push(10);
//         list.push(20);
//         list.push(30);

//         System.out.println(list);
//     }
// }
// -----------------------------------------------------------------------------------------------------------------------------
// 4.pop()/Method Type: Stack operation/ Remove and return first element Same as removeFirst()

// import java.util.LinkedList;

// public class othermethods {
//     public static void main(String[] args) {
//         LinkedList<Integer> list = new LinkedList<>();

//         list.push(10);
//         list.push(20);
//         list.push(30);

//         System.out.println(list.pop());
//         System.out.println(list);
//     }
// }
// ---------------------------------------------------------------------------------------------------


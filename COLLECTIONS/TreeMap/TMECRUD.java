import java.util.Scanner;
import java.util.TreeMap;

public class TMECRUD {
    public static void main(String[] args) {

        TreeMap<Integer, String> map = new TreeMap<>();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- TreeMap CRUD ---");
            System.out.println("1.Add  2.Display  3.Update  4.Delete  5.Exit");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Key: ");
                    int key = sc.nextInt();
                    System.out.print("Enter Value: ");
                    String value = sc.next();
                    map.put(key, value);
                    System.out.println("Added");
                    break;

                case 2:
                    System.out.println(map);
                    break;

                case 3:
                    System.out.print("Enter Key: ");
                    key = sc.nextInt();
                    if (map.containsKey(key)) {
                        System.out.print("Enter New Value: ");
                        value = sc.next();
                        map.put(key, value);
                        System.out.println("Updated");
                    } else {
                        System.out.println("Key not found");
                    }
                    break;

                case 4:
                    System.out.print("Enter Key: ");
                    key = sc.nextInt();
                    map.remove(key);
                    System.out.println("Deleted");
                    break;
            }
        } while (choice != 5);
    }
}

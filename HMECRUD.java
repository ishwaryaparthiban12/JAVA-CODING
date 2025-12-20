import java.util.HashMap;
import java.util.Scanner;

public class HMECRUD {
    public static void main(String[] args) {

        // STEP 1: Create HashMap & Scanner
        HashMap<Integer, String> map = new HashMap<>();
        Scanner sc = new Scanner(System.in);
        int choice;

        // STEP 2: Menu Loop
        do {
            System.out.println("\n--- HashMap CRUD ---");
            System.out.println("1.Add  2.Display  3.Update  4.Delete  5.Exit");
            choice = sc.nextInt();

            switch (choice) {

                // ADD
                case 1:
                    System.out.print("Enter Key: ");
                    int key = sc.nextInt();
                    System.out.print("Enter Value: ");
                    String value = sc.next();
                    map.put(key, value);
                    System.out.println("Added");
                    break;

                // DISPLAY
                case 2:
                    System.out.println(map);
                    break;

                // UPDATE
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

                // DELETE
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

import java.util.HashSet;
import java.util.Scanner;

public class HSECRUD {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HashSet<String> set = new HashSet<>();

        while (true) {

            System.out.println("\n--- HashSet CRUD Menu ---");
            System.out.println("1. Add");
            System.out.println("2. Display");
            System.out.println("3. Update");
            System.out.println("4. Delete");
            System.out.println("5. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter value to add: ");
                    String value = sc.nextLine();

                    if (set.add(value)) {
                        System.out.println("Added successfully");
                    } else {
                        System.out.println("Duplicate value not allowed");
                    }
                    break;

                case 2:
                    if (set.isEmpty()) {
                        System.out.println("HashSet is empty");
                    } else {
                        System.out.println("Elements:");
                        for (String s : set) {
                            System.out.println(s);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter value to update: ");
                    String oldValue = sc.nextLine();

                    if (set.contains(oldValue)) {
                        System.out.print("Enter new value: ");
                        String newValue = sc.nextLine();
                        set.remove(oldValue);
                        set.add(newValue);
                        System.out.println("Updated successfully");
                    } else {
                        System.out.println("Value not found");
                    }
                    break;

                case 4:
                    System.out.print("Enter value to delete: ");
                    String deleteValue = sc.nextLine();

                    if (set.remove(deleteValue)) {
                        System.out.println("Deleted successfully");
                    } else {
                        System.out.println("Value not found");
                    }
                    break;

                case 5:
                    System.out.println("Program exited");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
im
import java.util.Scanner;
import java.util.TreeSet;

public class TSECRUD {
    public static void main(String[] args) {

        // Step 1: Create TreeSet & Scanner
        TreeSet<String> set = new TreeSet<>();
        Scanner sc = new Scanner(System.in);
        int choice;
        String input = sc.nextLine().toUpperCase();


        // Step 2: Menu Loop
        do {
            System.out.println("\n--- TreeSet CRUD-NAME---");
            System.out.println("1. Add NAME");
            System.out.println("2. Display NAME");
            System.out.println("3. Update NAME");
            System.out.println("4. Delete NAME");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {

                // CREATE
                case 1:
                    System.out.print("Enter NAME to add: ");
                    String add = sc.nextLine();
                    set.add(add);
                    System.out.println("Added successfully!");
                    break;

                // READ
                case 2:
                    System.out.println("TreeSet NAME:");
                    System.out.println(set);
                    break;

                // UPDATE
                case 3:
                    System.out.print("Enter Name to update: ");
                    String oldVal = sc.nextLine();

                    if (set.contains(oldVal)) {
                        set.remove(oldVal);
                        System.out.print("Enter new Name: ");
                        String newVal = sc.nextLine();
                        set.add(newVal);
                        System.out.println("Updated successfully!");
                    } else {
                        System.out.println(" not found!");
                    }
                    break;

                // DELETE
                case 4:
                    System.out.print("Enter name to delete: ");
                    String del = sc.nextLine();

                    if (set.remove(del)) {
                        System.out.println("Deleted successfully!");
                    } else {
                        System.out.println("not found!");
                    }
                    break;

                // EXIT
                case 5:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }
}
import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListCRUD {
    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- ArrayList CRUD Menu ---");
            System.out.println("1. Add Element");
            System.out.println("2. Display Elements");
            System.out.println("3. Update Element");
            System.out.println("4. Delete Element");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {

                // CREATE
                case 1:
                    System.out.print("Enter element to add: ");
                    String item = sc.nextLine();
                    list.add(item);
                    System.out.println("Element added.");
                    break;

                // READ
                case 2:
                    if (list.isEmpty()) {
                        System.out.println("ArrayList is empty.");
                    } else {
                        System.out.println("Elements:");
                        for (int i = 0; i < list.size(); i++) {
                            System.out.println(i + " : " + list.get(i));
                        }
                    }
                    break;

                // UPDATE
                case 3:
                    System.out.print("Enter index to update: ");
                    int index = sc.nextInt();
                    sc.nextLine();

                    if (index >= 0 && index < list.size()) {
                        System.out.print("Enter new value: ");
                        String newValue = sc.nextLine();
                        list.set(index, newValue);
                        System.out.println("Element updated.");
                    } else {
                        System.out.println("Invalid index.");
                    }
                    break;

                // DELETE
                case 4:
                    System.out.print("Enter index to delete: ");
                    int delIndex = sc.nextInt();

                    if (delIndex >= 0 && delIndex < list.size()) {
                        list.remove(delIndex);
                        System.out.println("Element deleted.");
                    } else {
                        System.out.println("Invalid index.");
                    }
                    break;

                case 5:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);

        sc.close();
    }
}


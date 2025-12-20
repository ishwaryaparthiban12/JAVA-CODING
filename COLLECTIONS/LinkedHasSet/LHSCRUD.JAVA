import java.util.LinkedHashSet;
import java.util.Scanner;

public class LHSCRUD {
    public static void main(String[] args) {

        LinkedHashSet<Integer> set = new LinkedHashSet<>();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- Register Number ---");
            System.out.println("1. Add Number");
            System.out.println("2. Display Number");
            System.out.println("3. Update Number");
            System.out.println("4. Delete Number");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter number to add: ");
                    int add = sc.nextInt();
                    if (set.add(add))
                        System.out.println(" added successfully.");
                    else
                        System.out.println("Duplicate  not allowed.");
                    break;

                case 2:
                    if (set.isEmpty())
                        System.out.println("Set is empty.");
                    else
                        for (Integer i : set)
                            System.out.println(i);
                    break;

                case 3:
                    System.out.print("Enter number to update: ");
                    int oldValue = sc.nextInt();

                    if (set.contains(oldValue)) {
                        System.out.print("Enter new value: ");
                        int newValue = sc.nextInt();
                        set.remove(oldValue);
                        set.add(newValue);
                        System.out.println("updated successfully.");
                    } else {
                        System.out.println("number not found.");
                    }
                    break;

                case 4:
                    System.out.print("Enter number to delete: ");
                    int del = sc.nextInt();
                    if (set.remove(del))
                        System.out.println("number deleted.");
                    else
                        System.out.println("number not found.");
                    break;

                case 5:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}

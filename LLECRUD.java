import java.util.LinkedList;
import java.util.Scanner;

public class LLECRUD {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LinkedList<String> list = new LinkedList<>();

        while (true) {
            System.out.println("\n--- FOOD MENU ---");
            System.out.println("1. Add Menu Item");
            System.out.println("2. Display Menu Item");
            System.out.println("3. Update Menu Item");
            System.out.println("4. Delete Menu Item");
            System.out.println("5. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Food Menu Item: ");
                    list.add(sc.nextLine());
                    System.out.println("Added successfully");
                    break;

                case 2:
                    if (list.isEmpty()) {
                        System.out.println("List is empty");
                    } else {
                        for (int i = 0; i < list.size(); i++) {
                            System.out.println(i + " : " + list.get(i));
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter index to update: ");
                    int uIndex = sc.nextInt();
                    sc.nextLine();

                    if (uIndex >= 0 && uIndex < list.size()) {
                        System.out.print("Enter new menu item: ");
                        list.set(uIndex, sc.nextLine());
                        System.out.println("Updated successfully");
                    } else {
                        System.out.println("Invalid index");
                    }
                    break;

                case 4:
                    System.out.print("Enter index to delete: ");
                    int dIndex = sc.nextInt();

                    if (dIndex >= 0 && dIndex < list.size()) {
                        list.remove(dIndex);
                        System.out.println("Menu ItemDeleted successfully");
                    } else {
                        System.out.println("Invalid index");
                    }
                    break;

                case 5:
                    System.out.println("Program exited");
                    sc.close();
                    System.exit(0);
            }
        }
    }
}


      



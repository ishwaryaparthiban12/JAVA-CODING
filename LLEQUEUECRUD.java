import java.util.LinkedList;
import java.util.Scanner;

public class LLEQUEUECRUD {
    public static void main(String[] args) {

        LinkedList<String> queue = new LinkedList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Queue Menu ---");
            System.out.println("1. Enqueue");
            System.out.println("2. Dequeue");
            System.out.println("3. Peek");
            System.out.println("4. Display");
            System.out.println("5. Exit");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter value: ");
                    queue.offer(sc.nextLine());
                    System.out.println("Added to queue");
                    break;

                case 2:
                    if (queue.isEmpty()) {
                        System.out.println("Queue is empty");
                    } else {
                        System.out.println("Removed: " + queue.poll());
                    }
                    break;

                case 3:
                    System.out.println(queue.isEmpty() ? "Queue empty" : "Front: " + queue.peek());
                    break;

                case 4:
                    System.out.println(queue);
                    break;

                case 5:
                    System.out.println("Exited");
                    sc.close();
                    System.exit(0);
            }
        }
    }
}

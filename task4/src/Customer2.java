import java.util.LinkedList;
import java.util.Scanner;

public class Customer2 {
    public static void main(String[] args) {
        LinkedList<Customer> queue = new LinkedList<>();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("Customer Queue Simulation (FIFO)");

        while (running) {
            System.out.println("\nChoose an action:");
            System.out.println("1. Queue a new customer");
            System.out.println("2. Dequeue a customer");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    Customer newCustomer = new Customer(System.nanoTime(), 0);
                    queue.addFirst(newCustomer);
                    System.out.println("Customer ID " + newCustomer.getId() + " queued.");
                    break;

                case 2:
                    if (!queue.isEmpty()) {
                        Customer removedCustomer = queue.removeLast();
                        removedCustomer.setEndTime(System.nanoTime());
                        System.out.println("Customer ID " + removedCustomer.getId() + " dequeued.");
                        System.out.println("Time spent in queue: " + removedCustomer.getTimeSpent() + " ns");
                    } else {
                        System.out.println("Queue is empty!");
                    }
                    break;

                case 3:
                    running = false;
                    System.out.println("Exiting simulation.");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }

        scanner.close();
    }
}

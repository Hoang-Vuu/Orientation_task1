import java.util.LinkedList;
import java.util.ArrayList;

public class ServicePoint {
    private LinkedList<Customer> queue;
    private ArrayList<Integer> serviceTimes;
    public ServicePoint() {
        queue = new LinkedList<>();
        serviceTimes = new ArrayList<>();
    }

    public void addToQueueue(Customer a) {
        queue.addFirst(a);
    }

    public Customer removeFromQueueue() {
        if (!queue.isEmpty()) {
            return queue.removeLast();
        } else {
            return null;
        }
    }

    public void serve() {
        while (!queue.isEmpty()) {
            Customer customer = removeFromQueueue();
            if (customer != null) {
                try {
                    int serviceTime = 500 + (int)(Math.random() * 1500);
                    Thread.sleep(serviceTime);

                    serviceTimes.add(serviceTime);

                    customer.setEndTime(System.nanoTime());

                    System.out.println("Customer ID " + customer.getId() +
                            " served. Response time (ns): " +
                            customer.getTimeSpentInQueue(serviceTime * 1000000L) +
                            ", Service time (ms): " + serviceTime);

                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
        System.out.println("All customers served.");
    }

    // Calculate average service time
    public double getAverageServiceTime() {
        if (serviceTimes.isEmpty()) return 0.0;

        int sum = 0;
        for (int t : serviceTimes) sum += t;
        return sum / (double) serviceTimes.size();
    }
}

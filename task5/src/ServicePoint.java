import java.util.LinkedList;

public class ServicePoint {
    private LinkedList<Customer> queue;

    public ServicePoint() {
        queue = new LinkedList<>();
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

public class ServivcePoint {
}

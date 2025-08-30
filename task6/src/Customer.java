package PACKAGE_NAME;

public class Customer {
    private static int lastId = 0;
    private int id;
    private long startTime;
    private long endTime;

    public Customer(long startTime) {
        this.id = ++lastId;
        this.startTime = startTime;
    }

    public int getId() {
        return id;
    }

    public long getStartTime() {
        return startTime;
    }

    public void setEndTime(long endTime) {
        this.endTime = endTime;
    }

    public long getTimeSpentInQueue(long serviceTime) {
        return (endTime - startTime) + serviceTime;
    }
}

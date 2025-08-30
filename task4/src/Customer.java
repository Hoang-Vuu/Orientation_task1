public class Customer {
    private static int lastId = 0;

    private int id;
    private long startTime;
    private long endTime;

    public Customer(long startTime, long endTime) {
        this.id = ++lastId; // auto-increment ID
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public int getId() {
        return id;
    }

    public long getStartTime() {
        return startTime;
    }

    public long getEndTime() {
        return endTime;
    }

    public void setStartTime(long startTime) {
        this.startTime = startTime;
    }

    public void setEndTime(long endTime) {
        this.endTime = endTime;
    }

    public long getTimeSpent() {
        return endTime - startTime;
    }

    @Override
    public String toString() {
        return "Customer ID: " + id + ", Time Spent: " + getTimeSpent() + " ms";
    }
}

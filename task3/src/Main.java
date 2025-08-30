public class Main {
    public static void main(String[] args) throws InterruptedException {
        Customer customer1 = new Customer(System.currentTimeMillis(), 0);

        Thread.sleep(1500); // 1.5 seconds

        customer1.setEndTime(System.currentTimeMillis());

        System.out.println(customer1);

        Customer customer2 = new Customer(System.currentTimeMillis(), System.currentTimeMillis() + 2000);
        System.out.println(customer2);
    }
}

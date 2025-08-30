public class CustomerGenerator {
    private ServicePoint servicePoint;

    public CustomerGenerator(ServicePoint sp) {
        this.servicePoint = sp;
    }

    public void generateCustomers(int numCustomers) {
        for (int i = 0; i < numCustomers; i++) {
            Customer customer = new Customer(System.nanoTime());
            servicePoint.addToQueueue(customer);
            System.out.println("Customer ID " + customer.getId() + " added to queue.");
        }
    }
}

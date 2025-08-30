public class Main {
    public static void main(String[] args) {
        ServicePoint sp = new ServicePoint();

        CustomerGenerator generator = new CustomerGenerator(sp);
        generator.generateCustomers(5); // create 5 customers

        System.out.println("\n--- Serving Customers ---\n");
        sp.serve();
    }
}

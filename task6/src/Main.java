public class Main {
    public static void main(String[] args) {
        int runs = 3; // number of simulation runs
        int customersPerRun = 5;

        for (int i = 1; i <= runs; i++) {
            System.out.println("\n--- Simulation Run " + i + " ---\n");
            ServicePoint sp = new ServicePoint();

            // Generate customers
            CustomerGenerator generator = new CustomerGenerator(sp);
            generator.generateCustomers(customersPerRun);

            System.out.println("\n--- Serving Customers ---\n");
            sp.serve();

            // Average service time
            System.out.println("Average service time (ms): " + sp.getAverageServiceTime());
        }
    }
}

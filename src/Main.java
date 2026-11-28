package src;

/**
 * Runs a small demonstration of round-robin request distribution and
 * runtime server membership changes.
 */
public class Main {
    public static void main(String[] args) {
        LoadBalancer loadBalancer = new LoadBalancer();

        loadBalancer.addServer(new Server("Server-1"));
        loadBalancer.addServer(new Server("Server-2"));

        for (int i = 1; i <= 10; i++) {
            loadBalancer.distributeRequest("Request-" + i);

            if (i == 5) {
                loadBalancer.addServer(new Server("Server-3"));
            }
            if (i == 8) {
                loadBalancer.removeServer();
            }
        }

        // Stop accepting new work and wait for every worker, including removed servers.
        loadBalancer.shutdown();

        try {
            loadBalancer.awaitTermination();
            System.out.println("Simulation completed.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Simulation interrupted while waiting for workers.");
        }
    }
}

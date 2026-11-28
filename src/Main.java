package src;

/**
 * Runs a small demonstration of round-robin request distribution and
 * runtime server membership changes.
 */
public class Main {
    public static void main(String[] args) {
        LoadBalancer loadBalancer = new LoadBalancer();

        Server serverOne = new Server("Server-1");
        Server serverTwo = new Server("Server-2");

        loadBalancer.addServer(serverOne);
        loadBalancer.addServer(serverTwo);

        for (int i = 1; i <= 10; i++) {
            loadBalancer.distributeRequest("Request-" + i);

            if (i == 5) {
                loadBalancer.addServer(new Server("Server-3"));
            }
            if (i == 8) {
                loadBalancer.removeServer();
            }
        }

        // Stop accepting new work and let each worker finish its queued requests.
        loadBalancer.shutdown();

        try {
            serverOne.awaitTermination();
            serverTwo.awaitTermination();
            System.out.println("Simulation completed.");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Simulation interrupted while waiting for workers.");
        }
    }
}

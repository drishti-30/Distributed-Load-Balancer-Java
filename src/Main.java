import java.util.*;
import java.util.concurrent.*;

// 🖥️ Server class (represents a node handling requests)
class Server implements Runnable {
    private String name;
    private int id;
    private BlockingQueue<String> queue = new LinkedBlockingQueue<>();
    private boolean running = true;

    public Server(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public void handleRequest(String request) {
        queue.add(request);
    }

    public void stopServer() {
        running = false;
    }

    @Override
    public void run() {
        try {
            while (running) {
                String request = queue.poll(2, TimeUnit.SECONDS);
                if (request != null) {
                    System.out.println(name + " 🟢 Processing: " + request);
                    Thread.sleep(1000);
                    System.out.println(name + " ✅ Completed: " + request);
                }
            }
            System.out.println(name + " 🔴 Shutting down...");
        } catch (InterruptedException e) {
            System.out.println(name + " ⚠️ Interrupted.");
        }
    }

    public String getName() {
        return name;
    }
}

// ⚖️ LoadBalancer class (manages multiple servers)
class LoadBalancer {
    private List<Server> servers = new ArrayList<>();
    private int nextServer = 0;

    public synchronized void addServer(Server server) {
        servers.add(server); // ✅ FIXED — actually store the server
        new Thread(server).start();
        System.out.println("✅ Added new server: " + server.getName());
    }

    public synchronized void removeServer() {
        if (!servers.isEmpty()) {
            Server s = servers.remove(servers.size() - 1);
            s.stopServer();
            System.out.println("❌ Removed " + s.getName());
        } else {
            System.out.println("⚠️ No servers left to remove!");
        }
    }

    public synchronized void distributeRequest(String request) {
        if (servers.isEmpty()) {
            System.out.println("⚠️ No active servers to handle " + request);
            return;
        }
        Server server = servers.get(nextServer);
        server.handleRequest(request);
        System.out.println("➡️ Sent " + request + " → " + server.getName());
        nextServer = (nextServer + 1) % servers.size();
    }
}

// 🧠 Main class (simulation entry point)
public class Main {
    public static void main(String[] args) throws InterruptedException {
        LoadBalancer lb = new LoadBalancer();

        lb.addServer(new Server("Server-1", 1));
        lb.addServer(new Server("Server-2", 2));

        // simulate 10 requests
        for (int i = 1; i <= 10; i++) {
            lb.distributeRequest("Request-" + i);
            Thread.sleep(500);

            if (i == 5) lb.addServer(new Server("Server-3", 3)); // dynamic scaling
            if (i == 8) lb.removeServer(); // server removal
        }

        Thread.sleep(4000);
        System.out.println("\n🚀 Simulation complete!");
        System.exit(0);
    }
}

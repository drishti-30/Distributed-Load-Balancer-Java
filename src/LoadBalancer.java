package src;

import java.util.ArrayList;
import java.util.List;

/**
 * Thread-safe round-robin dispatcher for a collection of simulated servers.
 */
public class LoadBalancer {
    private final List<Server> activeServers = new ArrayList<>();
    private final List<Server> allServers = new ArrayList<>();
    private int nextServerIndex = 0;

    public synchronized void addServer(Server server) {
        if (server == null) {
            throw new IllegalArgumentException("Server cannot be null.");
        }
        activeServers.add(server);
        allServers.add(server);
        server.start();
        System.out.println("Added server: " + server.getName());
    }

    /**
     * Remove the most recently added server from rotation. It finishes
     * requests already queued before its worker exits.
     */
    public synchronized void removeServer() {
        if (activeServers.isEmpty()) {
            System.out.println("No servers available to remove.");
            return;
        }

        int removedIndex = activeServers.size() - 1;
        Server removed = activeServers.remove(removedIndex);
        removed.stopServer();

        if (activeServers.isEmpty()) {
            nextServerIndex = 0;
        } else {
            nextServerIndex = nextServerIndex % activeServers.size();
        }
        System.out.println("Removed server from rotation: " + removed.getName());
    }

    public synchronized boolean distributeRequest(String request) {
        if (activeServers.isEmpty()) {
            System.out.println("No active servers; request not assigned: " + request);
            return false;
        }

        int checked = 0;
        while (checked < activeServers.size()) {
            nextServerIndex = nextServerIndex % activeServers.size();
            Server selected = activeServers.get(nextServerIndex);
            nextServerIndex = (nextServerIndex + 1) % activeServers.size();
            checked++;

            if (selected.handleRequest(request)) {
                System.out.println("Assigned " + request + " to " + selected.getName());
                return true;
            }
        }

        System.out.println("No server accepted request: " + request);
        return false;
    }

    public synchronized void shutdown() {
        for (Server server : activeServers) {
            server.stopServer();
        }
        activeServers.clear();
        nextServerIndex = 0;
    }

    public void awaitTermination() throws InterruptedException {
        List<Server> snapshot;
        synchronized (this) {
            snapshot = new ArrayList<>(allServers);
        }
        for (Server server : snapshot) {
            server.awaitTermination();
        }
    }
}

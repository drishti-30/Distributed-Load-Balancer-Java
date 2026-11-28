package src;

import java.util.ArrayList;
import java.util.List;

/**
 * Thread-safe round-robin dispatcher for a collection of simulated servers.
 */
public class LoadBalancer {
    private final List<Server> servers = new ArrayList<>();
    private int nextServerIndex = 0;

    public synchronized void addServer(Server server) {
        if (server == null) {
            throw new IllegalArgumentException("Server cannot be null.");
        }
        servers.add(server);
        server.start();
        System.out.println("Added server: " + server.getName());
    }

    /**
     * Remove the most recently added server. It stops accepting new work,
     * then finishes requests already queued for it.
     */
    public synchronized void removeServer() {
        if (servers.isEmpty()) {
            System.out.println("No servers available to remove.");
            return;
        }

        int removedIndex = servers.size() - 1;
        Server removed = servers.remove(removedIndex);
        removed.stopServer();

        if (servers.isEmpty()) {
            nextServerIndex = 0;
        } else {
            nextServerIndex = nextServerIndex % servers.size();
        }
        System.out.println("Removed server from rotation: " + removed.getName());
    }

    public synchronized boolean distributeRequest(String request) {
        if (servers.isEmpty()) {
            System.out.println("No active servers; request not assigned: " + request);
            return false;
        }

        int checked = 0;
        while (checked < servers.size()) {
            nextServerIndex = nextServerIndex % servers.size();
            Server selected = servers.get(nextServerIndex);
            nextServerIndex = (nextServerIndex + 1) % servers.size();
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
        for (Server server : servers) {
            server.stopServer();
        }
        servers.clear();
        nextServerIndex = 0;
    }
}

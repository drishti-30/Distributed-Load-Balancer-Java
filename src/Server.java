package src;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/**
 * A simulated worker server that processes requests from its own queue.
 * Shutdown is graceful: queued work is processed before the stop signal.
 */
public class Server implements Runnable {
    private static final String STOP_SIGNAL = "__LOAD_BALANCER_STOP__";

    private final String name;
    private final BlockingQueue<String> requestQueue = new LinkedBlockingQueue<>();
    private final Thread workerThread;
    private boolean acceptingRequests = true;

    public Server(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Server name cannot be empty.");
        }
        this.name = name;
        this.workerThread = new Thread(this, "worker-" + name);
    }

    public void start() {
        workerThread.start();
    }

    public synchronized boolean handleRequest(String request) {
        if (!acceptingRequests || request == null || request.trim().isEmpty()
                || STOP_SIGNAL.equals(request)) {
            return false;
        }
        return requestQueue.offer(request);
    }

    /**
     * Stop accepting new requests and enqueue a marker after existing work.
     */
    public synchronized void stopServer() {
        if (acceptingRequests) {
            acceptingRequests = false;
            requestQueue.offer(STOP_SIGNAL);
        }
    }

    public void awaitTermination() throws InterruptedException {
        workerThread.join();
    }

    public String getName() {
        return name;
    }

    @Override
    public void run() {
        try {
            while (true) {
                String request = requestQueue.take();
                if (STOP_SIGNAL.equals(request)) {
                    break;
                }

                System.out.println(name + " processing: " + request);
                Thread.sleep(300);
                System.out.println(name + " completed: " + request);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println(name + " worker interrupted.");
        } finally {
            System.out.println(name + " stopped.");
        }
    }
}

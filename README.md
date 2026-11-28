# Distributed Load Balancer Simulation — Java

A console-based Java simulation of a load balancer that distributes incoming requests across a changing set of worker servers using round-robin scheduling.

The project explores foundational cloud and distributed-systems concepts through Java concurrency primitives.

## Features

- Round-robin request distribution
- Multiple worker-server threads
- Per-server blocking request queues
- Runtime server addition and removal
- Synchronized access to the server collection
- Console output showing request assignment and processing

## Concepts demonstrated

| Concept | Where it appears |
|---|---|
| Multithreading | Each simulated server runs on its own thread |
| Producer-consumer style processing | Requests are placed in a server's blocking queue |
| BlockingQueue | Buffers requests for each worker |
| Round-robin scheduling | The load balancer selects the next server in sequence |
| Synchronization | Load-balancer operations coordinate access to shared server state |
| Dynamic membership | Servers can be added to or removed from the simulation |

## Requirements

- Java Development Kit (JDK 8 or later)
- Terminal or Java IDE

Verify Java is installed:

```bash
java -version
javac -version
```

## Run the simulation

The current implementation places the classes in `src/Main.java`. From the repository root:

```bash
javac -d out src/Main.java
java -cp out Main
```

The program starts two servers, submits sample requests, adds another server during the simulation, and removes a server later.

## Project structure

```text
Distributed-Load-Balancer-Java/
├── src/
│   ├── Main.java
│   ├── LoadBalancer.java
│   └── Server.java
├── docs/
│   ├── architecture_diagram.png
│   └── report.txt
└── README.md
```

Note: the current source implementation contains the `Server` and `LoadBalancer` classes in `Main.java`; the separate source files are placeholders. The project can be refactored into one public class per file as a future improvement.

## Current limitations

This is an educational in-process simulation, not a production network load balancer. It does not yet forward real network traffic, perform active health checks, measure latency, or provide fault-tolerant server recovery. Server shutdown and pending-queue handling also need further refinement.

## Future improvements

- Separate classes into dedicated source files.
- Add least-connections and weighted round-robin strategies.
- Add server health checks and failure handling.
- Implement graceful shutdown and define what happens to queued requests when a server is removed.
- Add unit tests for routing and server membership.
- Record throughput, request counts, and response-time metrics.
- Explore a REST interface and containerized deployment.

## Learning objective

The goal is to understand how request scheduling, concurrency, and worker management contribute to scalable service design.

## License

No license has been specified yet. Contact the repository owner before reusing this code.

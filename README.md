# Distributed Load Balancer Simulation — Java

A Java simulation of a round-robin load balancer that distributes requests across worker servers. It demonstrates multithreading, per-server request queues, dynamic server membership, and graceful worker shutdown.

## Features

- Round-robin request assignment
- Independent worker thread for each server
- Per-server `BlockingQueue` for incoming requests
- Runtime server addition and removal from the routing pool
- Graceful server removal: queued work is processed before the worker exits
- Coordinated shutdown and waiting for all worker threads

## Concepts demonstrated

| Concept | Implementation |
|---|---|
| Multithreading | Each worker server runs on its own thread |
| Producer-consumer processing | The load balancer submits work to worker queues |
| BlockingQueue | Buffers each server's requests |
| Round-robin scheduling | Selects the next active server in sequence |
| Synchronization | Protects server membership and request selection |
| Graceful shutdown | Stop signals are queued after pending work |

## Requirements

- Java Development Kit (JDK 8 or later)

Check your Java installation:

```bash
java -version
javac -version
```

## Compile and run

From the repository root:

```bash
javac -d out src/*.java
java -cp out src.Main
```

The demo starts two servers, distributes ten requests, adds a third server during the run, removes it from the active routing pool, and waits for all worker threads to finish.

## Project structure

```text
Distributed-Load-Balancer-Java/
├── src/
│   ├── Main.java
│   ├── LoadBalancer.java
│   └── Server.java
├── docs/
│   ├── architecture_diagram.png
│   ├── load-balancer-demo.png
│   └── report.txt
└── README.md
```

## Current scope and limitations

This is an educational in-process simulation, not a production network load balancer. It does not forward real network traffic, perform active health checks, retry failed requests, or measure throughput and latency. The current scheduling strategy is round-robin.

## Future improvements

- Add least-connections and weighted round-robin strategies.
- Add server health checks and failure handling.
- Add automated tests for request distribution and dynamic membership.
- Record throughput, request counts, and processing latency.
- Explore a REST interface and containerized deployment.

## Learning objective

The goal is to understand how request scheduling, concurrency, worker management, and graceful shutdown contribute to scalable service design.

## License

No license has been specified yet. Contact the repository owner before reusing this code.

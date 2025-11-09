Distributed Load Balancer Simulation

A Java-based simulation demonstrating how a load balancer distributes requests among multiple servers using multithreading and Round Robin scheduling.
Built as part of a cloud systems & distributed computing learning project.

🚀 Features

⚡ Dynamic Server Scaling — Add/remove servers at runtime.

🔁 Round Robin Load Balancing — Even request distribution.

🧵 Thread-safe Synchronization — Prevents race conditions.

🧠 Real-time Simulation — Console-based live request handling.

🧰 Tech Stack
Category	Tools / Concepts
Language	Java
Concurrency	Threads, Runnable, BlockingQueue
Design Pattern	Round Robin Scheduling
Synchronization	Synchronized Methods
Optional UI	JavaFX / Swing / Flask Dashboard
🧩 Project Structure
📦 src/
 ┣ 📜 Server.java         → Simulates server handling requests
 ┣ 📜 LoadBalancer.java   → Distributes requests using Round Robin
 ┗ 📜 Main.java           → Runs the simulation

🧠 Concepts Demonstrated
Concept	Explanation
Multithreading	Each server runs independently using Java threads
Load Balancing	Round Robin ensures equal distribution
Concurrency Control	synchronized prevents race conditions
Dynamic Scaling	Add/remove servers in real-time like AWS Auto-Scaling
🧾 How to Run
javac *.java
java Main

🖥️ Sample Output
✅ Added new server: Server-1
✅ Added new server: Server-2
➡️ Sent Request-1 → Server-1
➡️ Sent Request-2 → Server-2
Server-1 🟢 Processing: Request-1
Server-2 🟢 Processing: Request-2
Server-1 ✅ Completed: Request-1
Server-2 ✅ Completed: Request-2
✅ Added new server: Server-3
❌ Removed Server-3
🚀 Simulation complete!

📊 Architecture Diagram (Recommended to Add)

(You can create a simple diagram like this — I can generate it for you if you want.)

        +-------------------+
        |  Client Requests  |
        +---------+---------+
                  |
                  v
        +-------------------+
        |   Load Balancer   |
        |  (Round Robin)    |
        +---------+---------+
          /        |        \
         v         v         v
   +----------+ +----------+ +----------+
   | Server 1 | | Server 2 | | Server 3 |
   +----------+ +----------+ +----------+

🧩 Future Improvements

⚖️ Implement Weighted / Least Connections algorithm.

📊 Add real-time dashboard (JavaFX / Spring Boot / Flask).

🐳 Add Docker support for containerized simulation.

🌐 Add REST API layer to accept live request traffic.

🧾 Add SLF4J logging for professional monitoring output.

🎓 Educational Value

This project demonstrates:

How distributed systems manage load.

How threads handle concurrency in real-world simulations.

The foundation of auto-scaling and traffic distribution mechanisms in cloud environments.

🧠 Author

👩‍💻 Drishti [Your Last Name]
📚 B.Tech — Computer Science & Engineering
💬 Interests: Cloud Computing | Distributed Systems | Java Development
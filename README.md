# Java-Multithreading-Practise
A Java learning project focused on understanding multithreading, concurrency, and thread safety.

## About the Project
This project simulates a ticket booking system where hundreds of users try to buy a limited number of tickets (e.g., 100 tickets) at the exact same time. 

The goal is to demonstrate:
* How to create and run multiple threads in Java.
* What happens when multiple threads access shared data without protection (race conditions).
* How to make the code thread-safe so that tickets are never oversold.

## Technologies Used
* Java
* Git & GitHub

## Project Roadmap
- [x] Basic setup with a `TicketPool` and `User` threads
- [x] Simulate race conditions (allowing overselling)
- [x] Fix the bug using `synchronized`
- [x] Explore `ExecutorService` (Thread Pools) and `AtomicInteger`

## How to Run

### Using IntelliJ IDEA
1. Open **IntelliJ IDEA**.
2. Go to `File > New > Project from Version Control`.
3. Paste the repository URL:
   ```text
   https://github.com/LovisaStalnacke/Java-Multithreading-Practise
   ```
4. Click **Clone**.
5. Open `Main.java` and click the green **Run** button (or press `Shift + F10`).

## Key Takeaways & What I Learned

* **Race Conditions:** Saw how multiple threads updating shared data at the same time leads to overselling if the code isn't protected.
* **Synchronization (`synchronized`):** Learned how to use locks to make sure only one thread can access the ticket pool at a time.
* **Atomic Variables (`AtomicInteger`):** Used `compareAndSet` to safely update ticket counts without needing traditional locks.
* **Thread Pools (`ExecutorService`):** Managed 500 users using a pool of 20 reusable threads instead of creating 500 separate threads manually.

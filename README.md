# BankQueSIm

A discrete-event Java simulation modeling customer wait times and teller efficiency using a custom linked-node FIFO queue.

## Project Structure
* **`Customer.java`** – Models arriving customers with arrival time, service duration, and wait time tracking.
* **`CustomQueue.java`** – Generic linked-node FIFO queue (`enqueue`, `dequeue`, `isEmpty`, `size`).
* **`BankSimulator.java`** – Runs an 8-hour (480-minute) simulation across multiple tellers and outputs total customers served and average wait time.

## How to Run
```bash
javac *.java
java BankSimulator

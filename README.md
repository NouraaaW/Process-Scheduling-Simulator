# Process Scheduling Simulator ⏱️

## 📌 Project Overview
This project is a simulation tool designed to demonstrate the mechanics of **CPU Scheduling Algorithms** in Operating Systems. It specifically implements the **Shortest Remaining Time First (SRTF)** algorithm (Preemptive SJF) to visualize how processes are managed in the ready queue and executed by the CPU.

## 🎯 Objectives
* Simulate the behavior of a Process Scheduler.
* Handle process states (Arrival, Execution, Completion).
* Calculate key performance metrics to evaluate algorithm efficiency.

## 💡 Key Features
* **SRTF Implementation:** Uses a **Priority Queue** to dynamically select the process with the shortest remaining burst time.
* **Context Switching:** Simulates the overhead of context switches between processes.
* **Performance Analysis:** Automatically calculates and reports:
    * Average Turnaround Time.
    * Average Waiting Time.
    * CPU Utilization percentage.
* **Event Handling:** Manages simulation events based on process arrival times.

## 🛠 Tech Stack
* **Language:** Java.
* **Concepts:** Operating Systems, CPU Scheduling (Preemptive), Context Switching.
* **Data Structures:** PriorityQueue, ArrayList.

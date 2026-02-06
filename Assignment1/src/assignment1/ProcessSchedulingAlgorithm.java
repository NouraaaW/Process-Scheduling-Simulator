package assignment1;

import java.util.*;

public class ProcessSchedulingAlgorithm{
    static int totalBurstTime;
    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        System.out.print("Number of processes= ");
        int processesNum = reader.nextInt();
        System.out.print("(");
        for (int i = 1; i < processesNum; i++) {
            System.out.print("P" + i + ", ");}
        System.out.println("P" + processesNum+")");
        List<Process> pList = new ArrayList<>();
        PriorityQueue<Event> eventPQ = new PriorityQueue<>(Comparator.comparingInt(e -> e.eArrivalTime));//sort events based on the arrival time
        totalBurstTime=0;
        System.out.println("Arrival times and burst times as follows:");
        for (int i = 1; i <= processesNum; i++) {
            System.out.print("P" + i  + ": ");
            System.out.print("Arrival time (ms)= ");
            int arrivalTime = reader.nextInt();
            System.out.print("P" + i  + ": ");
            System.out.print("Burst time (ms)= ");
            int burstTime = reader.nextInt();
            totalBurstTime+=burstTime;
            Process process = new Process(i , arrivalTime, burstTime);
            pList.add(process);
            Event event= new Event(arrivalTime, process,process.getPStartTime(),process.getPCompleationTime());
            eventPQ.add(event);
        }
        System.out.print("\n");
        processScheduler(eventPQ, pList);
    }

    private static void processScheduler(PriorityQueue<Event> eventPQ, List<Process> pList) {
        System.out.println("Scheduling Algorithm: Shortest Remaining Time First");
        System.out.println("Context Switch: 1 ms");
        System.out.println("Time         Process/CS");
        int time= 0, numOfcompletedProcesses = 0;
        int numOfContextSwitches = 0;
        float totalWaitingTime = 0, totalTurnaroundTime = 0;

        PriorityQueue<Process> readyPQ = new PriorityQueue<>(
                Comparator.comparingInt(Process::getRemainingTime).thenComparingInt(Process::getArrivalTime));//sorting the processes according to SRTF then FCFS
        Process lastProcess = null;//this means the last excuted process
        List<Process> completedPList = new ArrayList<>();
        
        while (numOfcompletedProcesses < pList.size() || !eventPQ.isEmpty() || !readyPQ.isEmpty()) {
            while (!eventPQ.isEmpty() && eventPQ.peek().eArrivalTime <= time) {//peek() is to retrive the highest priorty element without removing it
                Event event = eventPQ.poll();
                    readyPQ.add(event.eProcess);
         }

            if (readyPQ.isEmpty()) {
                if (eventPQ.isEmpty() && numOfcompletedProcesses == pList.size()) {
                    break;
                }
                time++;
                continue;
            }
            Process shortestProcess = readyPQ.poll();//Retrieves the highest-priority element and removes it
            
            if (lastProcess != null && lastProcess.getId() != shortestProcess.getId()) {
                System.out.println(time + "-" + (time + 1) + "          CS");/* +1 is for the context switch*/
                time += 1;/* +1 is for the context switch*/
                numOfContextSwitches++;
            }

            int executionStartTime = time;
            if(shortestProcess.getPStartTime()==-1){
            shortestProcess.setPStartTime(executionStartTime);}
            while (shortestProcess.getRemainingTime() > 0) {
                shortestProcess.setRemainingTime(shortestProcess.getRemainingTime() - 1);
    time++;
    
    Process preemptingProcess = null;
    for (Process p : pList) {
        if (!completedPList.contains(p) && p.getArrivalTime() <= time &&
            p.getRemainingTime() < shortestProcess.getRemainingTime()) {
            preemptingProcess = p;
            break;
        }
    }
    
    if (preemptingProcess != null && preemptingProcess.getId() != shortestProcess.getId()) {
        readyPQ.add(shortestProcess);
        System.out.println(executionStartTime + "-" + time + "          P" + shortestProcess.getId());
        break;
    }
    
                if (shortestProcess.getRemainingTime() == 0) {
                    System.out.println(executionStartTime + "-" + time + "          P" + shortestProcess.getId());
                    shortestProcess.setCompletionTime(time);
                    shortestProcess.calculateTurnaroundAndWaitingTime();
                    totalWaitingTime += shortestProcess.getWaitingTime();
                    totalTurnaroundTime += shortestProcess.getTurnaroundTime();
                    completedPList.add(shortestProcess);
                    numOfcompletedProcesses++;
                    break;
                }
            }

            for (Process p : pList) {
                if (!completedPList.contains(p) && !readyPQ.contains(p) && p.getArrivalTime() <= time){
                    readyPQ.add(p);
                   
                }
            }

            lastProcess = shortestProcess;
        }

        float averageWaitingTime = totalWaitingTime / pList.size();
        float averageTurnaroundTime = totalTurnaroundTime / pList.size();
        float idleTime=time-(totalBurstTime+numOfContextSwitches);
        float cpuUtilization = (((time - numOfContextSwitches-idleTime) / (float) time)) * 100;

        System.out.println("\nPerformance Metrics");
        System.out.printf("Average Turnaround Time: %.0f ms\n", averageTurnaroundTime);
        System.out.printf("Average Waiting Time: %.1f ms\n", averageWaitingTime);
        System.out.printf("CPU Utilization: %.2f%%\n", cpuUtilization);}}
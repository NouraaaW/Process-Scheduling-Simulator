package assignment1;

public class Event {
    int eArrivalTime; 
    Process eProcess;
    int eStartTime;
    int eTerminationTime;
    
    public Event(int time, Process process,int startTime,int TerminationTime) {
        eArrivalTime = time;
        eProcess = process;
        eStartTime=startTime;//The priorty queue of type Event is sorted based on arrival time only
        eTerminationTime=TerminationTime;//The priorty queue of type Event is sorted based on arrival time only
}}
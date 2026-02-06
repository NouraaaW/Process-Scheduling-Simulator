package assignment1;

public class Process {
    private int pId;
    private int pArrivalTime;
    private int pBurstTime;
    private int pRemainingTime;
    private int pCompletionTime;
    private int pWaitingTime;
    private int pTurnaroundTime;
    private int pStartTime;

    public Process(int id, int arrivalTime, int burstTime) {
        pId = id;
        pArrivalTime = arrivalTime;
        pBurstTime = burstTime;
        pRemainingTime = burstTime;  // at the beginning the remaining time = burst time
        pStartTime=-1; //at the beginning the start time for the process will be -1 indicating that the process hasn't started executing yet
    }
    
    public int getId() {
        return pId;
    }

    public int getArrivalTime() {
        return pArrivalTime;
    }

    public int getRemainingTime() {
        return pRemainingTime;
    }

    public int getWaitingTime() {
        return pWaitingTime;
    }

    public int getTurnaroundTime() {
        return pTurnaroundTime;
    }
    public int getPStartTime(){
        return pStartTime;
    }
    public int getPCompleationTime(){
        return pCompletionTime;
    }
    public void setPStartTime(int startTime ){
        pStartTime=startTime;
    }
    public void setRemainingTime(int remaining){
    pRemainingTime=remaining;}
    
    public void setCompletionTime(int time) {
        pCompletionTime = time;
        
    }

    public void calculateTurnaroundAndWaitingTime() {
        pTurnaroundTime = pCompletionTime - pArrivalTime;// amount of time to execute a particular process from arrival to completion time
        pWaitingTime = (pCompletionTime - pArrivalTime) - pBurstTime;//or pWaitingTime = pTurnaroundTime - pBurstTime, amount of time a process has been waiting 
    }
}
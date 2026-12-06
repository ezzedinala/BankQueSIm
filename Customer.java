public class Customer {
    private int id;
    private int arrivalTime;
    private int serviceDuration;
    private int startServiceTime;

    public Customer(int id, int arrivalTime, int serviceDuration) {
        this.id = id;
        this.arrivalTime = arrivalTime;
        this.serviceDuration = serviceDuration;
        this.startServiceTime = -1;
    }

    public int getId() {
        return id;
    }

    public int getArrivalTime() {
        return arrivalTime;
    }

    public int getServiceDuration() {
        return serviceDuration;
    }

    public int getStartServiceTime() {
        return startServiceTime;
    }

    public void setStartServiceTime(int startServiceTime) {
        this.startServiceTime = startServiceTime;
    }

    public int getWaitTime() {
        return startServiceTime - arrivalTime;
    }
}
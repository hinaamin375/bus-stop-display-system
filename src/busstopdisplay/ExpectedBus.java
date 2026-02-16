package busstopdisplay;

/**
 * Represents information about an expected bus arrival.
 * Contains route details, schedule, status, and delay information.
 */
public class ExpectedBus {
    private int routeNo;
    private String Destination;
   private int journeyNo;
    private Time[] Schedule;
    private BusStatus Status;
    private Time time;
    private int delay ;
   public Time getTime(){
        return time;
    }

    /**
     * @return the routeNo
     */
    public int getRouteNo() {
        return routeNo;
    }

    /**
     * @param routeNo the routeNo to set
     */
    public void setRouteNo(int routeNo) {
        this.routeNo = routeNo;
    }

    /**
     * @return the Destination
     */
    public String getDestination() {
        return Destination;
    }

    /**
     * @param Destination the Destination to set
     */
    public void setDestination(String Destination) {
        this.Destination = Destination;
    }

    /**
     * @return the journeyNo
     */
    public int getJourneyNo() {
        return journeyNo;
    }

    /**
     * @param journeyNo the journeyNo to set
     */
    public void setJourneyNo(int journeyNo) {
        this.journeyNo = journeyNo;
    }

    /**
     * @return the Schedule
     */
    public Time[] getSchedule() {
        return Schedule;
    }

    /**
     * @param Schedule the Schedule to set
     */
    public void setSchedule(Time[] Schedule) {
        this.Schedule = Schedule;
    }

    /**
     * @return the Status
     */
    public BusStatus getStatus() {
        return Status;
    }

    /**
     * @param Status the Status to set
     */
    public void setStatus(BusStatus Status) {
        this.Status = Status;
    }

    /**
     * @param time the time to set
     */
    public void setTime(Time time) {
        this.time = time;
    }

    /**
     * @return the delay
     */
    public int getDelay() {
        return delay;
    }

    /**
     * @param delay the delay to set
     */
    public void setDelay(int delay) {
        this.delay = delay;
    }
}

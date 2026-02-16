package busstopdisplay;

/**
 * Observer interface for the Observer design pattern.
 * Classes implementing this interface will be notified of bus status updates.
 */
interface Observer 
{ 
    public void update(ExpectedBus B); 
}

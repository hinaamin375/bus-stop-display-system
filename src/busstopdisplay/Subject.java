package busstopdisplay;

/**
 * Subject interface for the Observer design pattern.
 * Manages observer registration and notification.
 */
interface Subject 
{ 
    public void registerObserver(BusStopDisplay o); 
    public void unregisterObserver(BusStopDisplay o); 
    public void notifyObservers(); 
} 
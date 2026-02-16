package busstopdisplay;

import java.util.ArrayList;
import java.util.Iterator;

/**
 * Simulates bus arrivals and delays, implementing the Subject side of the Observer pattern.
 * Notifies all registered bus stop displays when bus status changes.
 */
public class Simulator implements Subject{
    ExpectedBus changeBus;
    
   public ArrayList<BusStopDisplay> observerList;
    

    public Simulator() { 
        observerList = new ArrayList<BusStopDisplay>(); 
        changeBus=new ExpectedBus();
    } 
    @Override
    public void registerObserver(BusStopDisplay o) {
        observerList.add(o); 
    }

    @Override
    public void unregisterObserver(BusStopDisplay o) {
        observerList.remove(observerList.indexOf(o)); 
    }

    @Override
    public void notifyObservers() {
     for (Iterator<BusStopDisplay> it = observerList.iterator(); it.hasNext();) 
        { 
            Observer o = it.next(); 
            o.update(changeBus); 
        }   
    }
    public void dataChanged(Time b,int delay) 
    { 
       
  
        changeBus.setDelay(delay);
        changeBus.setTime(b);

  
        notifyObservers(); 
    }
    
}

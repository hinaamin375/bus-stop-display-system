package busstopdisplay;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * Main demo application that simulates a bus stop display system.
 * Creates a bus stop, registers it as an observer, and simulates bus arrivals with delays.
 */
public class Demo {
      public static void main(String[] args) throws FileNotFoundException, InterruptedException {
          String[][] stop=RoutesAndStopInfoParser.getStop();   
          String[][] route=RoutesAndStopInfoParser.getroute(); 
          HashMap<String,Time[]> ttinfo=TimetableParser.TimeTable();
   
        BusStopDisplay t=new BusStopDisplay();
        BusStopDisplay t1=t.create(stop, route, ttinfo);
        
       
       Simulator b1=new Simulator();
       b1.registerObserver(t1);
     
      
       for (int i=2;i<100;i++){          
           for(int k=0;k<4;k++){
               System.out.println("After change");
              b1.dataChanged(new Time(8,i), k);
              t1.display(new Time(8,i)); 
               TimeUnit.SECONDS.sleep(1);
           }
            System.out.println("After change");
           t1.display(new Time(8,i));
       TimeUnit.SECONDS.sleep(5);
       }
    }

}

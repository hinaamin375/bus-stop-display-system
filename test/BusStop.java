/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import busstopdisplay.BusStopDisplay;
import busstopdisplay.ExpectedBus;
import busstopdisplay.Route;
import busstopdisplay.RoutesAndStopInfoParser;
import busstopdisplay.Simulator;
import busstopdisplay.Time;
import busstopdisplay.TimetableParser;
import java.util.ArrayList;
import java.util.HashMap;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author userr
 */
public class BusStop {
    
    public BusStop() {
    }


     @Test
     public void TimetableParserTest() {
         HashMap<String,Time[]> b=new HashMap<String,Time[]>();
         b=TimetableParser.TimeTable();
         assertNotEquals(null,b);
     }
     @Test
     public void RoutesAndStopParserTest() {
         String[][] b; 
         b=RoutesAndStopInfoParser.getStop();
         assertNotEquals(null,b);
         b=RoutesAndStopInfoParser.getroute();
         assertNotEquals(null,b);
     }
      @Test
     public void BusStopDisplayCreateTest() {
        
        String[][] stop=RoutesAndStopInfoParser.getStop();   
          String[][] route=RoutesAndStopInfoParser.getroute(); 
          HashMap<String,Time[]> ttinfo=TimetableParser.TimeTable();

        BusStopDisplay t=new BusStopDisplay();
        BusStopDisplay t1=t.create(stop, route, ttinfo);
         assertNotEquals(null,t1);
     }
       @Test
     public void BusStopDisplayBusesTest() {
        
        String[][] stop=RoutesAndStopInfoParser.getStop();   
          String[][] route=RoutesAndStopInfoParser.getroute(); 
          HashMap<String,Time[]> ttinfo=TimetableParser.TimeTable();

        BusStopDisplay t=new BusStopDisplay();
        //for create function
        BusStopDisplay t1=t.create(stop, route, ttinfo);
         assertNotEquals(null,t1);
         //for getCallingRoutes function
         ArrayList<Route> R=t1.getCallingRoutes();
          assertNotEquals(null,R);
         //for addScheduledToExpected function
        ArrayList<ExpectedBus> EB= t1.addScheduledToExpected(t1.getCallingRoutes());
        assertNotEquals(null,EB);
        
        
     }
        @Test
     public void SimulatorTest() {
        
        String[][] stop=RoutesAndStopInfoParser.getStop();   
          String[][] route=RoutesAndStopInfoParser.getroute(); 
          HashMap<String,Time[]> ttinfo=TimetableParser.TimeTable();
           BusStopDisplay t=new BusStopDisplay();
          BusStopDisplay t1=t.create(stop, route, ttinfo);
        
       
       Simulator b1=new Simulator();
       //for regiserObserver function
       b1.registerObserver(t1);
       assertNotEquals(0,b1.observerList.size());
       //for unregisterObserver function
       b1.unregisterObserver(t1);
       assertEquals(0,b1.observerList.size());
       //for dataChanged function
       Time time=new Time(7,3);
       b1.dataChanged(time, 2);
       for(int i=0;i<t1.HasExpectedBuses.size();i++){
           if(t1.HasExpectedBuses.get(i).getTime()==time){
             assertEquals(t1.HasExpectedBuses.get(i).getDelay(),2);   
           }
       }
      
     }
     
}

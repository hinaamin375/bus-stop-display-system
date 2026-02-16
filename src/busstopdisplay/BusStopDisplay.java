package busstopdisplay;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

/**
 * Represents a bus stop display that shows expected bus arrivals.
 * Implements the Observer pattern to receive updates when bus status changes.
 */
public class BusStopDisplay implements Observer{
    
       public String Id;
       public String Name;
       ArrayList<Route> HasCallingRoutes;
     public  ArrayList<ExpectedBus> HasExpectedBuses;
      
       
       public BusStopDisplay create(String[][] stopinfo,String[][] rsinfo,HashMap<String,Time[]> ttinfo){
        
        ArrayList<Route>    rs= new ArrayList<Route>();
        
           for(int i=0;i<rsinfo.length;i++){

               rs.add(new Route());
               rs.get(rs.size()-1).routeNo=Integer.parseInt(rsinfo[i][0]);
               rs.get(rs.size()-1).Destination=rsinfo[i][1];
               rs.get(rs.size()-1).origin=rsinfo[i][2];
               
         
                  for (Map.Entry<String, Time[]> e : ttinfo.entrySet()) {
                      
                         if(e.getKey().equalsIgnoreCase(rsinfo[i][0])) {
                            
                            rs.get(rs.size()-1).Schedule=e.getValue();
                           
          
            }
    }
             
           }
          
       
           ArrayList<ExpectedBus>   ebs=new ArrayList<ExpectedBus>();
           ebs=addScheduledToExpected(rs);
           
          BusStopDisplay d=new BusStopDisplay();
           d.Id=stopinfo[0][0];
           d.Name=stopinfo[0][1];
           d.HasCallingRoutes=rs; 
           d.HasExpectedBuses=ebs;
           
           
         return d;  
       }
       public ArrayList<Route> getCallingRoutes(){
           
           return HasCallingRoutes;
       }
       
        public Time[] getDepartureTimes (int routeNo){
            
            for(int i=0;i<HasCallingRoutes.size();i++){
                if(HasCallingRoutes.get(i).routeNo==routeNo){
                    return HasCallingRoutes.get(i).Schedule;
                }
            }
                
           return null;
           
       }
          public Time getTimeOfNextBus  (int routeNo, Time t){
              Time time=null;
           for(int i=0;i<HasCallingRoutes.size();i++){
                if(HasCallingRoutes.get(i).routeNo==routeNo){
                    
                    for(int j=0;j<HasCallingRoutes.get(i).Schedule.length;j++){
                        
                     time=HasCallingRoutes.get(i).Schedule[0];
                     if(time.compareTo(t)>0 & time.compareTo(HasCallingRoutes.get(i).Schedule[j+1])<0){
                         return time;
                     }
                        
                    }
                } 
           }
           return null;
       }
         public void display   (Time t){
             
             for(int i=0;i<HasExpectedBuses.size();i++){
                 ExpectedBus n=HasExpectedBuses.get(i);
                 
                 if(n.getStatus()==BusStatus.cancelled & n.getTime().compareTo(t)<0){
                 
                    HasExpectedBuses.remove(n);
                        
                    break;
                }                
           }
             
             if(HasExpectedBuses.size()<10){
                 
                 HasExpectedBuses= addScheduledToExpected (HasCallingRoutes);
             }
       
           ExpectedBus n1=new ExpectedBus();
           int display=0;
           
           for(int j=0;j<HasExpectedBuses.size();j++){
               n1=HasExpectedBuses.get(j);
               
               if(n1.getTime().compareTo(t)>0 || n1.getStatus().equals(BusStatus.delayed) || n1.getStatus().equals(BusStatus.cancelled)){
                   display++;
                   
               System.out.print(n1.getRouteNo()+ "     "+n1.getDestination()+"        "+n1.getTime().convert());
                
             if(n1.getStatus().equals(BusStatus.cancelled)){
                   System.out.println("     "+n1.getStatus());
             }
             else if(n1.getStatus().equals(BusStatus.delayed)){
                 
                   System.out.println("     "+n1.getDelay()+" minutes delay");
           }else if(n1.getStatus().equals(BusStatus.onTime)){
                 
                   System.out.println("     "+n1.getStatus());
           }
               }
               if(display==10){
                   break;
               }
               
           }
       }
public ArrayList<ExpectedBus> addScheduledToExpected (ArrayList<Route> HasCallingRoutes ){
       ArrayList<ExpectedBus>   ebs=new ArrayList<ExpectedBus>();
           
           for(int i=0;i<HasCallingRoutes.size();i++){
           //      System.out.println(HasCallingRoutes.get(i).Schedule==null);
               for(int j=0;j<HasCallingRoutes.get(i).Schedule.length;j++){
                 
               ebs.add(new ExpectedBus());
               ebs.get(ebs.size()-1).setRouteNo(HasCallingRoutes.get(i).routeNo);
                ebs.get(ebs.size()-1).setJourneyNo(j+1);
               ebs.get(ebs.size()-1).setDestination(HasCallingRoutes.get(i).Destination);
               ebs.get(ebs.size()-1).setStatus(BusStatus.onTime);
                ebs.get(ebs.size()-1).setTime(HasCallingRoutes.get(i).Schedule[j]);
              ebs.get(ebs.size()-1).setDelay(0);
               
           }
           }
           
           ebs.sort(Comparator.comparing(ExpectedBus::getTime));

   return ebs; 
}

    /**
     * @param args the command line arguments
     */
  

    @Override
    public void update(ExpectedBus B) {
         
       for(int i=0;i<HasExpectedBuses.size();i++){
           if(HasExpectedBuses.get(i).getTime().compareTo(B.getTime())==0){
               HasExpectedBuses.get(i).setDelay(B.getDelay());
                HasExpectedBuses.get(i).setStatus(BusStatus.delayed);
               if(B.getDelay()==3){
               HasExpectedBuses.get(i).setStatus(BusStatus.cancelled);}
               
              
           }
       }
  
    }
     
    
    }
   


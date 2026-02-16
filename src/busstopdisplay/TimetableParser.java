package busstopdisplay;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

/**
 * Utility class for parsing bus timetable information from CSV files.
 * Reads timetable.csv to extract scheduled bus arrival times for each route.
 */
public class TimetableParser {
    
       public static HashMap<String,Time[]> TimeTable() {
         HashMap<String,Time[]> b=new HashMap<String,Time[]>();
         
     int index=0;
        
   
         Time[] t=new Time[100];
        List<Time> t2= new ArrayList<Time>();
             
           
           
            HashMap<String,Time[]> b1=new HashMap<String,Time[]>();
            
            Path pathToFile = Paths.get("timetable.csv"); // create an instance of BufferedReader // using try with resource, Java 7 feature to close resources 
            try (BufferedReader br = Files.newBufferedReader(pathToFile, StandardCharsets.US_ASCII)) { // read the first line from the text file 
                String line = br.readLine(); // loop until all lines are read 
                while (line != null) { // use string.split to load a string array with the values from // each line of // the file, using a comma as the delimiter 
                    String[] attributes = line.split(","); 
                   
                     for(int i=1;i<attributes.length;i++){
                    String[] ne=attributes[i].split(":");
                     
                t2.add(new Time(Integer.parseInt(ne[0]),Integer.parseInt(ne[1])));
                
            }
            t=(Time[]) t2.toArray(new Time[t2.size()]);
            t2.clear();
        
            b1.put(attributes[0], t);
           
                    
                    line = br.readLine();
                } 
            } catch (IOException ioe) { ioe.printStackTrace(); }

return b1;
         }
 

      
    
}
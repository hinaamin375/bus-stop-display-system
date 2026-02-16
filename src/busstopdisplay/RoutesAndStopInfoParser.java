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

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Utility class for parsing route and stop information from CSV files.
 * Reads routes.csv and stop_info.csv to extract bus route and stop data.
 */
public class RoutesAndStopInfoParser {
    
    public static String[][] getroute() {
         ArrayList<String[]> b=new ArrayList<String[]>();
         
        
     
           Path pathToFile = Paths.get("routes.csv");
            try (BufferedReader br = Files.newBufferedReader(pathToFile, StandardCharsets.US_ASCII)) { // read the first line from the text file 
                String line = br.readLine(); // loop until all lines are read 
                while (line != null) { // use string.split to load a string array with the values from // each line of // the file, using a comma as the delimiter 
                    String[] attributes = line.split(","); 

            b.add(attributes);
            line = br.readLine();            
         }
        } catch (FileNotFoundException ex) {
            Logger.getLogger(RoutesAndStopInfoParser.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(RoutesAndStopInfoParser.class.getName()).log(Level.SEVERE, null, ex);
        }
        
 

        String[][] se=(String[][]) b.toArray(new String[b.size()][]);
    
        return se;
}
    public static String[][] getStop() {
         ArrayList<String[]> b=new ArrayList<String[]>();
      
    Path pathToFile = Paths.get("stop_info.csv");
            try (BufferedReader br = Files.newBufferedReader(pathToFile, StandardCharsets.US_ASCII)) {
                // read the first line from the text file 
                String line = br.readLine();
                 // loop until all lines are read 
                while (line != null) {
                   // use string.split to load a string array with the values from // each line of // the file, using a comma as the delimiter 
                    String[] attributes = line.split(","); 

            b.add(attributes); 
             line = br.readLine();
         }
        } catch (FileNotFoundException ex) {
            Logger.getLogger(RoutesAndStopInfoParser.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(RoutesAndStopInfoParser.class.getName()).log(Level.SEVERE, null, ex);
        }
         


        String[][] se=(String[][]) b.toArray(new String[b.size()][]);
    
        return se;
}
}

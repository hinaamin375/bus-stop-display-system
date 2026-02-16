package busstopdisplay;

/**
 * Represents a time value with hours and minutes.
 * Implements Comparable for time-based sorting and comparisons.
 */
public class Time implements Comparable<Time> {
    public int hours;
    public int minutes;
    
     public Time()
    {
        hours = 0;
        minutes = 0;
    }

  public Time(int h, int m)
    {
        if ( h >= 1 && h <= 23)
            hours =h;
        else
            hours = 0;
        if ( m >= 0 && m <= 59)
            minutes = m;
        else
            minutes = 0;
    }
  public String toString()
{
    String s = "";
    if ( hours < 10 && minutes < 10)
        s = "0" + hours + "0" + minutes;
    else if ( hours < 10 && minutes > 10)
        s = "0" + hours + minutes;
    else if ( hours >= 10 && minutes < 10)
        s = hours + "0" + minutes;
    else if ( hours >= 10 && minutes >= 10)
        s = hours  +""+ minutes;
    else if ( hours == 0)
        s = "0" + hours + minutes;
    else if ( minutes == 0)
        s = hours + "0" + minutes;

    return s;

}
  public String convert()
{
    String c = "";

   
        c = hours +":"+ minutes ;
    if(minutes == 0)
    {
        c= c.substring(0, c.length()-2)+"0";
    }
    return c;
}
    @Override
    public int compareTo(Time o) {
    if(this.hours>o.hours)   {
        return 1;
        
    }else if (this.hours==o.hours & this.minutes>o.minutes){
        return 1;
    }else if(this.hours==o.hours & this.minutes==o.minutes){
        return 0;
    }else{
        return -1;
    }
    }
      public static void main(String[] args) {
      Time t= new Time(7,4);
      System.out.print(t);
      }
          
}

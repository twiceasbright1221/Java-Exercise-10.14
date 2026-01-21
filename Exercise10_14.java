import java.util.GregorianCalendar;

/**
 * UML Diagram:
 * 
 * --------------------------------
 *           MyDate                
 * --------------------------------
 * - year: int                     
 * - month: int                    
 * - day: int                      
 * --------------------------------
 * + MyDate()                      
 * + MyDate(elapsedTime: long)     
 * + MyDate(year: int, month: int, 
 *          day: int)               
 * + getYear(): int                
 * + getMonth(): int               
 * + getDay(): int                 
 * + setDate(elapsedTime: long): void  
 * --------------------------------
 */


class MyDate {
    private int year;
    private int month;
    private int day;

        // No-arg constructor that creates a MyDate object for the current date
    public MyDate() {
        GregorianCalendar calendar = new GregorianCalendar();
        year = calendar.get(GregorianCalendar.YEAR);
        month = calendar.get(GregorianCalendar.MONTH);
        day = calendar.get(GregorianCalendar.DAY_OF_MONTH);
    }
    
    // Constructor that constructs a MyDate object with specified elapsed time
    public MyDate(long elapsedTime) {
        setDate(elapsedTime);
    }
    
    // Constructor that constructs a MyDate object with specified year, month, and day
    public MyDate(int year, int month, int day) {
        this.year = year;
        this.month = month;
        this.day = day;
    }
    
    // Getter method for year
    public int getYear() {
        return year;
    }
    
    // Getter method for month
    public int getMonth() {
        return month;
    }
    
    // Getter method for day
    public int getDay() {
        return day;
    }
    
    // Set a new date for the object using the elapsed time
    public void setDate(long elapsedTime) {
        GregorianCalendar calendar = new GregorianCalendar();
        calendar.setTimeInMillis(elapsedTime);
        year = calendar.get(GregorianCalendar.YEAR);
        month = calendar.get(GregorianCalendar.MONTH);
        day = calendar.get(GregorianCalendar.DAY_OF_MONTH);
    }
}


public class Exercise10_14 {
     public static void main(String[] args) {
        MyDate date1 = new MyDate();
        
        System.out.println("Date 1:");
        System.out.println("Year: " + date1.getYear());
        System.out.println("Month: " + date1.getMonth());
        System.out.println("Day: " + date1.getDay());
        
        System.out.println();
        
        MyDate date2 = new MyDate(34355555133101L);
        
        System.out.println("Date 2:");
        System.out.println("Year: " + date2.getYear());
        System.out.println("Month: " + date2.getMonth());
        System.out.println("Day: " + date2.getDay());
    }
}


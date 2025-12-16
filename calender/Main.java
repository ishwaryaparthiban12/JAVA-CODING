// 1.calender-day date time year
//  import java.util.*;
//  public class Main {
//      public static void main(String args[]) {
//          Calendar result = Calendar.getInstance();
//          (getInstance-vs code time zone)
//          System.out.println(result.getTime());
//      }
// }
// -----------------------------------------------------------------------------------------------
// 2.print year ,month, day separately
// import java.util.*;
// public class Main {
//        public static void main(String[] args) {
//          Calendar result = Calendar.getInstance();
//          int year = result.get(Calendar.YEAR);
//          int month = result.get(Calendar.MONTH) + 1;
//          // Month Starts From 0
//          int day = result.get(Calendar.DATE);
//          System.out.println("Year : " + year);
//          System.out.println("Month : " + month);
//          System.out.println("Day : " + day);
//     }
// }
//------------------------------------------------------------------------------------------------
// 3.print hours minutes secs separately
// import java.util.*;
// public class Main{
//     public static void main(String[] args) {
//          Calendar answer = Calendar.getInstance();
//          System.out.println(answer.getTime());
//          System.out.println("Hour : " + answer.get(Calendar.HOUR_OF_DAY));
//          System.out.println("Minute : " + answer.get(Calendar.MINUTE));
//          System.out.println("Second : " + answer.get(Calendar.SECOND));
//     }
// }
// ----------------------------------------------------------------------------------------------
// 4.print exact DATE AND TIME
// import java.util.*;
// public class Main{
//      public static void main(String[] args) {
//          Calendar answer = Calendar.getInstance();
//          answer.set(2025, Calendar.MAY, 15);
//          System.out.println(answer);
//          System.out.println(answer.getTime());
//     } 
// }
// -----------------------------------------------------------------------------------------------
// 5.print 20 days after
//  import java.util.*;
//  public class Main{
//       public static void main(String[] args) {
//          Calendar answer = Calendar.getInstance();
//          answer.add(Calendar.DATE, 20);
//          System.out.println(answer.getTime());
//     }
// }
// ---------------------------------------------------------------------------------------------
// 6.day in a week
// import java.util.*;
// public class Main {
//      public static void main(String[] args) {
//         Calendar answer = Calendar.getInstance();
//         int day = answer.get(Calendar.DAY_OF_WEEK);
//         System.out.println(day);
//         int day1 = answer.get(Calendar.DAY_OF_WEEK_IN_MONTH);
//         System.out.println(day1);
//      }
// }
// ---------------------------------------------------------------------------------------------
// 7.AM & PM CONVERSION
// import java.util.Calendar;
// public class Main {
//     public static void main(String[] args) {
//         Calendar cal = Calendar.getInstance();
//         int hour = cal.get(Calendar.HOUR); 
//         int minute = cal.get(Calendar.MINUTE);
//         int second = cal.get(Calendar.SECOND);
//         int ampm = cal.get(Calendar.AM_PM);
//         String ampmStr = (ampm == Calendar.AM) ? "AM" : "PM";
//         System.out.printf("Current Time: "+hour+":"+ minute+":"+ second+ ":"+ampmStr);
//     }
// }
// -------------------------------------------------------------------------------------------
// 8.set month in calender
// import java.util.Calendar;
// import java.util.Locale;

// public class Main {
//     public static void main(String[] args) {
//         Calendar cal = Calendar.getInstance();
//         // month:jan=0,feb=1.........
//         cal.set(Calendar.MONTH, Calendar.MARCH);
//         // calender.Long=returns full name,calender.short=abbreviated name,LOCALE=in english language
//         String monthName = cal.getDisplayName(Calendar.MONTH, Calendar.LONG, Locale.ENGLISH);
//         System.out.println("Month set in Calendar: " + monthName);
//     }
// }
// --------------------------------------------------------------------------------------------------------
// 9.DAY OF YEAR, DAY OF WEEK IN MONTH,MONTH CONSTANTS,DST OFFSET
// import java.util.Calendar;


// public class Main {
//     public static void main(String[] args) {
//         Calendar cal = Calendar.getInstance();

//         // Day of year
//         int dayOfYear = cal.get(Calendar.DAY_OF_YEAR);
//         System.out.println("Day of Year: " + dayOfYear);

//         //  Day of week in month ( 2nd Monday)
//         int dayOfWeekInMonth = cal.get(Calendar.DAY_OF_WEEK_IN_MONTH);
//         System.out.println("Day of Week in Month: " + dayOfWeekInMonth);

     

//         //  Month constants
//         System.out.println("Constant for February: " + (Calendar.FEBRUARY));
//         System.out.println("Constant for December: " + (Calendar.DECEMBER) );

//         // DST Offset
//         int dstOffset = cal.get(Calendar.DST_OFFSET);
//         System.out.println("DST Offset (ms): " + dstOffset);
//     }
// }
// -------------------------------------------------------------------------------------------------










// Date and Time-java.time
// 1.LocalDate-(yyyy-MM-dd)
// import java.time.LocalDate;
// public class Main{
//     public static void main(String[] args) {
//          LocalDate result=LocalDate.now();
//          System.out.println(result);
//          }
// }
// ---------------------------------------------------------------------------------------------
// 2.LocalTime(HH-mm-ss-ns)
// import java.time.LocalTime;
// public class Main{
//     public static void main(String[] args) {
//         LocalTime result=LocalTime.now();
//         System.out.println(result);
//     }
// }
// -------------------------------------------------------------------------------------------------
// 3.get yesterday date
// import java.time.LocalDate;
// public class Main{
//     public static void main(String[] args) {
//         LocalDate result=LocalDate.now().minusDays(1);
//         System.out.println(result);

//     }
// }
// ------------------------------------------------------------------------------------------------------
// 4.get after 5 days date
// import java.time.LocalDate;
// public class Main{
//     public static void main(String[] args) {
//         LocalDate result=LocalDate.now().plusDays(5);
//         System.out.println(result);

//     }
// }
// ------------------------------------------------------------------------------------------------------
// 5.get date from past 2 days to upcoming 5 days
//  import java.time.LocalDate;
//  public class Main{
//     public static void main(String[] args) {
//          LocalDate result=LocalDate.now().minusDays(2).plusDays(5);
//          System.out.println(result);

//      }
//  }
// -----------------------------------------------------------------------------------------------------
// 6.LocalDateTime:(yyyy-MM-dd-HH-mm-ss-ns)
//  import java.time.LocalDateTime;
//  public class Main {
//      public static void main(String[] args) {
//             LocalDateTime result = LocalDateTime.now();
//             System.out.println(result);
//         }
//     }
// -----------------------------------------------------------------------------------------------------
// 7.current zone
// import java.time.*;
// public class Main {
//      public static void main(String[] args) {
//               Clock result = Clock.systemDefaultZone();
//               System.out.println("Current Time : " + result.instant());
//               System.out.println("Current Time : " + result);
//     }
// }
// -------------------------------------------------------------------------------------------------------
// 8.current zone
// import java.time.*;
 
// public class Main {
//    public static void main(String[] args) {
//             Clock result=Clock.systemDefaultZone();
//             System.out.println("Zone : " + result.getZone());
//         }
//     }
// --------------------------------------------------------------------------------------------------------
// 9.UTC time
// import java.time.*;
// public class Main{
//     public static void main(String[]args){
//         Clock answer = Clock.systemUTC();
//         System.out.println("UTC Time : " + answer.instant());
//     }
// }
// -----------------------------------------------------------------------------------------------------------



// 10.task -1.ZonedDateTime
// import java.time.*;
// public class Main{
//     public static void main(String[] args) {
//         ZonedDateTime result = ZonedDateTime.now();
//         System.out.println("ZonedDateTime:  "+result);
//     }
// }
// ------------------------------------------------------------------------------------------------------------
// task 2.DateTimeFormatter-yyyy-MM-dd
// import java.time.*;
// import java.time.format.DateTimeFormatter;
// public class Main{
//     public static void main(String[] args) {
//         LocalDateTime result=LocalDateTime.now();
//         String custompattern="yyyy-MM-dd";
//         DateTimeFormatter customFormatter = DateTimeFormatter.ofPattern(custompattern);
//         String customFormatted=result.format(customFormatter);
//         System.out.println("DateTimeFormatter:"+customFormatted);
//     }
// }
// ------------------------------------------------------------------------------------------------------
// task2.dd/MM/yyyy
// import java.time.*;
// import java.time.format.DateTimeFormatter;
// public class Main{
//     public static void main(String[] args) {
//         LocalDateTime result=LocalDateTime.now();
//         String custompattern="dd/MM/yyyy";
//         DateTimeFormatter customFormatter = DateTimeFormatter.ofPattern(custompattern);
//         String customFormatted=result.format(customFormatter);
//         System.out.println("DateTimeFormatter:"+customFormatted);
//     }
// }
// ------------------------------------------------------------------------------------------
// task3.E,MM,dd,yyyy
// import java.time.*;
// import java.time.format.DateTimeFormatter;
// public class Main{
//     public static void main(String[] args) {
//         LocalDateTime result=LocalDateTime.now();
//         String custompattern="E,MM,dd,yyyy";
//         DateTimeFormatter customFormatter = DateTimeFormatter.ofPattern(custompattern);
//         String customFormatted=result.format(customFormatter);
//         System.out.println("DateTimeFormatter:"+customFormatted);
//     }
// }
// ---------------------------------------------------------------------------------------
//  task4.dd-MM-yyyy and parsing date
//  import java.time.*;
//  import java.time.format.DateTimeFormatter;
//  public class Main{
//      public static void main(String[] args) {
//         LocalDateTime result=LocalDateTime.now();
//         String custompattern="dd-MM-yyyy";
//         DateTimeFormatter customFormatter = DateTimeFormatter.ofPattern(custompattern);
//         String customFormatted=result.format(customFormatter);
//         LocalDate parsedDate = LocalDate.parse("06-12-2019", DateTimeFormatter.ofPattern("dd-MM-yyyy"));
//         System.out.println("DateTimeFormatter:"+customFormatted);
//         System.out.println("Parsed date:"+parsedDate);
//     }
//  }
// ----------------------------------------------------------------------------------------
// // task5.period.of
// import java.time.*;
// public class Main{
//     public static void main(String[] args) {
//         Period number=Period.of(28, 9, 16);
//         System.out.println("period: "+number);
//     }
// }
// ---------------------------------------------------------------------------------------
// task6.Duration.ofMinutes
// import java.time.*;
// public class Main{
//     public static void main(String[] args) {
//         Duration hour = Duration.ofMinutes(90);
//         System.out.println("Duration: "+hour);
//     }
// }
// ------+------------------------------------------------------------------------------------
// task7.OffsetDateTime
// import java.time.*;
// public class Main{
// public static void main(String[]arg){
//      OffsetDateTime result=OffsetDateTime.now();
//      System.out.println("OffsetDateTime:"+result);
//    }
// }
// -----------------------------------------------------------------------------------------
// task8  .OffsetTime,Year,YearMonth,MonthDay,DayOfWeek,Month,Clock,ZoneId,ZoneOffset
import java.time.*;
import java.time.temporal.ChronoUnit;
public class Main{
    public static void main(String[] args) {
        //  1.OffsetTime ->  Time with a UTC Offset
        // OffsetTime result=OffsetTime.now();
        // System.out.println("OffsetTime:"+result);
        // 2.Year
        // Year result=Year.now();
        // System.out.println("Year:"+result);
        // 3.YearMonth
        // YearMonth result=YearMonth.now();
        // System.out.println("YearMonth:"+result);
        // 4.MonthDay
        // MonthDay result=MonthDay.now();
        // System.out.println("MonthDay:"+result);
        // 5.DayOfWeek
        // DayOfWeek result=DayOfWeek.WEDNESDAY;
        // System.out.println("DayOfWeek:"+result);
        // 6.Month
        // Month result=Month.now();
        // System.out.println(result);
        // 7.clock
        // Clock result=Clock.systemUTC();
        // System.out.println("Clock:"+result);
        // 8.clock using instance
        // Clock result=Clock.systemUTC();
        // System.out.println("Clock:"+result.instant());
        // 9.ZoneId  ->time zone idetifier
        // ZoneId result=ZoneId.of("Asia/Kolkata");
        // System.out.println("ZoneId:"+result);
        // 10.ZoneOffset ->fixed offset from utc
        // ZoneOffset result=ZoneOffset.ofHours(8);
        // System.out.println("ZoneOffset:"+result);
        // 11.ZoneDateTime
        // ZonedDateTime nowInKolkata = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
        // ZonedDateTime nowInNewYork = ZonedDateTime.now(ZoneId.of("America/New_York"));
        // System.out.println("Current Time in Kolkata: " + nowInKolkata);
        // System.out.println("Current Time in New York: " + nowInNewYork);
// -----------------------------------------------------------------------------------------------
        // task9.set exact date and time
        // LocalDate christmas = LocalDate.of(2025, Month.DECEMBER, 25);
        // LocalTime meetingTime = LocalTime.of(2, 30);
        // System.out.println("Christmas: " + christmas);
        // System.out.println("Meeting Time: " + meetingTime);
        // -----------------------------------------------------------------------------------------------
        // task10.insant,duration,period
        // Instant start = Instant.now();
        // try { Thread.sleep(1200); } catch (InterruptedException e) { e.printStackTrace(); }
        // Instant end = Instant.now();
        // Duration duration = Duration.between(start, end);
        // System.out.println("Processing Time: " + duration.toMillis() + " ms");

        // LocalDate startDate = LocalDate.of(2020, 1, 1);
        // LocalDate endDate = LocalDate.of(2025, 11, 29);
        // Period period = Period.between(startDate, endDate);
        // System.out.println("Period between dates: " + period.getYears() + " years, " +period.getMonths() + " months, " + period.getDays() + " days");
        // -------------------------------------------------------------------------------------------------------------------------------------------------------
        // task11. ChronoUnit for date calculations
        // LocalDate startDate = LocalDate.of(2020, 1, 1);
        // LocalDate endDate = LocalDate.of(2025, 11, 29);
        // long daysBetween = ChronoUnit.DAYS.between(startDate, endDate);
        // long monthsBetween = ChronoUnit.MONTHS.between(startDate, endDate);
        // long yearsBetween = ChronoUnit.YEARS.between(startDate, endDate);
        // System.out.println("Start Date: " + startDate);
        // System.out.println("End Date: " + endDate);
        // System.out.println("Days Between: " + daysBetween);
        // System.out.println("Months Between: " + monthsBetween);
        // System.out.println("Years Between: " + yearsBetween);
        // ----------------------------------------------------------------------------------------------------------------------
        // task12.Difference between two times 
        // LocalTime startTime = LocalTime.of(10, 15, 30);
        // LocalTime endTime = LocalTime.of(15, 45, 0);
        // long hoursBetween = ChronoUnit.HOURS.between(startTime, endTime);
        // long minutesBetween = ChronoUnit.MINUTES.between(startTime, endTime);
        // System.out.println("Start Time: " + startTime);
        // System.out.println("End Time: " + endTime);
        // System.out.println("Hours Between: " + hoursBetween);
        // System.out.println("Minutes Between: " + minutesBetween);
        // ----------------------------------------------------------------------------------------------------------------------
        

        


   }
}


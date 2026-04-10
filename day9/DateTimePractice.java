package day9;

import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Month;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Arrays;

public class DateTimePractice {
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();
        LocalDate dob = LocalDate.of(2003, 8, 15);

        Period age = Period.between(dob, today);
        System.out.println("Age ==> " + age.getDays() +" Days : " + age.getMonths() + " Months : " + age.getYears()+ " Years");

        LocalDate progDay = LocalDate.ofYearDay(2026, 256);
        System.out.println("Programmers Day : " + progDay);

        System.out.print("Months start with Sunday in year 2025 : ");
        Arrays.stream(Month.values())
              .filter((m) -> LocalDate.of(2025, m, 1).getDayOfWeek() == DayOfWeek.SUNDAY)
              .forEach(System.out::println);


        // for (Month month : Month.values()) {
        //     LocalDate date = LocalDate.of(2025, month, 1);
        //     if (date.getDayOfWeek() == DayOfWeek.SUNDAY) {
        //         System.out.println(month);
        //     }
        // }

        ZoneId mumbaiZone = ZoneId.of("Asia/Kolkata");
        ZoneId newYorkZone = ZoneId.of("America/New_York");

        ZonedDateTime leave = ZonedDateTime.of(
            LocalDateTime.of(2026, 4, 8, 2, 5),mumbaiZone);

        ZonedDateTime arrive = ZonedDateTime.of(
            LocalDateTime.of(2026, 4, 8, 8, 40),newYorkZone);

        Duration flightDuration = Duration.between(leave, arrive);

        System.out.println("Flight Duration: " + flightDuration.toHours() + " hours " + flightDuration.toMinutesPart() + " minutes");

    }
}

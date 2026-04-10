package day9;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Set;

public class DemoZone {
    public static void main(String[] args) {
        Set<String> zones = ZoneId.getAvailableZoneIds();
        System.out.println(zones);
        LocalDateTime now = LocalDateTime.now();
        System.out.println(now); // 2026-04-08T09:06:00.562875100

        ZonedDateTime ist = now.atZone(ZoneId.of("Asia/Kolkata"));
        System.out.println(ist); // 2026-04-08T09:06:00.562875100+05:30[Asia/Kolkata]

        now = ist.toLocalDateTime();
        System.out.println(now); // 2026-04-08T09:06:00.562875100

        ZonedDateTime nyc = now.atZone(ZoneId.of("America/New_York"));
        System.out.println(nyc); // 2026-04-08T09:06:00.562875100-04:00[America/New_York]

        nyc = ist.toInstant().atZone(ZoneId.of("America/New_York"));
        System.out.println(nyc); // 2026-04-07T23:36:00.562875100-04:00[America/New_York]

        LocalDateTime istlocal = ist.toLocalDateTime();
        LocalDateTime nyclocal = nyc.toLocalDateTime();
        
        Duration diff = Duration.between(istlocal, nyclocal);
        System.out.println(diff.toHoursPart() + " hrs " + diff.toMinutesPart() + " mins "); //-9 hrs -30 mins
        
    }
}

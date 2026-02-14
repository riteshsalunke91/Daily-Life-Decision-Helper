package util;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;

public class DateTimeUtil {

    private static final DateTimeFormatter DATE_TIME_FORMAT =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    
    public static LocalDate today() {
        return LocalDate.now();
    }
    public static LocalDateTime now() {
        return LocalDateTime.now();
    }

    
    public static YearMonth currentMonth() {
        return YearMonth.now();
    }
}
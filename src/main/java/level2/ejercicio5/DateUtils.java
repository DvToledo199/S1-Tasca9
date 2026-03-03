package level2.ejercicio5;

import java.time.LocalDate;

public class DateUtils {

    public static boolean isBeforeToday(LocalDate date) {
        LocalDate nowDate = LocalDate.now();
        return date.isBefore(nowDate);
    }

}

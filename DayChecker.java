package sprint;

import java.time.LocalDate;
import java.time.DayOfWeek;

public class DayChecker {
    public static String checkDayType(LocalDate date) {

        DayOfWeek day = date.getDayOfWeek();

        switch (day) { // esimest korda vaja switchi kasutada, polnud materjalides enne kordagi
            case SATURDAY:
            case SUNDAY:
                return "Weekend";

            case WEDNESDAY:
                return "Hump Day!";

            default:
                return "Weekday";
        }

    }
}

package sprint;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Arrays;

public class WeekendCalculator {
    public long countWeekendDays(LocalDate startDate, LocalDate endDate) {

        return startDate.datesUntil(endDate)
                .map(LocalDate::getDayOfWeek)
                .filter(day -> Arrays.asList(DayOfWeek.SATURDAY, DayOfWeek.SUNDAY).contains(day))
                .count();

    }
}

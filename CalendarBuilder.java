package sprint;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Month;
import java.time.YearMonth;

public class CalendarBuilder {
    public static String buildCalendar(String month1, int year) {

        Month month = Month.valueOf(month1.toUpperCase());

        YearMonth ym = YearMonth.of(year, month);
        int daysInMonth = ym.lengthOfMonth();// mitu päeva on kuus?
        DayOfWeek firstDay = LocalDate.of(year, month, 1).getDayOfWeek(); // mis päevaga kuu algab?
        int startIndex = firstDay.getValue() - 1; // muudab päeva numbriks 0-6

        StringBuilder sb = new StringBuilder();
        sb.append(month + " ");
        sb.append(year + "\n");
        sb.append("Mon Tue Wed Thu Fri Sat Sun\n");

        for (int i = 0; i < startIndex; i++) {
            sb.append("    ");
        }

        int dayOfWeek = startIndex;
        for (int day = 1; day <= daysInMonth; day++) {

            if (day < 10) {
                sb.append("  " + day);
            } else {
                sb.append(" " + day);
            }

            boolean endOfWeek = (dayOfWeek == 6);
            boolean endOfMonth = (day == daysInMonth);

            if (!endOfWeek && !endOfMonth) {
                sb.append(" ");
            }

            dayOfWeek = (dayOfWeek + 1) % 7;
            if (endOfWeek && !endOfMonth) {
                sb.append("\n");
            }

        }
        return sb.toString().stripTrailing();

    }

}

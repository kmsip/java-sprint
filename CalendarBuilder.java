package sprint;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.Month;
import java.time.YearMonth;

public class CalendarBuilder {
    public static String buildCalendar(String month1, int year) {

        Month month = Month.valueOf(month1.toUpperCase());// muudab stringi monthiks

        YearMonth ym = YearMonth.of(year, month);// leab aasta ja kuu
        int daysInMonth = ym.lengthOfMonth();// mitu päeva on kuus?
        DayOfWeek firstDay = LocalDate.of(year, month, 1).getDayOfWeek(); // mis päevaga kuu algab?
        int startIndex = firstDay.getValue() - 1; // muudab päeva numbriks 0-6

        StringBuilder sb = new StringBuilder();
        sb.append(month + " ");
        sb.append(year + "\n");
        sb.append("Mon Tue Wed Thu Fri Sat Sun\n");

        for (int i = 0; i < startIndex; i++) {
            sb.append("    "); // lisab kuu alguses tühjad kohad
        }

        int dayOfWeek = startIndex;
        for (int day = 1; day <= daysInMonth; day++) {

            if (day < 10) {
                sb.append("  " + day);// ühekohalisele 2 tühikut
            } else {
                sb.append(" " + day);// kahekohalisele 1 tühik
            }

            boolean endOfWeek = (dayOfWeek == 6);// lõppeb pühapäevaga
            boolean endOfMonth = (day == daysInMonth);// lõppeb kuu viimase päevaga

            if (!endOfWeek && !endOfMonth) {// EI OLE nädalalõpp ega kuu lõpp - lisab tühikud
                sb.append(" ");
            }

            dayOfWeek = (dayOfWeek + 1) % 7;// nädala viimne päev, % 7 muudab tagasi 0-ks, läheb nädala algusesse
            if (endOfWeek && !endOfMonth) {// paneb nädala lõppu linebraki
                sb.append("\n");
            }

        }
        return sb.toString().stripTrailing();// stripTrailing eemaldab liigsed tühjad kohad

    }

}

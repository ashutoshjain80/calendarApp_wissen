package src.main.java.source;

import src.main.java.model.Holiday;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MockHolidaySource implements HolidaySource {

    @Override
    public List<Holiday> getHolidays(LocalDate from, LocalDate to) {

        List<Holiday> holidays = new ArrayList<>();

        // 🎄 Christmas – 25 Dec 2025
        LocalDate christmas = LocalDate.of(2025, 12, 25);
        if (!christmas.isBefore(from) && !christmas.isAfter(to)) {
            holidays.add(new Holiday(christmas, "Christmas"));
        }

        // 🟡 Boxing Day – 26 Dec 2025
        LocalDate boxingDay = LocalDate.of(2025, 12, 26);
        if (!boxingDay.isBefore(from) && !boxingDay.isAfter(to)) {
            holidays.add(new Holiday(boxingDay, "Boxing Day"));
        }

        // 🎉 New Year – 1 Jan 2026
        LocalDate newYear = LocalDate.of(2026, 1, 1);
        if (!newYear.isBefore(from) && !newYear.isAfter(to)) {
            holidays.add(new Holiday(newYear, "New Year"));
        }

        return holidays;
    }
}

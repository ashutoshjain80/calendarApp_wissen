package src.main.java.source;

import de.focus_shift.jollyday.core.HolidayCalendar;
import de.focus_shift.jollyday.core.HolidayManager;
import de.focus_shift.jollyday.core.ManagerParameters;
import src.main.java.model.Holiday;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class JollydayHolidaySource implements HolidaySource {

    private final HolidayManager manager;

    public JollydayHolidaySource(HolidayCalendar calendar) {
        this.manager = HolidayManager.getInstance(
                ManagerParameters.create(calendar)
        );
    }

    @Override
    public List<Holiday> getHolidays(LocalDate from, LocalDate to) {

        Set<de.focus_shift.jollyday.core.Holiday> jollyHolidays =
                manager.getHolidays(from, to);

        return jollyHolidays.stream()
                .map(h -> new Holiday(
                        h.getDate(),
                        h.getDescription()
                ))
                .collect(Collectors.toList());
    }
}

package src.main.java.source;

import src.main.java.model.Holiday;

import java.time.LocalDate;
import java.util.List;

public interface HolidaySource {
    List<Holiday> getHolidays(LocalDate from, LocalDate to);
}

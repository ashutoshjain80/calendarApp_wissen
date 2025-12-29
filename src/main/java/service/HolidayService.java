package src.main.java.service;

import src.main.java.model.Holiday;
import src.main.java.source.HolidaySource;

import java.time.LocalDate;
import java.util.List;

public class HolidayService {

    private final HolidaySource holidaySource;

    public HolidayService(HolidaySource holidaySource) {
        this.holidaySource = holidaySource;
    }

    public List<Holiday> getHolidays(LocalDate from, LocalDate to) {
        return holidaySource.getHolidays(from, to);
    }
}

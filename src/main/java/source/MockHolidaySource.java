package src.main.java.source;

import src.main.java.model.Holiday;

import java.time.LocalDate;
import java.util.List;

public class MockHolidaySource implements HolidaySource {
    @Override
    public List<Holiday> getHolidays(LocalDate from, LocalDate to) {
        // Mock implementation
        return List.of();
    }
}
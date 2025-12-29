package src.main.java.service;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.GridPane;
import src.main.java.model.Holiday;
import src.main.java.model.HolidayType;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Map;
import java.util.stream.Collectors;
import java.time.temporal.WeekFields;
import java.util.Locale;
import java.util.Set;
import java.util.stream.Collectors;

public class CalendarService {

    private final HolidayService holidayService;

    public CalendarService(HolidayService holidayService) {
        this.holidayService = holidayService;
    }

    public GridPane buildThreeMonthView() {
        GridPane root = new GridPane();
        root.setHgap(20);

        LocalDate now = LocalDate.now();

        for (int i = -1; i <= 1; i++) {
            GridPane monthView = buildMonth(now.plusMonths(i));
            root.add(monthView, i + 1, 0);
        }

        return root;
    }

 public GridPane buildMonth(LocalDate monthDate) {

    GridPane grid = new GridPane();
    grid.setHgap(5);
    grid.setVgap(5);

    // ===== Month Title =====
    Label title = new Label(monthDate.getMonth() + " " + monthDate.getYear());
    title.setStyle("-fx-font-weight: bold;");
    grid.add(title, 0, 0, 7, 1);

    // ===== Day Headers (Mon–Sun) =====
    DayOfWeek[] days = {
    
            DayOfWeek.MONDAY,
            DayOfWeek.TUESDAY,
            DayOfWeek.WEDNESDAY,
            DayOfWeek.THURSDAY,
            DayOfWeek.FRIDAY,
            DayOfWeek.SATURDAY,
            DayOfWeek.SUNDAY
            
    };

    for (int i = 0; i < 7; i++) {
        Label dayLabel = new Label(days[i].toString().substring(0, 3));
        dayLabel.setMinSize(32, 20);
        dayLabel.setStyle("-fx-font-weight: bold;");
        grid.add(dayLabel, i, 1);
    }

    // ===== Load holidays for this month =====
    LocalDate start = monthDate.withDayOfMonth(1);
    LocalDate end = monthDate.withDayOfMonth(monthDate.lengthOfMonth());

    Map<LocalDate, Holiday> holidayMap =
            holidayService.getHolidays(start, end)
                    .stream()
                    .collect(Collectors.toMap(
                            Holiday::getDate,
                            h -> h,
                            (h1, h2) -> h1
                    ));

    // ===== Compute vacation weeks (>= 2 holidays in same week) =====
    WeekFields weekFields = WeekFields.of(Locale.getDefault());

    Map<Integer, Long> holidayCountByWeek =
            holidayMap.keySet()
                    .stream()
                    .collect(Collectors.groupingBy(
                            d -> d.get(weekFields.weekOfWeekBasedYear()),
                            Collectors.counting()
                    ));

    Set<Integer> vacationWeeks =
            holidayCountByWeek.entrySet()
                    .stream()
                    .filter(e -> e.getValue() >= 2)
                    .map(Map.Entry::getKey)
                    .collect(Collectors.toSet());

    // ===== Positioning =====
    int startCol = start.getDayOfWeek().getValue() - 1; // Monday = 0
    int row = 2;
    int col = startCol;

    // ===== Render Days =====
    for (int day = 1; day <= monthDate.lengthOfMonth(); day++) {

        LocalDate date = monthDate.withDayOfMonth(day);
        int weekNumber = date.get(weekFields.weekOfWeekBasedYear());

        Label dayCell = new Label(String.valueOf(day));
        dayCell.setMinSize(32, 32);
        dayCell.setAlignment(Pos.CENTER);

        // Default style
        dayCell.setStyle(
                "-fx-border-color: lightgray;" +
                "-fx-border-radius: 4;" +
                "-fx-background-radius: 4;"
        );

        // 🌿 Vacation week highlight (light green)
        if (vacationWeeks.contains(weekNumber)) {
            dayCell.setStyle(
                    "-fx-background-color: #E8F5E9;" +
                    "-fx-border-color: lightgray;" +
                    "-fx-border-radius: 4;" +
                    "-fx-background-radius: 4;"
            );
        }

        // 🔴 Holiday highlight (overrides week highlight)
        if (holidayMap.containsKey(date)) {
            Holiday holiday = holidayMap.get(date);
            dayCell.setStyle(
                    "-fx-background-color: #D32F2F;" +
                    "-fx-text-fill: white;" +
                    "-fx-font-weight: bold;" +
                    "-fx-border-radius: 4;" +
                    "-fx-background-radius: 4;"
            );
            Tooltip.install(dayCell, new Tooltip(holiday.getName()));
        }
        // 🔵 Today highlight (if not a holiday)
        else if (date.equals(LocalDate.now())) {
            dayCell.setStyle(
                    "-fx-background-color: #1976D2;" +
                    "-fx-text-fill: white;" +
                    "-fx-font-weight: bold;" +
                    "-fx-border-radius: 4;" +
                    "-fx-background-radius: 4;"
            );
        }

        grid.add(dayCell, col++, row);

        if (col == 7) {
            col = 0;
            row++;
        }
    }

    return grid;
}

}

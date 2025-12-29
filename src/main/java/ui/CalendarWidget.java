package src.main.java.ui;

import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import src.main.java.service.CalendarService;
import src.main.java.service.HolidayService;
import src.main.java.source.MockHolidaySource;


public class CalendarWidget {

    private final BorderPane root = new BorderPane();

    public CalendarWidget() {

        HolidayService holidayService =
                new HolidayService(
                        new MockHolidaySource()
                );

        CalendarService calendarService =
                new CalendarService(holidayService);

        GridPane grid = calendarService.buildThreeMonthView();
        root.setCenter(grid);
    }

    public BorderPane getView() {
        return root;
    }
}

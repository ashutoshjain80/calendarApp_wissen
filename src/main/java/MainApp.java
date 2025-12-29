package src.main.java;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import src.main.java.ui.CalendarWidget;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) {
        CalendarWidget widget = new CalendarWidget();
        Scene scene = new Scene(widget.getView(), 600, 400);

        stage.setTitle("Calendar Widget");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}

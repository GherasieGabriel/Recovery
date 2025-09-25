package sudoku.controller;
import javafx.stage.Stage;
import sudoku.view.StartView;

public class StartController {
    public StartController(Stage stage) {
        StartView view = new StartView();
        stage.setTitle("Select Difficulty");
        stage.setScene(view.createScene());
        stage.show();

        view.getStartButton().setOnAction(e -> {
            int empty = view.getSelectedEmptyCells();
            new GuiController(stage, empty);
        });
    }
}
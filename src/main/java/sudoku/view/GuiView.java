// src/main/java/sudoku/view/GuiView.java
// Description: A JavaFX-based GUI view for displaying and interacting with a Sudoku board.
package sudoku.view;

import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

public class GuiView {
    public static final int GRID_SIZE = 9;
    private static final int CELL_SIZE = 50;

    private final TextField[][] cells = new TextField[GRID_SIZE][GRID_SIZE];
    private final Button checkButton = new Button("Check");
    private final Button resetButton = new Button("Reset");
    private final Button solveButton = new Button("Solve");
    private final Button hintButton = new Button("Hint");
    private final Label messageLabel = new Label();
    private final Label timerLabel = new Label();
    private final VBox root;

    public GuiView() {
        // build a 9×9 grid of text fields
        GridPane grid = new GridPane();
        grid.setHgap(2);
        grid.setVgap(2);
        for (int r = 0; r < GRID_SIZE; r++) {
            for (int c = 0; c < GRID_SIZE; c++) {
                TextField tf = new TextField();
                tf.setPrefSize(CELL_SIZE, CELL_SIZE);
                tf.setAlignment(Pos.CENTER);
                cells[r][c] = tf;
                grid.add(tf, c, r);
            }
        }

        // stack buttons vertically
        VBox toolbar = new VBox(5, checkButton, resetButton, solveButton, hintButton);
        toolbar.setAlignment(Pos.CENTER);

        // combine grid, toolbar, and status label
        root = new VBox(10, grid, toolbar, messageLabel, timerLabel);
        root.setAlignment(Pos.CENTER);
    }

    public Parent getRoot() {
        return root;
    }

    public Scene createScene() {
        // set window size based on grid dimensions
        return new Scene(root, GRID_SIZE * CELL_SIZE + 20, GRID_SIZE * CELL_SIZE + 100);
    }

    // getters for controller to attach listeners
    public TextField[][] getCells() { return cells; }
    public Button getCheckButton() { return checkButton; }
    public Button getResetButton() { return resetButton; }
    public Button getSolveButton() { return solveButton; }
    public Button getHintButton() { return hintButton; }
    public Label getMessageLabel() { return messageLabel; }
    public Label getTimerLabel() { return timerLabel; }
}
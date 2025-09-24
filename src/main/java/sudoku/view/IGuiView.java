// src/main/java/sudoku/view/IGuiView.java
package sudoku.view;

import javafx.stage.Stage;
import sudoku.model.SudokuBoard;

public interface IGuiView{
    void display(Stage primaryStage, SudokuBoard board);
}

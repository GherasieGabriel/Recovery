// src/main/java/sudoku/view/ConsoleView.java
// Description: Implementation of the SudokuView interface that displays the Sudoku board in the console.
package sudoku.view;

import sudoku.model.SudokuBoard;

public class ConsoleView implements SudokuView {
    @Override
    public void display(SudokuBoard board) {
        System.out.println(board.toString());
    }
}
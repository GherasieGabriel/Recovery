package sudoku.view;

import sudoku.model.SudokuBoard;

public class ConsoleView implements SudokuView {
    @Override
    public void display(SudokuBoard board) {
        System.out.println(board.toString());
    }
}
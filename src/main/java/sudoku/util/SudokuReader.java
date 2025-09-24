// src/main/java/sudoku/util/SudokuReader.java
package sudoku.util;

import sudoku.model.SudokuBoard;

public interface SudokuReader {
    SudokuBoard read(SudokuBoard board);
    SudokuBoard readConsole(SudokuBoard board);
}
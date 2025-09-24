// src/main/java/sudoku/strategy/generator/GeneratorStrategy.java
package sudoku.strategy.generator;

import sudoku.model.SudokuBoard;

public interface GeneratorStrategy {
    boolean generate(SudokuBoard sudokuBoard, int emptyCells);
    boolean generateSudoku(SudokuBoard sudoku);
}
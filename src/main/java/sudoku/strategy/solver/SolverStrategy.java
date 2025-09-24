// src/sudoku/strategy/solver/SolverStrategy.java
package sudoku.strategy.solver;

import sudoku.model.SudokuBoard;

public interface SolverStrategy {
    void solve(SudokuBoard board);
    int countSolutions(SudokuBoard board);
}
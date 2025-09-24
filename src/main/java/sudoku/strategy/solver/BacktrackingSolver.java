// src/main/java/sudoku/strategy/solver/BacktrackingSolver.java
// Backtracking-based Sudoku solver implementation
package sudoku.strategy.solver;

import sudoku.util.SudokuChecker;
import sudoku.view.ConsoleView;
import sudoku.view.SudokuView;
import sudoku.model.SudokuBoard;

public class BacktrackingSolver implements SolverStrategy {
    private final SudokuChecker checker;
    private final SudokuView printer;

    /** core constructor */
    public BacktrackingSolver() {
        this(new SudokuChecker(), new ConsoleView());
    }
    /** constructor with custom checker and printer */
    BacktrackingSolver(SudokuChecker checker, SudokuView printer) {
        this.checker = checker;
        this.printer = printer;
    }


    @Override
    /** Solve the Sudoku puzzle using backtracking, displaying the process.*/
    public void solve(SudokuBoard board) {
        // show initial state
        printer.display(board);
        // find one solution (FIND_ONE mode)
        boolean found = backtrack(board, Mode.FIND_ONE, new SolutionCounter());
        if (!found) {
            System.out.println("No solution found.");
        } else {
            System.out.println("Solved board:");
            printer.display(board);
        }
    }

    @Override
    /** Count all possible solutions for the given Sudoku board. */
    public int countSolutions(SudokuBoard board) {
        // explore all possible solutions
        SolutionCounter counter = new SolutionCounter();
        backtrack(board, Mode.COUNT_ALL, counter);
        return counter.getCount();
    }
    // simple helper class to track solution count
    private enum Mode { FIND_ONE, COUNT_ALL }
    /** Simple mutable counter to track number of solutions found.Can be used in two modes. */
    private boolean backtrack(SudokuBoard board, Mode mode, SolutionCounter counter) {
        int cell = checker.nextOptimalEmptyCell(board);
        // if no empties, we either count or return success
        if (cell < 0) {
            if (mode == Mode.COUNT_ALL) counter.increment();
            return mode == Mode.FIND_ONE;
        }
        int r = cell / 9, c = cell % 9;
        for (int num : checker.getPossibleNumbers(board, r, c)) {
            if (!checker.isValid(board, r, c, num)) continue;
            board.set(r, c, num);
            // if we found solution and only need one, stop early
            if (backtrack(board, mode, counter) && mode == Mode.FIND_ONE) {
                return true;
            }
            // backtrack
            board.set(r, c, 0);
        }
        return false;
    }
}
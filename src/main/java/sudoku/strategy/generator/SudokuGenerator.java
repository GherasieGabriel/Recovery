// src/main/java/sudoku/strategy/generator/SudokuGenerator.java
// Sudoku puzzle generator ensuring unique solution
package sudoku.strategy.generator;

import sudoku.model.SudokuBoard;
import sudoku.strategy.solver.SolverStrategy;
import sudoku.util.SudokuChecker;
import sudoku.view.ConsoleView;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SudokuGenerator implements GeneratorStrategy {
    private final SolverStrategy solver = new sudoku.strategy.solver.BacktrackingSolver();
    private final SudokuChecker checker = new SudokuChecker();
    private final ConsoleView view = new ConsoleView();

    @Override
    public boolean generateSudoku(SudokuBoard sudoku) {
        // fill board completely using backtracking with random order
        int cell = checker.nextEmptyCell(sudoku);
        if (cell == -1) {
            // board is full; ensure unique solution
            return solver.countSolutions(sudoku) == 1;
        }
        int r = cell / 9, c = cell % 9;
        List<Integer> nums = new ArrayList<>();
        for (int i = 1; i <= 9; i++) nums.add(i);
        Collections.shuffle(nums);
        for (int num : nums) {
            if (!checker.isValid(sudoku, r, c, num)) continue;
            sudoku.set(r, c, num);
            if (generateSudoku(sudoku)) return true;
            sudoku.set(r, c, 0);
        }
        return false;
    }

    @Override
    public boolean generate(SudokuBoard sudoku, int emptyCells) {
        // build a complete valid board first
        if (!generateSudoku(sudoku)) return false;
        view.display(sudoku); // optionally show full board
        // remove cells until desired count, preserving unique solution
        List<int[]> positions = new ArrayList<>();
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                positions.add(new int[]{r, c});
            }
        }
        Collections.shuffle(positions);
        int removed = 0;
        for (int[] pos : positions) {
            if (removed >= emptyCells) break;
            int r = pos[0], c = pos[1], backup = sudoku.get(r, c);
            sudoku.set(r, c, 0);
            if (solver.countSolutions(sudoku) != 1) {
                // revert if uniqueness is lost
                sudoku.set(r, c, backup);
            } else {
                removed++;
            }
        }
        return true;
    }
}
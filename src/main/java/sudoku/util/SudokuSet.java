// src/main/java/sudoku/util/SudokuSet.java
// A utility class to manage possible states for a Sudoku cell
package sudoku.util;
import sudoku.model.SudokuBoard;
import java.util.HashSet;

public class SudokuSet {
    private final HashSet<Integer> possibleStates = new HashSet<>();

    public SudokuSet() {
        reset();
    }
    public void reset() {
        possibleStates.clear();
        for (int i = 1; i <= 9; i++) {
            possibleStates.add(i);
        }
    }
    public HashSet<Integer> getPossibleStates() {
        return possibleStates;
    }

    public boolean isEmpty() {
        return possibleStates.isEmpty();
    }
    public int size() {
        return possibleStates.size();
    }
    public void removeStates(SudokuBoard sudoku, int row, int col) { // Remove the possible states for a given cell

        // Remove numbers in the same row and column
        for (int i = 0; i < 9; i++) {
            possibleStates.remove(sudoku.get(row, i));
            possibleStates.remove(sudoku.get(i, col));
        }
        // Remove numbers in the same 3x3 box
        int boxRowStart = (row / 3) * 3;
        int boxColStart = (col / 3) * 3;
        for (int r = boxRowStart; r < boxRowStart + 3; r++) {
            for (int c = boxColStart; c < boxColStart + 3; c++) {
                possibleStates.remove(sudoku.get(r, c));
            }
        }
    }

    public void makeSet(SudokuBoard sudoku, int row, int col) {
        reset();
        removeStates(sudoku, row, col);
    }
}

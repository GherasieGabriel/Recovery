// src/sudoku/util/SudokuChecker.java
// A utility class for checking Sudoku board validity and finding next moves.
package sudoku.util;

import sudoku.model.SudokuBoard;
import java.util.Set;

public class SudokuChecker {
    /** Check if placing num at (row, col) is valid according to Sudoku rules */
    public boolean isValid(SudokuBoard sudoku, int row, int col, int num) {
        // row/col check
        for (int x = 0; x < 9; x++) {
            if (sudoku.get(row, x) == num || sudoku.get(x, col) == num) return false;
        }
        // 3×3 box check
        int boxRow = (row/3)*3, boxCol = (col/3)*3;
        for (int r = boxRow; r < boxRow+3; r++) {
            for (int c = boxCol; c < boxCol+3; c++) {
                if (sudoku.get(r, c) == num) return false;
            }
        }
        return true;
    }
    /** Check if the current board is valid against a solved board */
    public boolean boardIsValid(SudokuBoard sudoku , SudokuBoard solvedBoard) {
        for(int row = 0; row < 9; row++) {
            for(int col = 0; col < 9; col++) {
                int val = sudoku.get(row, col);
                if(val != 0 && val != solvedBoard.get(row, col)) return false;
            }
        }
        return true;
    }
    /** Find the next number in 'other' that is not yet placed in 'current' */
    public int nextNumber(SudokuBoard current, SudokuBoard other) {
        for(int r = 0; r < 9; r++) {
            for(int c = 0; c < 9; c++) {
                if(current.get(r, c) == 0 && other.get(r, c) != 0) {
                    return other.get(r, c);
                }
            }
        }
        return -1;
    }
    /** Find the next empty cell in the board; return -1 if full */
    public int nextEmptyCell(SudokuBoard sudoku) {
        for (int r=0; r<9; r++)
            for (int c=0; c<9; c++)
                if (sudoku.get(r,c)==0) return r*9 + c;
        return -1;
    }
    /** Find the next empty cell with the fewest possible candidates */
    public int nextOptimalEmptyCell(SudokuBoard sudoku) {
        SudokuSet[][] states = new SudokuSet[9][9];
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                states[r][c] = new SudokuSet();
                states[r][c].makeSet(sudoku, r, c);
            }
        }
        return nextOptimalEmptyCell(sudoku, states);
    }

    int nextOptimalEmptyCell(SudokuBoard sudoku, SudokuSet[][] states) {
        int row=-1, col=-1, min=10;
        for (int r=0; r<9; r++) {
            for (int c=0; c<9; c++) {
                if (sudoku.get(r,c)==0) {
                    int sz = states[r][c].size();
                    if (sz<min) { min=sz; row=r; col=c; }
                }
            }
        }
        return (row<0)? -1 : row*9 + col;
    }
    /** Get possible numbers for a cell at (row, col) */
    public Set<Integer> getPossibleNumbers(SudokuBoard sudoku, int row, int col) {
        SudokuSet set = new SudokuSet();
        set.makeSet(sudoku, row, col);
        return set.getPossibleStates();
    }
}
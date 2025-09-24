// src/sudoku/model/SudokuBoard.java
// Represents a 9x9 Sudoku board
package sudoku.model;

public class SudokuBoard {
    private final int[][] cells = new int[9][9];
    public void copy(SudokuBoard other) {
        for (int r = 0; r < 9; r++) {
            System.arraycopy(other.cells[r], 0, this.cells[r], 0, 9);
        }
    }
    public int get(int row, int col) {
        return cells[row][col];
    }

    public void set(int row, int col, int value) {
        cells[row][col] = value;
    }

    public void reset() {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                cells[r][c] = 0;
            }
        }
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int r = 0; r < 9; r++) {
            if (r % 3 == 0 && r != 0) {
                sb.append("------+-------+------\n");
            }
            for (int c = 0; c < 9; c++) {
                if (c % 3 == 0 && c != 0) {
                    sb.append("| ");
                }
                int v = get(r, c);
                sb.append(v == 0 ? ". " : v + " ");
            }
            sb.append('\n');
        }
        return sb.toString();
    }
    @Override
    public boolean equals(Object obj) {
        if(!(obj instanceof SudokuBoard)) return false;
        SudokuBoard other = (SudokuBoard) obj;
        for(int r = 0; r < 9; r++) {
            for(int c = 0; c < 9; c++) {
                if(this.get(r, c) != other.get(r, c)) return false;
            }
        }
        return true;
    }
}
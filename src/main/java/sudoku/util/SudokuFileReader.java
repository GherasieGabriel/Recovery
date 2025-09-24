// src/main/java/sudoku/util/SudokuFileReader.java
// A utility class to read Sudoku puzzles from a file or console input.
package sudoku.util;

import sudoku.model.SudokuBoard;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Scanner;

public class SudokuFileReader implements SudokuReader {
    @Override
    // Reads a Sudoku puzzle from a file named "sudoku.txt" in the resources folder.
    public SudokuBoard read(SudokuBoard board) {
        try (var in = getClass().getClassLoader().getResourceAsStream("sudoku.txt");
             var reader = new BufferedReader(new InputStreamReader(in));
             var sc = new Scanner(reader)) {
            int row = 0;
            while (sc.hasNextLine() && row < 9) {
                String line = sc.nextLine().trim();
                if (line.isEmpty() || line.contains("-")) continue;
                String[] tokens = line.split("\\s+");
                for (int col = 0; col < tokens.length; col++) {
                    String t = tokens[col];
                    if (".".equals(t)) board.set(row, col, 0);
                    else if (t.matches("\\d")) board.set(row, col, Integer.parseInt(t));
                }
                row++;
            }
        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        return board;
    }

    @Override
    // Reads a Sudoku puzzle from console input.
    public SudokuBoard readConsole(SudokuBoard board) {
        try (var sc = new Scanner(System.in)) {
            System.out.println("Enter puzzle (use '.' for empty). Type 'end' to finish:");
            int row = 0;
            while (row < 9 && sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                if ("end".equalsIgnoreCase(line) || line.isEmpty() || line.contains("-")) continue;
                String[] tokens = line.split("\\s+");
                for (int col = 0; col < tokens.length; col++) {
                    String t = tokens[col];
                    if (".".equals(t)) board.set(row, col, 0);
                    else if (t.matches("\\d")) board.set(row, col, Integer.parseInt(t));
                }
                row++;
            }
        }
        return board;
    }
}
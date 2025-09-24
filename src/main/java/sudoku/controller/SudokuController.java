// src/main/java/sudoku/controller/SudokuController.java
// Main controller for console-based Sudoku application
package sudoku.controller;

import sudoku.model.SudokuBoard;
import sudoku.strategy.generator.GeneratorStrategy;
import sudoku.strategy.generator.SudokuGenerator;
import sudoku.strategy.solver.SolverStrategy;
import sudoku.strategy.solver.BacktrackingSolver;
import sudoku.util.SudokuFileReader;

import java.util.Scanner;

public class SudokuController {
    // core solver and puzzle generator
    private final SolverStrategy solver;
    private final GeneratorStrategy generator;
    private final SudokuFileReader fileReader = new SudokuFileReader();

    public SudokuController() {
        solver    = new BacktrackingSolver();
        generator = new SudokuGenerator();
    }
    /** Start the console-based Sudoku application */
    public void start() {
        System.out.println("Choose:\n a) generate a pseudorandom puzzle\n b) solve a file puzzle\n c) input one yourself");
        try (Scanner sc = new Scanner(System.in)) {
            String choice = sc.nextLine().trim().toLowerCase();
            switch (choice) {
                case "a" -> generateAndSolve();
                case "b" -> {
                    // load from classpath resource then solve
                    SudokuBoard fromFile = fileReader.read(new SudokuBoard());
                    solver.solve(fromFile);
                }
                case "c" -> {
                    // let user type in a puzzle manually
                    SudokuBoard fromConsole = fileReader.readConsole(new SudokuBoard());
                    solver.solve(fromConsole);
                }
                default -> System.out.println("Invalid choice. Enter 'a', 'b', or 'c'.");
            }
        }
    }
    /** Generate a random Sudoku puzzle with user-specified number of empty cells, then solve it. */
    private void generateAndSolve() {
        SudokuBoard board = new SudokuBoard();
        System.out.print("Enter number of empty cells (0–81): ");
        int empties;
        try (Scanner sc = new Scanner(System.in)) {
            empties = Integer.parseInt(sc.nextLine().trim());
            if (empties < 0 || empties > 81) {
                System.out.println("Must be between 0 and 81.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid number.");
            return;
        }

        // attempt to build a puzzle with unique solution
        if (!generator.generate(board, empties)) {
            System.out.println("Failed to generate a Sudoku puzzle."); // should not happen
            return;
        }
        solver.solve(board);
    }
}
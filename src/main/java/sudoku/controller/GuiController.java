// src/main/java/sudoku/controller/GuiController.java
// Controller for the JavaFX GUI version of the Sudoku application
package sudoku.controller;

import javafx.application.Platform;
import javafx.stage.Stage;
import sudoku.model.SudokuBoard;
import sudoku.strategy.generator.GeneratorStrategy;
import sudoku.strategy.generator.SudokuGenerator;
import sudoku.strategy.solver.BacktrackingSolver;
import sudoku.strategy.solver.SolverStrategy;
import sudoku.util.SudokuChecker;
import sudoku.view.GuiView;
import javafx.scene.control.TextField;

public class GuiController {
    private final SudokuBoard board = new SudokuBoard();
    private final SudokuBoard solvedBoard = new SudokuBoard();
    private final SolverStrategy solver;
    private final GeneratorStrategy generator;
    private final SudokuChecker checker = new SudokuChecker();
    private final GuiView view;
    private final int emptyCells;
    /** Create controller with specified number of empty cells in puzzle */
    public GuiController(Stage stage, int emptyCells) {
        this.emptyCells = emptyCells;
        // initialize solver and generator implementations
        solver    = new BacktrackingSolver();
        generator = new SudokuGenerator();
        view      = new GuiView();
        init(stage);
    }
    // set up event handlers and show the GUI
    private void init(Stage stage) {
        wireCellListeners();
        wireButtonActions();
        resetPuzzle(); // create initial board
        stage.setTitle("Sudoku");
        stage.setScene(view.createScene());
        stage.show();
    }
    /** Set up listeners on each cell to update model on user input. */
    private void wireCellListeners() {
        TextField[][] cells = view.getCells();
        // update model when user types a digit
        for (int r = 0; r < GuiView.GRID_SIZE; r++) {
            for (int c = 0; c < GuiView.GRID_SIZE; c++) {
                final int row = r, col = c;
                cells[r][c].textProperty().addListener((obs, oldV, newV) -> {
                    if (newV.matches("\\d?")) {
                        board.set(row, col, newV.isEmpty() ? 0 : Integer.parseInt(newV));
                    } else {
                        cells[row][col].setText(oldV);
                    }
                    view.getMessageLabel().setText("");
                });
            }
        }
    }
    /** Set up button actions for Check, Reset, Solve, and Hint. */
    private void wireButtonActions() {
        view.getCheckButton().setOnAction(e -> {
            // validate current entries against solved template
            boolean valid   = checker.boardIsValid(board, solvedBoard);
            boolean solved  = board.equals(solvedBoard);
            view.getMessageLabel().setText(valid ? "Board is valid" : "Board is invalid");
            if (solved) {
                view.getMessageLabel().setText("Congratulations! You solved the puzzle!");
            }
        });

        view.getResetButton().setOnAction(e -> resetPuzzle());

        view.getSolveButton().setOnAction(e -> {
            // fill in all missing cells from the solved copy
            board.copy(solvedBoard);
            updateView();
            view.getMessageLabel().setText("");
        });

        view.getHintButton().setOnAction(e -> {
            // reveal one next correct number
            int next = checker.nextNumber(board, solvedBoard);
            if (next < 0) {
                view.getMessageLabel().setText("No hints available");
            } else {
                applyHint(next);
                updateView();
                view.getMessageLabel().setText("Hint applied: " + next);
            }
        });
    }
    /** Generate a fresh puzzle and pre-solve it in memory. */
    private void resetPuzzle() {
        // create fresh puzzle and pre-solve it in memory
        generator.generate(board, emptyCells);
        solvedBoard.copy(board);
        solver.solve(solvedBoard);
        updateView();
        view.getMessageLabel().setText("");
    }
    /** Fill in the first empty cell that matches the given value. */
    private void applyHint(int value) {
        // find first empty spot in board matching the solved value
        for (int r = 0; r < GuiView.GRID_SIZE; r++) {
            for (int c = 0; c < GuiView.GRID_SIZE; c++) {
                if (board.get(r, c) == 0 && solvedBoard.get(r, c) == value) {
                    board.set(r, c, value);
                    return;
                }
            }
        }
    }
    /** Update the GUI cells to reflect the current board state. */
    private void updateView() {
        // schedule UI update on JavaFX thread
        Platform.runLater(() -> {
            TextField[][] cells = view.getCells();
            for (int r = 0; r < GuiView.GRID_SIZE; r++) {
                for (int c = 0; c < GuiView.GRID_SIZE; c++) {
                    int v = board.get(r, c);
                    cells[r][c].setText(v == 0 ? "" : String.valueOf(v));
                }
            }
        });
    }
}
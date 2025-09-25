// src/main/java/sudoku/controller/GuiController.java
// Controller for the Sudoku GUI application.
package sudoku.controller;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.util.Duration;
import sudoku.model.SudokuBoard;
import sudoku.strategy.generator.GeneratorStrategy;
import sudoku.strategy.generator.SudokuGenerator;
import sudoku.strategy.solver.BacktrackingSolver;
import sudoku.strategy.solver.SolverStrategy;
import sudoku.util.SudokuChecker;
import sudoku.view.GuiView;

import java.util.HashSet;
import java.util.Set;

public class GuiController {
    private static final String STYLE_INCORRECT = "-fx-background-color: lightcoral;";
    private static final String STYLE_PREFILLED = "-fx-background-color: lightgray;";

    private final SudokuBoard board = new SudokuBoard();
    private final SudokuBoard solvedBoard = new SudokuBoard();
    private final SolverStrategy solver = new BacktrackingSolver();
    private final GeneratorStrategy generator = new SudokuGenerator();
    private final SudokuChecker checker = new SudokuChecker();
    private final GuiView view = new GuiView();

    private final Set<CellPos> incorrectCells = new HashSet<>();
    private boolean[][] prefilled;
    private long startTime;
    private Timeline timer;

    record CellPos(int row, int col) { }

    public GuiController(Stage stage, int emptyCells) {
        init(stage, emptyCells);
    }
    /**Initialize the GUI controller, set up event handlers, and start a new puzzle */
    private void init(Stage stage, int emptyCells) {
        prefilled = new boolean[GuiView.GRID_SIZE][GuiView.GRID_SIZE];
        wireCellListeners();
        wireButtonActions(stage, emptyCells);
        resetPuzzle(emptyCells);
        initTimer();

        stage.setTitle("Sudoku");
        stage.setScene(view.createScene());
        stage.setOnCloseRequest(e -> timer.stop());
        stage.show();
    }
    // Initialize and start the timer to track elapsed time
    private void initTimer() {
        timer = new Timeline(new KeyFrame(Duration.seconds(1), e -> updateTime()));
        timer.setCycleCount(Timeline.INDEFINITE);
        timer.play();
    }
    // Update the elapsed time display
    private void updateTime() {
        long elapsed = (System.currentTimeMillis() - startTime) / 1000;
        Platform.runLater(() -> view.getTimerLabel().setText("Time: " + elapsed + "s"));
    }
    /** Set up listeners for cell text changes to update the board model */
    private void wireCellListeners() {
        TextField[][] cells = view.getCells();
        for (int r = 0; r < GuiView.GRID_SIZE; r++) {
            for (int c = 0; c < GuiView.GRID_SIZE; c++) {
                final int row = r, col = c;
                cells[r][c].textProperty().addListener((obs, oldVal, newVal) -> {
                    if (prefilled[row][col]) return;
                    if (newVal.matches("\\d?")) {
                        board.set(row, col, newVal.isBlank() ? 0 : Integer.parseInt(newVal));
                        resetCellsColor();
                    } else {
                        cells[row][col].setText(oldVal);
                    }
                    view.getMessageLabel().setText("");
                });
            }
        }
    }
    /** Set up button actions for checking, resetting, solving, and hinting */
    private void wireButtonActions(Stage stage, int emptyCells) {
        view.getCheckButton().setOnAction(e -> {
            resetCellsColor();
            boolean valid = checker.boardIsValid(board, solvedBoard);
            boolean solved = board.equals(solvedBoard);
            if (solved) {
                view.getMessageLabel().setText("Congratulations! You solved the puzzle!");
            } else if (valid) {
                view.getMessageLabel().setText("Board is valid");
            } else {
                view.getMessageLabel().setText("Board is invalid");
                highlightIncorrectCells();
            }
        });

        view.getResetButton().setOnAction(e -> resetPuzzle(emptyCells));

        view.getSolveButton().setOnAction(e -> {
            board.copy(solvedBoard);
            updateView();
            view.getMessageLabel().setText("");
        });

        view.getHintButton().setOnAction(e -> {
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
    // Generate a new puzzle and reset the timer
    private void resetPuzzle(int emptyCells) {
        generator.generate(board, emptyCells);
        solvedBoard.copy(board);
        solver.solve(solvedBoard);
        startTime = System.currentTimeMillis();
        if (timer != null) timer.playFromStart();
        setupPrefilled();
        updateView();
        view.getMessageLabel().setText("");
    }
    // Mark prefilled cells as non-editable and style them
    private void setupPrefilled() {
        TextField[][] cells = view.getCells();
        incorrectCells.clear();
        for (int r = 0; r < GuiView.GRID_SIZE; r++) {
            for (int c = 0; c < GuiView.GRID_SIZE; c++) {
                boolean isPrefill = board.get(r, c) != 0;
                prefilled[r][c] = isPrefill;
                cells[r][c].setEditable(!isPrefill);
                cells[r][c].setStyle(isPrefill ? STYLE_PREFILLED : "");
            }
        }
    }
    // Highlight cells that contain incorrect values
    private void highlightIncorrectCells() {
        TextField[][] cells = view.getCells();
        for (int r = 0; r < GuiView.GRID_SIZE; r++) {
            for (int c = 0; c < GuiView.GRID_SIZE; c++) {
                if (board.get(r, c) != 0 && board.get(r, c) != solvedBoard.get(r, c)) {
                    cells[r][c].setStyle(STYLE_INCORRECT);
                    incorrectCells.add(new CellPos(r, c));
                }
            }
        }
    }
    // Apply a hint by filling in one correct cell with the given value
    private void applyHint(int value) {
        TextField[][] cells = view.getCells();
        for (int r = 0; r < GuiView.GRID_SIZE; r++) {
            for (int c = 0; c < GuiView.GRID_SIZE; c++) {
                if (board.get(r, c) == 0 && solvedBoard.get(r, c) == value) {
                    board.set(r, c, value);
                    cells[r][c].setEditable(false);
                    cells[r][c].setStyle(STYLE_PREFILLED);
                    return;
                }
            }
        }
    }
    // Clear incorrect cell highlights
    private void resetCellsColor() {
        TextField[][] cells = view.getCells();
        for (CellPos p : incorrectCells) {
            cells[p.row()][p.col()].setStyle("");
        }
        incorrectCells.clear();
    }
    // Update the GUI to reflect the current board state
    private void updateView() {
        Platform.runLater(() -> {
            TextField[][] cells = view.getCells();
            for (int r = 0; r < GuiView.GRID_SIZE; r++) {
                for (int c = 0; c < GuiView.GRID_SIZE; c++) {
                    int v = board.get(r, c);
                    cells[r][c].setText(v == 0 ? "" : String.valueOf(v));
                }
            }
        });
        updateTime();
    }
}
// src/main/java/sudoku/app/Main.java
package sudoku.app;

import javafx.application.Application;
import javafx.stage.Stage;
import sudoku.controller.GuiController;
import sudoku.controller.SudokuController;

import java.util.Scanner;

public class Main extends Application {
    // how many cells should be empty when generating a new GUI puzzle
    private static int emptyCells = 40;

    public static void main(String[] args) {
        System.out.println("Choose mode:\n1) Console solver\n2) GUI solver");
        String mode = new Scanner(System.in).nextLine().trim();
        if ("1".equals(mode)) {
            // run the console-based workflow
            new SudokuController().start();
        } else if ("2".equals(mode)) {
            // ask user how many cells to hide before launching the JavaFX app
            System.out.print("Enter number of empty cells (0–81): ");
            try {
                int n = Integer.parseInt(new Scanner(System.in).nextLine().trim());
                if (n >= 0 && n <= 81) {
                    emptyCells = n;
                }
            } catch (NumberFormatException ignored) {
                // invalid input; keep default
            }
            // start JavaFX lifecycle
            launch(args);
        } else {
            System.out.println("Invalid choice.");
        }
    }

    @Override
    public void start(Stage primaryStage) {
        // hand control over to the GUI controller
        new GuiController(primaryStage, emptyCells);
    }
}
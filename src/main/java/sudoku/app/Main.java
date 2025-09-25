// src/main/java/sudoku/app/Main.java
package sudoku.app;

import javafx.application.Application;
import javafx.stage.Stage;
import sudoku.controller.StartController;
import sudoku.controller.SudokuController;

import java.util.Scanner;

public class Main extends Application {
    // how many cells should be empty when generating a new GUI puzzle
    private static int emptyCells = 40;

    public static void main(String[] args) {
        System.out.println("Choose mode:\n1) Console solver\n2) GUI solver");
        String mode = new Scanner(System.in).nextLine().trim();
        while(true)
        {
            if (mode.equals("1")) {
                // start console-based Sudoku application
                new SudokuController().start();
                break;
            } else if (mode.equals("2")) {
                // launch JavaFX GUI application
                launch(args);
                break;
            } else {
                System.out.println("Invalid choice. Enter '1' or '2'.");
                mode = new Scanner(System.in).nextLine().trim();
            }
        }

    }

    @Override
    public void start(Stage primaryStage) {
        // hand control over to the GUI controller
        new StartController(primaryStage);
    }
}
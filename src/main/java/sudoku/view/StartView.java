// src/main/java/sudoku/view/StartView.java
// Description: A JavaFX view for starting a new Sudoku game, allowing the user
// to select difficulty or enter a custom number of empty cells.
package sudoku.view;

import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

public class StartView {
    private final RadioButton easy = new RadioButton("Easy");
    private final RadioButton medium = new RadioButton("Medium");
    private final RadioButton hard = new RadioButton("Hard");
    private final TextField emptyCellsField = new TextField();
    private final Button startButton = new Button("Start");
    private final Label emptyCellsLabel = new Label("Or enter number of empty cells:");
    private final VBox root;

    public StartView() {
        ToggleGroup group = new ToggleGroup();
        easy.setToggleGroup(group);
        medium.setToggleGroup(group);
        hard.setToggleGroup(group);
        easy.setSelected(true);

        root = new VBox(10, easy, medium, hard,emptyCellsLabel,emptyCellsField, startButton);
        root.setAlignment(Pos.CENTER);
    }

    public Parent getRoot() { return root; }
    public Scene createScene() {
        return new Scene(root, 200, 200);
    }
    public Button getStartButton() { return startButton; }
    public int getSelectedEmptyCells() {
        if (medium.isSelected()) return 40;
        if (hard.isSelected())   return 50;
        if(!emptyCellsField.getText().isEmpty()){
            try{
                int val = Integer.parseInt(emptyCellsField.getText());
                if(val>=0 && val<=81) return val;
            }catch (NumberFormatException e){
                return 30; // easy
            }
        }
        return 30; // easy
    }
    public TextField getEmptyCellsField() { return emptyCellsField; }
}
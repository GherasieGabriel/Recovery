// src/main/java/sudoku/strategy/solver/SolutionCounter.java
// A simple class to count the number of solutions found during Sudoku solving.
package sudoku.strategy.solver;

public class SolutionCounter {
    private int count = 0;
    public void increment() { count++; }
    public int getCount() { return count; }
}
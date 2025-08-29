package sudoku.game.model;

public class SudokuCell {
    private int value;
    private final boolean fixed;

    public SudokuCell(int value, boolean fixed) {
        this.value = value;
        this.fixed = fixed;
    }

    public int getValue() { return value; }
    public void setValue(int value) { if (!fixed) this.value = value; }
    public boolean isFixed() { return fixed; }
}

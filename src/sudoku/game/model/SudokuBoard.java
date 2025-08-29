package sudoku.game.model;

import java.util.Random;

public class SudokuBoard {

    private final SudokuCell[][] board = new SudokuCell[9][9];
    private final Random rand = new Random();

    public SudokuBoard() {
        generatePuzzle();
    }

    public void generatePuzzle() {
        int[][] fullBoard = new int[9][9];
        fillBoard(fullBoard, 0, 0);

        int clues = 30 + rand.nextInt(6); // 30–35 células preenchidas
        for (int r = 0; r < 9; r++)
            for (int c = 0; c < 9; c++)
                board[r][c] = new SudokuCell(0, false);

        int filled = 0;
        while (filled < clues) {
            int r = rand.nextInt(9);
            int c = rand.nextInt(9);
            if (board[r][c].getValue() == 0) {
                board[r][c] = new SudokuCell(fullBoard[r][c], true);
                filled++;
            }
        }
    }

    private boolean fillBoard(int[][] b, int row, int col) {
        if (row == 9) return true;
        int nextRow = (col == 8) ? row + 1 : row;
        int nextCol = (col + 1) % 9;

        int[] numbers = new int[9];
        for (int i = 0; i < 9; i++) numbers[i] = i + 1;
        shuffleArray(numbers);

        for (int num : numbers) {
            if (isSafe(b, row, col, num)) {
                b[row][col] = num;
                if (fillBoard(b, nextRow, nextCol)) return true;
                b[row][col] = 0;
            }
        }
        return false;
    }

    private boolean isSafe(int[][] b, int row, int col, int num) {
        for (int i = 0; i < 9; i++) {
            if (b[row][i] == num) return false;
            if (b[i][col] == num) return false;
        }
        int sr = (row / 3) * 3, sc = (col / 3) * 3;
        for (int r = sr; r < sr + 3; r++)
            for (int c = sc; c < sc + 3; c++)
                if (b[r][c] == num) return false;
        return true;
    }

    private void shuffleArray(int[] arr) {
        for (int i = arr.length - 1; i > 0; i--) {
            int j = rand.nextInt(i + 1);
            int tmp = arr[i];
            arr[i] = arr[j];
            arr[j] = tmp;
        }
    }

    public int get(int row, int col) { return board[row][col].getValue(); }

    public boolean setCellValue(int row, int col, int value) {
        if (!inRange(row, col) || board[row][col].isFixed() || value < 0 || value > 9) return false;
        board[row][col].setValue(value);
        return true;
    }

    public boolean isFixed(int row, int col) { return inRange(row, col) && board[row][col].isFixed(); }

    public void clearUserInputs() {
        for (int r = 0; r < 9; r++)
            for (int c = 0; c < 9; c++)
                if (!board[r][c].isFixed()) board[r][c].setValue(0);
    }

    public boolean isComplete() {
        for (int r = 0; r < 9; r++)
            for (int c = 0; c < 9; c++)
                if (board[r][c].getValue() == 0) return false;
        return true;
    }

    private boolean inRange(int r, int c) { return r >= 0 && r < 9 && c >= 0 && c < 9; }

    public boolean isValidMove(int row, int col, int value) {
        if (!inRange(row, col) || value < 1 || value > 9) return false;
        for (int c = 0; c < 9; c++) if (c != col && board[row][c].getValue() == value) return false;
        for (int r = 0; r < 9; r++) if (r != row && board[r][col].getValue() == value) return false;
        int sr = (row / 3) * 3, sc = (col / 3) * 3;
        for (int r = sr; r < sr + 3; r++)
            for (int c = sc; c < sc + 3; c++)
                if ((r != row || c != col) && board[r][c].getValue() == value) return false;
        return true;
    }

    public boolean hasConflicts() {
        // linhas
        for (int r = 0; r < 9; r++) {
            boolean[] seen = new boolean[10];
            for (int c = 0; c < 9; c++) {
                int v = board[r][c].getValue();
                if (v != 0) if (seen[v]) return true; else seen[v] = true;
            }
        }
        // colunas
        for (int c = 0; c < 9; c++) {
            boolean[] seen = new boolean[10];
            for (int r = 0; r < 9; r++) {
                int v = board[r][c].getValue();
                if (v != 0) if (seen[v]) return true; else seen[v] = true;
            }
        }
        // blocos 3x3
        for (int br = 0; br < 9; br += 3)
            for (int bc = 0; bc < 9; bc += 3) {
                boolean[] seen = new boolean[10];
                for (int r = br; r < br + 3; r++)
                    for (int c = bc; c < bc + 3; c++) {
                        int v = board[r][c].getValue();
                        if (v != 0) if (seen[v]) return true; else seen[v] = true;
                    }
            }
        return false;
    }
}

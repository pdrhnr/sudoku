package sudoku.game.controller;

import sudoku.game.model.SudokuBoard;
import sudoku.game.view.SudokuFrame;

import javax.swing.*;

public class SudokuApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SudokuBoard board = new SudokuBoard();
            SudokuFrame frame = new SudokuFrame(board);
            frame.setVisible(true);
        });
    }
}

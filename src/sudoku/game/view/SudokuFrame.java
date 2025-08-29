package sudoku.game.view;

import sudoku.game.model.SudokuBoard;

import javax.swing.*;
import java.awt.*;

public class SudokuFrame extends JFrame {

    private final SudokuBoard board;
    private final SudokuGridPanel gridPanel;

    public SudokuFrame(SudokuBoard board) {
        this.board = board;
        this.gridPanel = new SudokuGridPanel(board);

        setTitle("Sudoku Game");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        add(gridPanel, BorderLayout.CENTER);
        setJMenuBar(createMenuBar());
        pack();
        setLocationRelativeTo(null);
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Opções");

        JMenuItem newGame = new JMenuItem("Novo Jogo");
        newGame.addActionListener(e -> {
            board.generatePuzzle();
            gridPanel.repaint();
        });

        JMenuItem status = new JMenuItem("Status");
        status.addActionListener(e -> {
            String st = board.isComplete() ? "Completo" : "Incompleto";
            String errs = board.hasConflicts() ? "com erros" : "sem erros";
            JOptionPane.showMessageDialog(this, "Status: " + st + " — " + errs);
        });

        JMenuItem clear = new JMenuItem("Limpar jogadas");
        clear.addActionListener(e -> {
            board.clearUserInputs();
            gridPanel.repaint();
        });

        JMenuItem exit = new JMenuItem("Sair");
        exit.addActionListener(e -> System.exit(0));

        menu.add(newGame);
        menu.add(status);
        menu.add(clear);
        menu.addSeparator();
        menu.add(exit);

        menuBar.add(menu);
        return menuBar;
    }
}

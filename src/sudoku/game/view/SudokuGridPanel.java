package sudoku.game.view;

import sudoku.game.model.SudokuBoard;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SudokuGridPanel extends JPanel {

    private final SudokuBoard board;
    private int selectedRow = -1;
    private int selectedCol = -1;

    public SudokuGridPanel(SudokuBoard board) {
        this.board = board;
        setPreferredSize(new Dimension(450, 450));
        setFocusable(true);

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int size = Math.min(getWidth(), getHeight());
                int cellSize = size / 9;
                selectedRow = e.getY() / cellSize;
                selectedCol = e.getX() / cellSize;

                if (selectedRow < 0 || selectedRow > 8) selectedRow = -1;
                if (selectedCol < 0 || selectedCol > 8) selectedCol = -1;
                repaint();
                requestFocusInWindow();
            }
        });

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (selectedRow == -1 || selectedCol == -1) return;
                if (board.isFixed(selectedRow, selectedCol)) return;

                int key = e.getKeyCode();
                if (key >= KeyEvent.VK_1 && key <= KeyEvent.VK_9) {
                    int value = key - KeyEvent.VK_0;
                    if (board.isValidMove(selectedRow, selectedCol, value)) {
                        board.setCellValue(selectedRow, selectedCol, value);
                    } else {
                        JOptionPane.showMessageDialog(SudokuGridPanel.this,
                                "Jogada inválida: já existe este número na linha, coluna ou bloco 3x3.",
                                "Aviso", JOptionPane.WARNING_MESSAGE);
                    }
                } else if (key == KeyEvent.VK_BACK_SPACE || key == KeyEvent.VK_DELETE) {
                    board.setCellValue(selectedRow, selectedCol, 0);
                }

                repaint();

                if (board.isComplete()) {
                    if (!board.hasConflicts()) {
                        JOptionPane.showMessageDialog(SudokuGridPanel.this,
                                "Parabéns! Sudoku corretamente preenchido.",
                                "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                    } else {
                        JOptionPane.showMessageDialog(SudokuGridPanel.this,
                                "Tabuleiro completo, mas há conflitos (erros).",
                                "Aviso", JOptionPane.WARNING_MESSAGE);
                    }
                }
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int size = Math.min(getWidth(), getHeight());
        int cellSize = size / 9;

        g.setColor(Color.WHITE);
        g.fillRect(0, 0, size, size);

        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                int x = c * cellSize;
                int y = r * cellSize;

                if (r == selectedRow && c == selectedCol) {
                    g.setColor(new Color(200, 200, 255));
                    g.fillRect(x, y, cellSize, cellSize);
                }

                int value = board.get(r, c);
                if (value != 0) {
                    g.setFont(new Font("SansSerif", Font.BOLD, cellSize / 2));
                    g.setColor(board.isFixed(r, c) ? Color.BLUE.darker() : Color.BLACK);
                    FontMetrics fm = g.getFontMetrics();
                    String s = String.valueOf(value);
                    int tx = x + (cellSize - fm.stringWidth(s)) / 2;
                    int ty = y + (cellSize - fm.getHeight()) / 2 + fm.getAscent();
                    g.drawString(s, tx, ty);
                }

                g.setColor(Color.LIGHT_GRAY);
                g.drawRect(x, y, cellSize, cellSize);
            }
        }

        Graphics2D g2 = (Graphics2D) g;
        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(3));
        for (int i = 0; i <= 9; i++) {
            if (i % 3 == 0) {
                int pos = i * cellSize;
                g2.drawLine(0, pos, cellSize * 9, pos);
                g2.drawLine(pos, 0, pos, cellSize * 9);
            }
        }
    }
}

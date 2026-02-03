import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TicTacToeGUI extends JFrame {
    private JButton[][] buttons = new JButton[3][3];
    private JLabel statusLabel;
    private char currentPlayer = 'X';
    private boolean gameWon = false;
    private int moveCount = 0;
    private char[][] board = new char[3][3];

    public TicTacToeGUI() {
        initializeBoard();
        setTitle("Tic Tac Toe GUI");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel boardPanel = new JPanel(new GridLayout(3, 3, 5, 5));
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j] = new JButton("");
                buttons[i][j].setFont(new Font("Arial", Font.BOLD, 60));
                buttons[i][j].setFocusPainted(false);
                buttons[i][j].addActionListener(new GameListener(i, j));
                boardPanel.add(buttons[i][j]);
            }
        }

        statusLabel = new JLabel("Player " + currentPlayer + "'s turn", JLabel.CENTER);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 20));

        JButton resetButton = new JButton("Reset Game");
        resetButton.addActionListener(e -> resetGame());

        JPanel southPanel = new JPanel(new BorderLayout());
        southPanel.add(statusLabel, BorderLayout.CENTER);
        southPanel.add(resetButton, BorderLayout.SOUTH);

        add(boardPanel, BorderLayout.CENTER);
        add(southPanel, BorderLayout.SOUTH);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }
    }

    private boolean checkWin(char player) {
        // Rows, columns, diagonals
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player && board[i][1] == player && board[i][2] == player) return true;
            if (board[0][i] == player && board[1][i] == player && board[2][i] == player) return true;
        }
        if (board[0][0] == player && board[1][1] == player && board[2][2] == player) return true;
        if (board[0][2] == player && board[1][1] == player && board[2][0] == player) return true;
        return false;
    }

    private boolean isDraw() {
        return moveCount == 9;
    }

    private void resetGame() {
        initializeBoard();
        currentPlayer = 'X';
        gameWon = false;
        moveCount = 0;
        statusLabel.setText("Player " + currentPlayer + "'s turn");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                buttons[i][j].setText("");
                buttons[i][j].setEnabled(true);
                buttons[i][j].setBackground(null);
            }
        }
    }

    class GameListener implements ActionListener {
        private int row, col;

        public GameListener(int row, int col) {
            this.row = row;
            this.col = col;
        }

        public void actionPerformed(ActionEvent e) {
            if (gameWon || !buttons[row][col].getText().isEmpty()) return;

            board[row][col] = currentPlayer;
            buttons[row][col].setText(String.valueOf(currentPlayer));
            buttons[row][col].setEnabled(false);

            if (checkWin(currentPlayer)) {
                gameWon = true;
                statusLabel.setText("Player " + currentPlayer + " wins!");
                highlightWin(row, col);
            } else if (isDraw()) {
                statusLabel.setText("It's a draw!");
            } else {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
                statusLabel.setText("Player " + currentPlayer + "'s turn");
            }
            moveCount++;
        }
    }

    private void highlightWin(int winRow, int winCol) {
        // Simple highlight: color winning player's buttons (expand for full lines if needed)
        Color color = (currentPlayer == 'X') ? Color.BLUE : Color.RED;
        buttons[winRow][winCol].setBackground(color);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TicTacToeGUI());
    }
}

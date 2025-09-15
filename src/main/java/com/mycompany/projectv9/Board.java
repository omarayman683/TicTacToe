package com.mycompany.projectv9;

import javax.swing.*;
import java.awt.*;

public class Board extends JPanel {
    private Cell[][] cells;
    private Player player1;
    private Player player2;
    private Player currentPlayer;
    private Score score;
    private GameBoard gameBoard; // Reference to GameBoard
    private PlayMusic playMusic; // Instance of PlayMusic

    public Board(Player player1, Player player2, Score score, GameBoard gameBoard) {
        this.player1 = player1;
        this.player2 = player2;
        this.currentPlayer = player1;
        this.score = score;
        this.gameBoard = gameBoard; // Store the reference to GameBoard
        this.playMusic = new PlayMusic(); // Initialize PlayMusic
        cells = new Cell[3][3];
        setLayout(new GridLayout(3, 3));
        initializeCells();
    }

    private void initializeCells() {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                cells[row][col] = new Cell(row, col);
                cells[row][col].setBackground(new Color(254, 247, 242)); // Set cell background to black
                cells[row][col].setForeground(new Color(0, 29, 84)); // Set text color to white initially
                cells[row][col].setFont(new Font("Arial", Font.BOLD, 60));
                cells[row][col].setFocusPainted(false);
                cells[row][col].addActionListener(e -> handleCellClick((Cell) e.getSource()));
                add(cells[row][col]);
            }
        }
    }

    private void handleCellClick(Cell cell) {
        if (cell.isEmpty()) {
            cell.setPiece(currentPlayer.getPiece());
            if (currentPlayer.getPiece().equals("X")) {
                cell.setForeground(new Color(0, 29, 84)); // Set color for X
            } else {
                cell.setForeground(new Color(0, 29, 84)); // Set color for O
            }
            cell.repaint(); // Repaint the cell to show the new color

            if (checkWin()) {
                playWinningMusic(); // Play music on win
                JOptionPane.showMessageDialog(this, currentPlayer.getName() + " wins!");
                updateScore();
                resetBoard();
            } else if (isBoardFull()) {
                JOptionPane.showMessageDialog(this, "It's a draw!");
                resetBoard();
            } else {
                currentPlayer = (currentPlayer == player1) ? player2 : player1; // Switch players
                if (currentPlayer instanceof ComputerPlayer) {
                    ((ComputerPlayer) currentPlayer).makeMove(cells); // Computer makes a move
                    if (checkWin()) {
                        playWinningMusic(); // Play music on win
                        JOptionPane.showMessageDialog(this, currentPlayer.getName() + " wins!");
                        updateScore();
                        resetBoard();
                    } else if (isBoardFull()) {
                        JOptionPane.showMessageDialog(this, "It's a draw!");
                        resetBoard();
                    } else {
                        currentPlayer = player1; // Switch back to player 1
                    }
                }
            }
        }
    }

    private void playWinningMusic() {
        String filepath = "goodresult-82807.wav"; // Path to your music file
        playMusic.play(filepath);
       
        playMusic.stop();
    }

    private void updateScore() {
        if (currentPlayer == player1) {
            score.incrementPlayer1Score();
        } else {
            score.incrementPlayer2Score();
        }
        gameBoard.updateScoreLabels(); // Update the score labels in GameBoard
    }

    private boolean checkWin() {
        // Check rows, columns, and diagonals for a win
        for (int i = 0; i < 3; i++) {
            if (cells[i][0].getPiece() == currentPlayer.getPiece() &&
                cells[i][1].getPiece() == currentPlayer.getPiece() &&
                cells[i][2].getPiece() == currentPlayer.getPiece()) {
                highlightWinningCells(new Cell[]{cells[i][0], cells[i][1], cells[i][2]});
                return true;
            }
            if (cells[0][i].getPiece() == currentPlayer.getPiece() &&
                cells[1][i].getPiece() == currentPlayer.getPiece() &&
                cells[2][i].getPiece() == currentPlayer.getPiece()) {
                highlightWinningCells(new Cell[]{cells[0][i], cells[1][i], cells[2][i]});
                return true;
            }
        }
        if (cells[0][0].getPiece() == currentPlayer.getPiece() &&
            cells[1][1].getPiece() == currentPlayer.getPiece() &&
            cells[2][2].getPiece() == currentPlayer.getPiece()) {
            highlightWinningCells(new Cell[]{cells[0][0], cells[1][1], cells[2][2]});
            return true;
        }
        if (cells[0][2].getPiece() == currentPlayer.getPiece() &&
            cells[1][1].getPiece() == currentPlayer.getPiece() &&
            cells[2][0].getPiece() == currentPlayer.getPiece()) {
            highlightWinningCells(new Cell[]{cells[0][2], cells[1][1], cells[2][0]});
            return true;
        }
        return false;
    }

    private void highlightWinningCells(Cell[] winningCells) {
        for (Cell cell : winningCells) {
            cell.setForeground(Color.GREEN); // Change the background color to green
        }
    }

    private boolean isBoardFull() {
        for (Cell[] row : cells) {
            for (Cell cell : row) {
                if (cell.isEmpty()) {
                    return false;
                }
            }
        }
        return true;
    }

    void resetBoard() {
        for (Cell[] row : cells) {
            for (Cell cell : row) {
                cell.reset();
                cell.setBackground(new Color(254, 247, 242)); // Reset cell background to black
                cell.setForeground(new Color(0, 29, 84)); // Reset text color to white
            }
        }
        currentPlayer = player1; // Reset to player 1
    }
}
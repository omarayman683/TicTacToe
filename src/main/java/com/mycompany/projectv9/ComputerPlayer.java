/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projectv9;

/**
 *
 * @author Youssef Khaled
 */
import java.util.Random;

class ComputerPlayer extends Player {
    private DifficultyLevel difficulty;

    public ComputerPlayer(Piece piece, DifficultyLevel difficulty) {
        super("Computer", piece);
        this.difficulty = difficulty;
    }

    public void makeMove(Cell[][] cells) {
        switch (difficulty) {
            case EASY:
                makeRandomMove(cells);
                break;
            case MEDIUM:
                if (!blockPlayer(cells)) {
                    makeRandomMove(cells);
                }
                break;
            case HARD:
                minimaxMove(cells);
                break;
        }
    }

    private void makeRandomMove(Cell[][] cells) {
        Random rand = new Random();
        int row, col;
        do {
            row = rand.nextInt(3);
            col = rand.nextInt(3);
        } while (!cells[row][col].isEmpty());
        cells[row][col].setPiece(getPiece());
    }

    private boolean blockPlayer(Cell[][] cells) {
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                if (cells[row][col].isEmpty()) {
                    cells[row][col].setPiece(Piece.O); // 'O' is the opponent's piece
                    if (checkWin(cells, Piece.O)) {
                        cells[row][col].setPiece(getPiece());
                        return true;
                    }
                    cells[row][col].reset(); // Reset the cell
                }
            }
        }
        return false;
    }

    private void minimaxMove(Cell[][] cells) {
        int bestScore = Integer.MIN_VALUE;
        int bestRow = -1;
        int bestCol = -1;

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                if (cells[row][col].isEmpty()) {
                    cells[row][col].setPiece(getPiece());
                    int score = minimax(cells, false);
                    cells[row][col].reset(); // Reset the cell ```java
                    if (score > bestScore) {
                        bestScore = score;
                        bestRow = row;
                        bestCol = col;
                    }
                }
            }
        }
        cells[bestRow][bestCol].setPiece(getPiece());
    }

    private int minimax(Cell[][] cells, boolean isMaximizing) {
        if (checkWin(cells, getPiece())) return 1; // Computer wins
        if (checkWin(cells, Piece.O)) return -1; // Player wins
        if (isBoardFull(cells)) return 0; // Draw

        if (isMaximizing) {
            int bestScore = Integer.MIN_VALUE;
            for (int row = 0; row < 3; row++) {
                for (int col = 0; col < 3; col++) {
                    if (cells[row][col].isEmpty()) {
                        cells[row][col].setPiece(getPiece());
                        int score = minimax(cells, false);
                        cells[row][col].reset();
                        bestScore = Math.max(score, bestScore);
                    }
                }
            }
            return bestScore;
        } else {
            int bestScore = Integer.MAX_VALUE;
            for (int row = 0; row < 3; row++) {
                for (int col = 0; col < 3; col++) {
                    if (cells[row][col].isEmpty()) {
                        cells[row][col].setPiece(Piece.O); // Assuming 'O' is the opponent's piece
                        int score = minimax(cells, true);
                        cells[row][col].reset();
                        bestScore = Math.min(score, bestScore);
                    }
                }
            }
            return bestScore;
        }
    }

    private boolean checkWin(Cell[][] cells, Piece piece) {
        // Check rows, columns, and diagonals for a win
        for (int i = 0; i < 3; i++) {
            if (cells[i][0].getPiece() == piece && cells[i][1].getPiece() == piece && cells[i][2].getPiece() == piece) {
                return true;
            }
            if (cells[0][i].getPiece() == piece && cells[1][i].getPiece() == piece && cells[2][i].getPiece() == piece) {
                return true;
            }
        }
        if (cells[0][0].getPiece() == piece && cells[1][1].getPiece() == piece && cells[2][2].getPiece() == piece) {
            return true;
        }
        if (cells[0][2].getPiece() == piece && cells[1][1].getPiece() == piece && cells[2][0].getPiece() == piece) {
            return true;
        }
        return false;
    }

    private boolean isBoardFull(Cell[][] cells) {
        for (Cell[] row : cells) {
            for (Cell cell : row) {
                if (cell.isEmpty()) {
                    return false;
                }
            }
        }
        return true;
    }
}
package com.mycompany.projectv9;

import javax.swing.*;
import java.awt.*;

class Cell extends JButton {
    private Piece piece;

    public Cell(int row, int col) {
        piece = Piece.EMPTY; // Assuming Piece.EMPTY is a constant representing an empty cell
        setFont(new Font("Arial", Font.BOLD, 60));
        setBackground(Color.WHITE);
    }

    public boolean isEmpty() {
        return piece == Piece.EMPTY;
    }

    public void setPiece(Piece piece) {
        this.piece = piece;
        setText(piece.toString()); // Assuming Piece has a toString method that returns "X" or "O"
        
        // Set the color to red for both X and O
       // setForeground(Color.RED);
    }

    public Piece getPiece() {
        return piece;
    }

    public void reset() {
        piece = Piece.EMPTY;
        setText("");
        setForeground(Color.BLACK); // Reset color to default when cell is reset
    }
}
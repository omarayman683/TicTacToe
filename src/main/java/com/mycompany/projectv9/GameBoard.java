/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projectv9;

/**
 *
 * @author Youssef Khaled
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

class GameBoard extends JFrame {
    private Board board;
    private Player player1;
    private Player player2;
    private Score score;
    private JLabel player1ScoreLabel;
    private JLabel player2ScoreLabel;

    public GameBoard(Player player1, Player player2) {
        this.player1 = player1;
        this.player2 = player2;
        this.score = new Score();
        // Load Icon
        Image icon = Toolkit.getDefaultToolkit().getImage("icon.png");
        this.setIconImage(icon);

        setTitle("TIC TAC TOE");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the frame on the screen
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(254, 247, 242)); // Light background

        board = new Board(player1, player2, score, this);
        add(board, BorderLayout.CENTER);

        // Score Panel
        JPanel scorePanel = new JPanel();
        scorePanel.setLayout(new GridLayout(1, 2));
        scorePanel.setBackground(new Color(254, 247, 242)); // Light background
        player1ScoreLabel = new JLabel(player1.getName() + ": 0", SwingConstants.CENTER);
        player1ScoreLabel.setForeground(new Color(0, 29, 84));
        player1ScoreLabel.setFont(new Font("Arial", Font.BOLD, 24));
        player2ScoreLabel = new JLabel(player2.getName() + ": 0", SwingConstants.CENTER);
        player2ScoreLabel.setForeground(new Color(0, 29, 84));
        player2ScoreLabel.setFont(new Font("Arial", Font.BOLD, 24));
        scorePanel.add(player1ScoreLabel);
        scorePanel.add(player2ScoreLabel);
        add(scorePanel, BorderLayout.NORTH);

        // Button Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(254, 247, 242)); // Light background
        JButton restartButton = new JButton("Restart Score");
        setButtonCursor(restartButton);
        restartButton.setBackground(new Color(0, 29, 84));
        restartButton.setForeground(new Color(254, 247, 242));
        restartButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                score.resetScores();
                updateScoreLabels();
            }
        });

        JButton finishButton = new JButton("Finish");
        setButtonCursor(finishButton);
        finishButton.setBackground(new Color(0, 29, 84));
        finishButton.setForeground(new Color(254, 247, 242));
        finishButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(GameBoard.this, "Final Scores:\n" + player1.getName() + ": " + score.getPlayer1Score() + "\n" + player2.getName() + ": " + score.getPlayer2Score());
                dispose();
                new StartFrame().setVisible(true);
            }
        });

        buttonPanel.add(restartButton);
        buttonPanel.add(finishButton);
        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void setButtonCursor(JButton button) {
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    public void updateScoreLabels() {
        player1ScoreLabel.setText(player1.getName() + ": " + score.getPlayer1Score());
        player2ScoreLabel.setText(player2.getName() + ": " + score.getPlayer2Score());
    }
}
        
        
            
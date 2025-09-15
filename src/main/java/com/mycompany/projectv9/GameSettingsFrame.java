package com.mycompany.projectv9;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;

public class GameSettingsFrame extends JFrame {
    private JRadioButton twoPlayersButton;
    private JRadioButton againstComputerButton;
    private JTextField player1NameField;
    private JTextField player2NameField;
    private JButton playButton;
    private JPanel mainPanel;
    private JComboBox<String> difficultyComboBox;

    public GameSettingsFrame() {
        setTitle("Game Settings");
        setSize(500, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center the frame on the screen
        mainPanel = new JPanel();
        mainPanel.setBackground(new Color(254, 247, 242)); // New background color
        mainPanel.setLayout(new GridLayout(0, 1));
        //Load Icon
        Image icon=Toolkit.getDefaultToolkit().getImage("icon.png");
        this.setIconImage(icon);
        

        JLabel settingsLabel = new JLabel("Choose Game Settings", SwingConstants.CENTER);
        settingsLabel.setFont(new Font("Segoe UI", Font.BOLD, 30));
        settingsLabel.setForeground(new Color(0, 29, 84)); // New dark red color
        settingsLabel.setBorder(new LineBorder(new Color(254, 247, 242), 1)); // Black border
        mainPanel.add(settingsLabel);

        twoPlayersButton = new JRadioButton("Player vs Player");
        twoPlayersButton.setBackground(new Color(254, 247, 242)); // New background color beige
        twoPlayersButton.setForeground(new Color(0, 29, 84)); // New dark blue color
        twoPlayersButton.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        twoPlayersButton.setSelected(true);
        twoPlayersButton.setBorder(new LineBorder(Color.BLACK, 1)); // Black border
        twoPlayersButton.addActionListener(e -> updatePlayer2Field());

        againstComputerButton = new JRadioButton("Player vs Computer");
        againstComputerButton.setBackground(new Color(254, 247, 242)); // New background color
        againstComputerButton.setForeground(new Color(0, 29, 84)); // New dark blue color
        againstComputerButton.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        againstComputerButton.setBorder(new LineBorder(Color.BLACK, 1)); // Black border
        againstComputerButton.addActionListener(e -> updatePlayer2Field());

        ButtonGroup modeGroup = new ButtonGroup();
        modeGroup.add(twoPlayersButton);
        modeGroup.add(againstComputerButton);

        mainPanel.add(twoPlayersButton);
        mainPanel.add(againstComputerButton);

        player1NameField = createTextField("Enter Player 1 Name: Player(X)");
        mainPanel.add(player1NameField);

        player2NameField = createTextField("Enter Player 2 Name: Player (O)");
        mainPanel.add(player2NameField);

        // Difficulty selection
        JLabel difficultyLabel = new JLabel("Select Difficulty Level", SwingConstants.CENTER);
        difficultyLabel.setFont(new Font("Segoe UI", Font.BOLD, 20));
        difficultyLabel.setForeground(new Color(0, 29, 84)); // New dark red color
        difficultyLabel.setBorder(new LineBorder(new Color(254, 247, 242), 1)); // Black border
        mainPanel.add(difficultyLabel);

        String[] difficulties = {"Easy", "Medium", "Hard"};
        difficultyComboBox = new JComboBox<>(difficulties);
        difficultyComboBox.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        difficultyComboBox.setEnabled(false); // Initially disabled
        difficultyComboBox.setBorder(new LineBorder(Color.BLACK, 1)); // Black border
        mainPanel.add(difficultyComboBox);

        playButton = new JButton("Start Game");
        playButton.setBackground(new Color(254, 247, 242)); // New background color
        playButton.setForeground(new Color(0, 29, 84)); // New dark red color
        playButton.setFont(new Font("Segoe UI", Font.BOLD, 20));
        playButton.setBorder(new LineBorder(new Color(254, 247, 242), 1)); // Black border
        playButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                startGame();
            }
        });
        mainPanel.add(playButton);

        add(mainPanel);
        setVisible(true);       
        
          playButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                playButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)); // Change cursor to hand
            }

            @Override
            public void mouseExited(MouseEvent e) {
                playButton.setCursor(Cursor.getDefaultCursor()); // Reset cursor
            }
        });
          
    }

    
    private JTextField createTextField(String placeholder) {
        JTextField textField = new JTextField(placeholder);
        textField.setFont(new Font("Segoe UI ", Font.PLAIN, 18));
        textField.setForeground(Color.black);
        textField.setBackground(new Color(254, 247, 242)); // New background color
        textField.setCaretColor(Color.black); // Set caret color to black
        textField.setBorder(new LineBorder(new Color(0, 29, 84), 1)); // New dark red border
        textField.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                if (textField.getText().equals(placeholder)) {
                    textField.setText("");
                    textField.setForeground(Color.black); // Change to black
                }
            }

            public void focusLost(java.awt.event.FocusEvent evt) {
                if (textField.getText().isEmpty()) {
                    textField.setForeground(Color.black); // Change to black
                    textField.setText(placeholder);
                }
            }
        });
        return textField;
    }

    private void updatePlayer2Field() {
        if (againstComputerButton.isSelected()) {
            player2NameField.setEnabled(false);
            player2NameField.setText("Computer");
            difficultyComboBox.setEnabled(true); // Enable difficulty selection
        } else {
            player2NameField.setEnabled(true);
            player2NameField.setText("Enter Player 2 Name: Player (O)");
            difficultyComboBox.setEnabled(false); // Disable difficulty selection
        }
    }

    private void startGame() {
        String player1Name = player1NameField.getText();
        String player2Name = twoPlayersButton.isSelected() ? player2NameField.getText() : "Computer";
        
        // Check if player names are entered
        if (player1Name.isEmpty() || player1Name.equals("Enter Player 1 Name: Player(X)") || 
            (twoPlayersButton.isSelected() && (player2Name.isEmpty() || player2Name.equals("Enter Player 2 Name: Player (O)")))) {
            JOptionPane.showMessageDialog(this, "Please Enter Players' Names", "Input Error", JOptionPane.ERROR_MESSAGE);
            return; // Exit the method if names are not valid
        }

        DifficultyLevel difficulty = againstComputerButton.isSelected() ? selectDifficulty() : null;

        // Instantiate the game board and start the game
        GameBoard gameBoard = new GameBoard(new HumanPlayer(player1Name, Piece.X), 
                                             twoPlayersButton.isSelected() ? new HumanPlayer(player2Name, Piece.O) : new ComputerPlayer(Piece.O, difficulty));
        gameBoard.setVisible(true);
        this.dispose(); // Close the settings frame
    }

    private DifficultyLevel selectDifficulty() {
        String selectedDifficulty = (String) difficultyComboBox.getSelectedItem();
        difficultyComboBox.setBackground(Color.BLACK); // Set background to black
        difficultyComboBox.setForeground(Color.WHITE); // Set text color to white
        switch (selectedDifficulty) {
            case "Easy": return DifficultyLevel.EASY;
            case "Medium": return DifficultyLevel.MEDIUM;
            case "Hard": return DifficultyLevel.HARD;
            default: return DifficultyLevel.EASY; // Default to easy if canceled
        }
    }

   
}
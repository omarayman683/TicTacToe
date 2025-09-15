package com.mycompany.projectv9;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;
import java.io.IOException;

public class StartFrame extends JFrame {
    private JButton playButton;
    private CustomPanel jPanel1; // Use the custom panel
    

    public StartFrame() {
        initComponents();
        customizeUI();
    }
    private void customizeUI() {
        setTitle("Tic Tac Toe");
        setSize(500, 500);
        setLocationRelativeTo(null); // Center the frame on the screen
        


        //Load Icon
        Image icon=Toolkit.getDefaultToolkit().getImage("icon.png");
        this.setIconImage(icon);
        // Create and customize the play button
        playButton = new JButton("Play");
        playButton.setFont(new Font("Arial", Font.BOLD, 40));
        playButton.setBackground(new Color(0, 29, 84));
        playButton.setForeground(new Color(0, 29, 84));
        
        // Set a small border around the button
        playButton.setBorder(new LineBorder(new Color(0, 29, 84), 0)); // Blue border with thickness of 2
        playButton.setFocusPainted(false);
        playButton.setContentAreaFilled(false); // Optional: Makes the button transparent
        playButton.addActionListener(new PlayButtonListener());

        // Change cursor on hover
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
        
        // Add components to jPanel1
        jPanel1.setLayout(new BorderLayout());
        jPanel1.add(playButton, BorderLayout.SOUTH); // Add play button to the bottom
    }

    private class PlayButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            dispose(); // Close the start frame
            GameSettingsFrame gameSettings = new GameSettingsFrame(); // Assuming gs is your game settings frame
            gameSettings.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            gameSettings.setVisible(true);
        }
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {
        jPanel1 = new CustomPanel(); // Use the custom panel
        jLabel1 = new JLabel(); // Removed the text from the label

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        jPanel1.setLayout(new BorderLayout());

        // Add the empty label to the center (optional, can be removed)
        jPanel1.add(jLabel1, BorderLayout.CENTER);

        getContentPane().add(jPanel1);
        pack();
    }


    // Custom JPanel to draw the background image
    private class CustomPanel extends JPanel {
        private Image backgroundImage;

        public CustomPanel() {
            try {
                // Load the image from the specified path
                backgroundImage = ImageIO.read(new File("C:\\Users\\Youssef Khaled\\Documents\\NetBeansProjects\\ProjectV9\\Tic-Tac-Toe.png"));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            // Draw the background image with high quality
            if (backgroundImage != null) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                g2d.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            }
        }
    }

    // Variables declaration - do not modify                     
    private javax.swing.JLabel jLabel1; // Removed jLabel2 and jLabel3
    // End of variables declaration ```java
}
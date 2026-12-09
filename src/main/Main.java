package main;

import javax.swing.*;

public class Main {
    public static void main() {
        JFrame window = new JFrame();
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setTitle("Six Seven");
        GamePanel gamePanel = new GamePanel();

        // Adding the game screen to the window
        window.add(gamePanel);
        // Sets the window size to match the size we configured in the gp
        window.pack();
        window.setResizable(false);
        window.setLocationRelativeTo(null);
        window.setVisible(true);

        gamePanel.setupGame();
        gamePanel.startGameThread();
    }
}

/**
 * ========================================
 * ANCHORS OF EMPIRE - Main Entry Point
 * ========================================
 * 
 * This is where the game starts!
 * 
 * TO RUN: java Main
 */

import ui.GameWindow;
import core.GameState;

public class Main {
    
    public static void main(String[] args) {
        System.out.println("⚓ Anchors of Empire");
        System.out.println("Physics decides power. Knowledge decides survival.");
        System.out.println("━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        
        // Run on Event Dispatch Thread (Swing best practice)
        javax.swing.SwingUtilities.invokeLater(() -> {
            GameState gameState = new GameState();
            GameWindow window = new GameWindow(gameState);
            window.setVisible(true);
            System.out.println("Game launched!");
        });
    }
}

/**
 * ========================================
 * SCREEN PANEL - Base Class for Screens
 * ========================================
 * 
 * All game screens extend this class.
 * Provides common styling and navigation.
 */

package ui;

import javax.swing.*;
import java.awt.*;
import core.GameState;

public abstract class ScreenPanel extends JPanel {
    
    protected GameState gameState;
    protected GameWindow gameWindow;
    
    // Styling constants
    protected static final Font TITLE_FONT = new Font("Serif", Font.BOLD, 36);
    protected static final Font HEADING_FONT = new Font("Serif", Font.BOLD, 24);
    protected static final Font BODY_FONT = new Font("SansSerif", Font.PLAIN, 16);
    protected static final Font BUTTON_FONT = new Font("Serif", Font.BOLD, 18);
    
    protected static final Color TEXT_COLOR = new Color(232, 245, 233);
    protected static final Color GOLD_COLOR = new Color(255, 215, 0);
    
    public ScreenPanel(GameState gameState, GameWindow gameWindow) {
        this.gameState = gameState;
        this.gameWindow = gameWindow;
        setLayout(new BorderLayout());
        setBackground(new Color(10, 26, 10));
    }
    
    /** Called when screen becomes visible */
    public void onShow() {
        if (gameState.getEmpire() != null) {
            setBackground(gameState.getEmpire().getBackgroundColor());
        }
    }
    
    // Helper methods
    protected JLabel createTitle(String text) {
        JLabel l = new JLabel(text, SwingConstants.CENTER);
        l.setFont(TITLE_FONT);
        l.setForeground(GOLD_COLOR);
        return l;
    }
    
    protected JLabel createText(String text) {
        JLabel l = new JLabel(text, SwingConstants.CENTER);
        l.setFont(BODY_FONT);
        l.setForeground(TEXT_COLOR);
        return l;
    }
    
    protected JButton createButton(String text) {
        JButton b = new JButton(text);
        b.setFont(BUTTON_FONT);
        b.setBackground(new Color(27, 94, 32));
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(GOLD_COLOR, 2),
            BorderFactory.createEmptyBorder(10, 30, 10, 30)));
        return b;
    }
    
    protected JPanel createTransparentPanel() {
        JPanel p = new JPanel();
        p.setOpaque(false);
        return p;
    }
    
    protected JPanel createStyledPanel() {
        JPanel p = new JPanel();
        p.setBackground(new Color(0, 0, 0, 150));
        p.setBorder(BorderFactory.createLineBorder(GOLD_COLOR, 1));
        return p;
    }
    
    protected void goTo(String screen) {
        gameWindow.showScreen(screen);
    }
}

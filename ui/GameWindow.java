/**
 * ========================================
 * GAME WINDOW - Main Application Frame
 * ========================================
 * 
 * Uses CardLayout to switch between screens.
 */

package ui;

import javax.swing.*;
import java.awt.*;
import core.*;

public class GameWindow extends JFrame {
    
    public static final int WIDTH = 900;
    public static final int HEIGHT = 700;
    
    private GameState gameState;
    private CardLayout cardLayout;
    private JPanel mainPanel;
    
    // Screen names
    public static final String SCREEN_START = "start";
    public static final String SCREEN_FACTION = "faction";
    public static final String SCREEN_MAP = "map";
    public static final String SCREEN_INTEL = "intel";
    public static final String SCREEN_CLASSIFY = "classify";
    public static final String SCREEN_HARBOR = "harbor";
    public static final String SCREEN_RESULT = "result";
    
    public GameWindow(GameState gameState) {
        this.gameState = gameState;
        
        setTitle("⚓ Anchors of Empire");
        setSize(WIDTH, HEIGHT);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        
        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);
        mainPanel.setBackground(Color.BLACK);
        
        initializeScreens();
        add(mainPanel);
        showScreen(SCREEN_START);
    }
    
    private void initializeScreens() {
        mainPanel.add(new StartScreen(gameState, this), SCREEN_START);
        mainPanel.add(new FactionSelectScreen(gameState, this), SCREEN_FACTION);
        mainPanel.add(new WarMapScreen(gameState, this), SCREEN_MAP);
        mainPanel.add(new IntelScreen(gameState, this), SCREEN_INTEL);
        mainPanel.add(new ClassificationScreen(gameState, this), SCREEN_CLASSIFY);
        mainPanel.add(new HarborScreen(gameState, this), SCREEN_HARBOR);
        mainPanel.add(new ResultScreen(gameState, this), SCREEN_RESULT);
    }
    
    public void showScreen(String name) {
        // Notify screen it's being shown
        for (Component c : mainPanel.getComponents()) {
            if (c instanceof ScreenPanel && c.getName() != null && c.getName().equals(name)) {
                ((ScreenPanel) c).onShow();
            }
        }
        cardLayout.show(mainPanel, name);
    }
    
    public GameState getGameState() { return gameState; }
    
    public void applyTheme(Empire empire) {
        if (empire != null) {
            mainPanel.setBackground(empire.getBackgroundColor());
        }
    }
}

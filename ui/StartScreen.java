/**
 * ========================================
 * START SCREEN - Title Screen
 * ========================================
 */

package ui;

import javax.swing.*;
import java.awt.*;
import core.GameState;

public class StartScreen extends ScreenPanel {
    
    public StartScreen(GameState gameState, GameWindow gameWindow) {
        super(gameState, gameWindow);
        setName(GameWindow.SCREEN_START);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        
        add(Box.createVerticalGlue());
        
        // Anchor icon
        JLabel anchor = new JLabel("⚓", SwingConstants.CENTER);
        anchor.setFont(new Font("Serif", Font.PLAIN, 72));
        anchor.setForeground(GOLD_COLOR);
        anchor.setAlignmentX(CENTER_ALIGNMENT);
        add(anchor);
        
        add(Box.createRigidArea(new Dimension(0, 20)));
        
        // Title
        JLabel title = new JLabel("Anchors of Empire", SwingConstants.CENTER);
        title.setFont(new Font("Serif", Font.BOLD, 48));
        title.setForeground(GOLD_COLOR);
        title.setAlignmentX(CENTER_ALIGNMENT);
        add(title);
        
        add(Box.createRigidArea(new Dimension(0, 10)));
        
        // Tagline
        JLabel tagline = createText("Physics decides power. Knowledge decides survival.");
        tagline.setFont(new Font("Serif", Font.ITALIC, 18));
        tagline.setAlignmentX(CENTER_ALIGNMENT);
        add(tagline);
        
        add(Box.createRigidArea(new Dimension(0, 30)));
        
        // Start button
        JButton startBtn = createButton("🏛  Begin Campaign");
        startBtn.setAlignmentX(CENTER_ALIGNMENT);
        startBtn.addActionListener(e -> goTo(GameWindow.SCREEN_FACTION));
        add(startBtn);
        
        add(Box.createRigidArea(new Dimension(0, 40)));
        
        // Formula hint
        JLabel formula = new JLabel("D = M / V  |  ρ > 1000 kg/m³ → Sinks", SwingConstants.CENTER);
        formula.setFont(new Font("Monospaced", Font.PLAIN, 14));
        formula.setForeground(new Color(76, 175, 80));
        formula.setAlignmentX(CENTER_ALIGNMENT);
        add(formula);
        
        add(Box.createVerticalGlue());
    }
}

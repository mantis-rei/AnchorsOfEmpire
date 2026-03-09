/**
 * ========================================
 * FACTION SELECT SCREEN
 * ========================================
 */

package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import core.*;

public class FactionSelectScreen extends ScreenPanel {
    
    public FactionSelectScreen(GameState gameState, GameWindow gameWindow) {
        super(gameState, gameWindow);
        setName(GameWindow.SCREEN_FACTION);
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));
        
        // Header
        JPanel header = createTransparentPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        JLabel title = createTitle("Choose Your Empire");
        title.setAlignmentX(CENTER_ALIGNMENT);
        header.add(title);
        JLabel sub = createText("Your destiny awaits, Commander.");
        sub.setAlignmentX(CENTER_ALIGNMENT);
        header.add(sub);
        add(header, BorderLayout.NORTH);
        
        // Faction cards
        JPanel cards = createTransparentPanel();
        cards.setLayout(new GridLayout(1, 2, 40, 0));
        cards.add(createFactionCard(Empire.createAlmohad()));
        cards.add(createFactionCard(Empire.createRomana()));
        add(cards, BorderLayout.CENTER);
        
        // Back button
        JPanel footer = createTransparentPanel();
        JButton back = new JButton("← Back");
        back.addActionListener(e -> goTo(GameWindow.SCREEN_START));
        footer.add(back);
        add(footer, BorderLayout.SOUTH);
    }
    
    private JPanel createFactionCard(Empire empire) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(new Color(0, 0, 0, 180));
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(empire.getPrimaryColor(), 2),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)));
        
        // Emblem
        String icon = empire.getName().contains("Almohad") ? "☪" : "🦅";
        JLabel emblem = new JLabel(icon, SwingConstants.CENTER);
        emblem.setFont(new Font("Serif", Font.PLAIN, 50));
        emblem.setForeground(empire.getSecondaryColor());
        emblem.setAlignmentX(CENTER_ALIGNMENT);
        
        JPanel emblemPanel = new JPanel();
        emblemPanel.setBackground(empire.getPrimaryColor());
        emblemPanel.setBorder(BorderFactory.createLineBorder(empire.getSecondaryColor(), 2));
        emblemPanel.setPreferredSize(new Dimension(90, 90));
        emblemPanel.setMaximumSize(new Dimension(90, 90));
        emblemPanel.add(emblem);
        emblemPanel.setAlignmentX(CENTER_ALIGNMENT);
        card.add(emblemPanel);
        
        card.add(Box.createRigidArea(new Dimension(0, 15)));
        
        // Name
        JLabel name = new JLabel(empire.getName(), SwingConstants.CENTER);
        name.setFont(HEADING_FONT);
        name.setForeground(empire.getSecondaryColor());
        name.setAlignmentX(CENTER_ALIGNMENT);
        card.add(name);
        
        card.add(Box.createRigidArea(new Dimension(0, 10)));
        
        // Philosophy
        JLabel phil = new JLabel("<html><center>" + empire.getPhilosophy() + "</center></html>");
        phil.setFont(new Font("Serif", Font.ITALIC, 13));
        phil.setForeground(TEXT_COLOR);
        phil.setAlignmentX(CENTER_ALIGNMENT);
        card.add(phil);
        
        card.add(Box.createRigidArea(new Dimension(0, 15)));
        
        // Bonus
        String bonusIcon = empire.getBonusType().equals("hints") ? "📜" : "⚔";
        String bonusText = empire.getBonusType().equals("hints") 
            ? "Better hints" : "More power";
        JLabel bonus = new JLabel(bonusIcon + " " + bonusText, SwingConstants.CENTER);
        bonus.setFont(BODY_FONT);
        bonus.setForeground(TEXT_COLOR);
        bonus.setAlignmentX(CENTER_ALIGNMENT);
        card.add(bonus);
        
        // Click handler
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        card.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                gameState.setEmpire(empire);
                gameWindow.applyTheme(empire);
                goTo(GameWindow.SCREEN_MAP);
            }
        });
        
        return card;
    }
}

/**
 * ========================================
 * WAR MAP SCREEN - Territory Selection
 * ========================================
 */

package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import core.*;

public class WarMapScreen extends ScreenPanel {
    
    private MapPanel mapPanel;
    private JProgressBar playerBar, enemyBar;
    private JLabel playerPowerLabel, enemyPowerLabel;
    
    private int[][] positions = {
        {150, 80}, {500, 60}, {320, 180},
        {580, 220}, {120, 320}, {450, 360}
    };
    
    public WarMapScreen(GameState gameState, GameWindow gameWindow) {
        super(gameState, gameWindow);
        setName(GameWindow.SCREEN_MAP);
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        add(createPowerPanel(), BorderLayout.NORTH);
        mapPanel = new MapPanel();
        add(mapPanel, BorderLayout.CENTER);
        add(createFooter(), BorderLayout.SOUTH);
    }
    
    private JPanel createPowerPanel() {
        JPanel p = createTransparentPanel();
        p.setLayout(new GridLayout(1, 2, 50, 0));
        
        // Player power
        JPanel pp = createTransparentPanel();
        pp.setLayout(new BoxLayout(pp, BoxLayout.Y_AXIS));
        JLabel pl = createText("Your Empire");
        pl.setAlignmentX(CENTER_ALIGNMENT);
        pp.add(pl);
        playerBar = new JProgressBar(0, 100);
        playerBar.setValue(50);
        playerBar.setForeground(new Color(76, 175, 80));
        pp.add(playerBar);
        playerPowerLabel = new JLabel("50", SwingConstants.CENTER);
        playerPowerLabel.setFont(HEADING_FONT);
        playerPowerLabel.setForeground(new Color(76, 175, 80));
        playerPowerLabel.setAlignmentX(CENTER_ALIGNMENT);
        pp.add(playerPowerLabel);
        p.add(pp);
        
        // Enemy power
        JPanel ep = createTransparentPanel();
        ep.setLayout(new BoxLayout(ep, BoxLayout.Y_AXIS));
        JLabel el = createText("Rival Legion");
        el.setAlignmentX(CENTER_ALIGNMENT);
        ep.add(el);
        enemyBar = new JProgressBar(0, 100);
        enemyBar.setValue(50);
        enemyBar.setForeground(new Color(244, 67, 54));
        ep.add(enemyBar);
        enemyPowerLabel = new JLabel("50", SwingConstants.CENTER);
        enemyPowerLabel.setFont(HEADING_FONT);
        enemyPowerLabel.setForeground(new Color(244, 67, 54));
        enemyPowerLabel.setAlignmentX(CENTER_ALIGNMENT);
        ep.add(enemyPowerLabel);
        p.add(ep);
        
        return p;
    }
    
    private JPanel createFooter() {
        JPanel p = createTransparentPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        JLabel inst = createText("Click a territory to raid!");
        inst.setAlignmentX(CENTER_ALIGNMENT);
        p.add(inst);
        return p;
    }
    
    @Override
    public void onShow() {
        super.onShow();
        playerBar.setValue(gameState.getPlayerPower());
        playerPowerLabel.setText(String.valueOf(gameState.getPlayerPower()));
        enemyBar.setValue(gameState.getEnemyPower());
        enemyPowerLabel.setText(String.valueOf(gameState.getEnemyPower()));
        mapPanel.repaint();
    }
    
    private class MapPanel extends JPanel {
        MapPanel() {
            setBackground(new Color(45, 125, 210));
            addMouseListener(new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    Territory t = getTerritoryAt(e.getX(), e.getY());
                    if (t != null && !t.isConquered()) {
                        gameState.setSelectedTerritory(t);
                        gameState.setCurrentItem(SiegeItem.getRandomItem(t.getDifficulty()));
                        goTo(GameWindow.SCREEN_INTEL);
                    }
                }
            });
        }
        
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            List<Territory> ts = gameState.getTerritories();
            for (int i = 0; i < ts.size(); i++) {
                drawTerritory(g2, ts.get(i), positions[i][0], positions[i][1]);
            }
            drawBase(g2);
        }
        
        void drawTerritory(Graphics2D g, Territory t, int x, int y) {
            int r = 40;
            g.setColor(t.isConquered() ? 
                (gameState.getEmpire() != null ? gameState.getEmpire().getPrimaryColor() : new Color(76,175,80)) :
                new Color(139, 69, 19));
            g.fillOval(x - r, y - r/2, r*2, r);
            g.setColor(t.isConquered() ? GOLD_COLOR : new Color(93, 58, 26));
            g.setStroke(new BasicStroke(3));
            g.drawOval(x - r, y - r/2, r*2, r);
            
            g.setColor(Color.WHITE);
            g.setFont(new Font("SansSerif", Font.BOLD, 11));
            FontMetrics fm = g.getFontMetrics();
            g.drawString(t.getName(), x - fm.stringWidth(t.getName())/2, y + r/2 + 15);
            
            g.setColor(GOLD_COLOR);
            String stars = "";
            for (int i = 0; i < t.getDifficulty(); i++) stars += "★";
            g.drawString(stars, x - fm.stringWidth(stars)/2, y + r/2 + 28);
        }
        
        void drawBase(Graphics2D g) {
            int x = 60, y = getHeight() - 50;
            g.setColor(gameState.getEmpire() != null ? gameState.getEmpire().getPrimaryColor() : new Color(76,175,80));
            g.fillOval(x - 40, y - 20, 80, 40);
            g.setColor(GOLD_COLOR);
            g.fillRect(x, y - 50, 3, 40);
            int[] fx = {x+3, x+25, x+3};
            int[] fy = {y-50, y-40, y-30};
            g.fillPolygon(fx, fy, 3);
            g.setColor(Color.WHITE);
            g.setFont(new Font("SansSerif", Font.BOLD, 11));
            g.drawString("Your Base", x - 25, y + 25);
        }
        
        Territory getTerritoryAt(int mx, int my) {
            List<Territory> ts = gameState.getTerritories();
            for (int i = 0; i < ts.size(); i++) {
                double d = Math.sqrt(Math.pow(mx - positions[i][0], 2) + Math.pow(my - positions[i][1], 2));
                if (d < 40) return ts.get(i);
            }
            return null;
        }
    }
}

/**
 * ========================================
 * RESULT SCREEN - Victory/Defeat
 * ========================================
 */

package ui;

import javax.swing.*;
import java.awt.*;
import core.*;

public class ResultScreen extends ScreenPanel {
    
    private JPanel banner;
    private JLabel bannerIcon, bannerTitle, bannerSub;
    private JLabel statTerr, statCorrect, statWrong, statAccuracy;
    private JLabel playerPower, enemyPower;
    private JLabel message;
    
    public ResultScreen(GameState gameState, GameWindow gameWindow) {
        super(gameState, gameWindow);
        setName(GameWindow.SCREEN_RESULT);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));
        
        // Banner
        banner = new JPanel();
        banner.setLayout(new BoxLayout(banner, BoxLayout.Y_AXIS));
        banner.setMaximumSize(new Dimension(500, 140));
        banner.setAlignmentX(CENTER_ALIGNMENT);
        
        bannerIcon = new JLabel("🏆", SwingConstants.CENTER);
        bannerIcon.setFont(new Font("Serif", Font.PLAIN, 50));
        bannerIcon.setAlignmentX(CENTER_ALIGNMENT);
        banner.add(bannerIcon);
        
        bannerTitle = new JLabel("VICTORY!", SwingConstants.CENTER);
        bannerTitle.setFont(new Font("Serif", Font.BOLD, 36));
        bannerTitle.setAlignmentX(CENTER_ALIGNMENT);
        banner.add(bannerTitle);
        
        bannerSub = createText("Triumphant!");
        bannerSub.setAlignmentX(CENTER_ALIGNMENT);
        banner.add(bannerSub);
        
        add(banner);
        add(Box.createRigidArea(new Dimension(0, 20)));
        
        // Stats
        JPanel stats = createStyledPanel();
        stats.setLayout(new GridLayout(2, 2, 20, 10));
        stats.setMaximumSize(new Dimension(400, 120));
        stats.setAlignmentX(CENTER_ALIGNMENT);
        
        stats.add(statBox("Territories", statTerr = new JLabel("0/6")));
        stats.add(statBox("Correct", statCorrect = new JLabel("0")));
        stats.add(statBox("Mistakes", statWrong = new JLabel("0")));
        stats.add(statBox("Accuracy", statAccuracy = new JLabel("0%")));
        
        add(stats);
        add(Box.createRigidArea(new Dimension(0, 20)));
        
        // Power comparison
        JPanel power = createTransparentPanel();
        power.setLayout(new FlowLayout(FlowLayout.CENTER, 30, 0));
        
        JPanel pp = createTransparentPanel();
        pp.setLayout(new BoxLayout(pp, BoxLayout.Y_AXIS));
        pp.add(createText("Your Empire"));
        playerPower = new JLabel("50");
        playerPower.setFont(new Font("Serif", Font.BOLD, 30));
        playerPower.setForeground(new Color(76, 175, 80));
        playerPower.setAlignmentX(CENTER_ALIGNMENT);
        pp.add(playerPower);
        power.add(pp);
        
        power.add(new JLabel("VS"));
        
        JPanel ep = createTransparentPanel();
        ep.setLayout(new BoxLayout(ep, BoxLayout.Y_AXIS));
        ep.add(createText("Rival Legion"));
        enemyPower = new JLabel("50");
        enemyPower.setFont(new Font("Serif", Font.BOLD, 30));
        enemyPower.setForeground(new Color(244, 67, 54));
        enemyPower.setAlignmentX(CENTER_ALIGNMENT);
        ep.add(enemyPower);
        power.add(ep);
        
        add(power);
        add(Box.createRigidArea(new Dimension(0, 15)));
        
        // Message
        message = createText("");
        message.setFont(new Font("Serif", Font.ITALIC, 14));
        message.setAlignmentX(CENTER_ALIGNMENT);
        add(message);
        add(Box.createRigidArea(new Dimension(0, 20)));
        
        // Buttons
        JPanel btns = createTransparentPanel();
        JButton replay = createButton("🔄 Play Again");
        replay.addActionListener(e -> {
            Empire emp = gameState.getEmpire();
            gameState.reset();
            gameState.setEmpire(emp);
            goTo(GameWindow.SCREEN_MAP);
        });
        btns.add(replay);
        
        JButton menu = new JButton("🏠 Menu");
        menu.addActionListener(e -> {
            gameState.reset();
            goTo(GameWindow.SCREEN_START);
        });
        btns.add(menu);
        add(btns);
    }
    
    private JPanel statBox(String label, JLabel value) {
        JPanel p = createTransparentPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        value.setFont(new Font("Serif", Font.BOLD, 24));
        value.setForeground(GOLD_COLOR);
        value.setAlignmentX(CENTER_ALIGNMENT);
        p.add(value);
        JLabel l = new JLabel(label);
        l.setForeground(new Color(150, 150, 150));
        l.setAlignmentX(CENTER_ALIGNMENT);
        p.add(l);
        return p;
    }
    
    @Override
    public void onShow() {
        super.onShow();
        
        boolean victory = "victory".equals(System.getProperty("game.result", "defeat"));
        
        if (victory) {
            banner.setBackground(new Color(46, 125, 50, 100));
            banner.setBorder(BorderFactory.createLineBorder(new Color(76, 175, 80), 2));
            bannerIcon.setText("🏆");
            bannerTitle.setText("VICTORY!");
            bannerTitle.setForeground(new Color(76, 175, 80));
            bannerSub.setText("Your empire stands triumphant!");
        } else {
            banner.setBackground(new Color(183, 28, 28, 100));
            banner.setBorder(BorderFactory.createLineBorder(new Color(244, 67, 54), 2));
            bannerIcon.setText("💀");
            bannerTitle.setText("DEFEAT");
            bannerTitle.setForeground(new Color(244, 67, 54));
            bannerSub.setText("The Rival Legion prevails...");
        }
        
        int conq = gameState.getConqueredCount();
        int corr = gameState.getCorrectPredictions();
        int wrng = gameState.getWrongPredictions();
        int acc = (corr + wrng) > 0 ? (corr * 100 / (corr + wrng)) : 0;
        
        statTerr.setText(conq + "/6");
        statCorrect.setText(String.valueOf(corr));
        statWrong.setText(String.valueOf(wrng));
        statAccuracy.setText(acc + "%");
        
        playerPower.setText(String.valueOf(gameState.getPlayerPower()));
        enemyPower.setText(String.valueOf(gameState.getEnemyPower()));
        
        if (victory) {
            message.setText(acc >= 90 ? "🌟 LEGENDARY!" : acc >= 70 ? "⭐ Excellent!" : "Hard-fought victory!");
        } else {
            message.setText("Remember: D = M ÷ V. D > 1000 → SINKS");
        }
    }
}

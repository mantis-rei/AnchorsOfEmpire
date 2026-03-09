/**
 * ========================================
 * HARBOR SCREEN - Physics Simulation
 * ========================================
 */

package ui;

import javax.swing.*;
import java.awt.*;
import core.*;

public class HarborScreen extends ScreenPanel {
    
    private SimPanel simPanel;
    private JLabel predLabel;
    private JPanel resultPanel;
    private JLabel resultIcon, resultTitle, resultMsg, densityInfo;
    private JButton continueBtn;
    private PhysicsEngine physics;
    private Timer animTimer;
    private boolean predictedSink;
    
    public HarborScreen(GameState gameState, GameWindow gameWindow) {
        super(gameState, gameWindow);
        setName(GameWindow.SCREEN_HARBOR);
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        physics = new PhysicsEngine();
        
        // Header
        JPanel header = createTransparentPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        JLabel title = createTitle("🌊 Harbor Test");
        title.setAlignmentX(CENTER_ALIGNMENT);
        header.add(title);
        predLabel = new JLabel("Prediction: ---", SwingConstants.CENTER);
        predLabel.setFont(HEADING_FONT);
        predLabel.setAlignmentX(CENTER_ALIGNMENT);
        header.add(predLabel);
        add(header, BorderLayout.NORTH);
        
        // Simulation
        simPanel = new SimPanel();
        simPanel.setPreferredSize(new Dimension(700, 300));
        add(simPanel, BorderLayout.CENTER);
        
        // Result (hidden initially)
        JPanel footer = createTransparentPanel();
        footer.setLayout(new BoxLayout(footer, BoxLayout.Y_AXIS));
        
        resultPanel = createStyledPanel();
        resultPanel.setLayout(new BoxLayout(resultPanel, BoxLayout.Y_AXIS));
        resultPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        resultPanel.setVisible(false);
        
        resultIcon = new JLabel("", SwingConstants.CENTER);
        resultIcon.setFont(new Font("Serif", Font.PLAIN, 40));
        resultIcon.setAlignmentX(CENTER_ALIGNMENT);
        resultPanel.add(resultIcon);
        
        resultTitle = new JLabel("", SwingConstants.CENTER);
        resultTitle.setFont(HEADING_FONT);
        resultTitle.setAlignmentX(CENTER_ALIGNMENT);
        resultPanel.add(resultTitle);
        
        resultMsg = createText("");
        resultMsg.setAlignmentX(CENTER_ALIGNMENT);
        resultPanel.add(resultMsg);
        
        densityInfo = new JLabel("", SwingConstants.CENTER);
        densityInfo.setFont(new Font("Monospaced", Font.PLAIN, 12));
        densityInfo.setForeground(new Color(150, 150, 150));
        densityInfo.setAlignmentX(CENTER_ALIGNMENT);
        resultPanel.add(densityInfo);
        
        footer.add(resultPanel);
        footer.add(Box.createRigidArea(new Dimension(0, 10)));
        
        continueBtn = createButton("Continue →");
        continueBtn.setVisible(false);
        continueBtn.setAlignmentX(CENTER_ALIGNMENT);
        continueBtn.addActionListener(e -> onContinue());
        footer.add(continueBtn);
        
        add(footer, BorderLayout.SOUTH);
    }
    
    @Override
    public void onShow() {
        super.onShow();
        
        String pred = System.getProperty("game.prediction", "sink");
        predictedSink = pred.equals("sink");
        predLabel.setText("Prediction: " + (predictedSink ? "⚓ SINK" : "📦 FLOAT"));
        predLabel.setForeground(predictedSink ? new Color(33, 150, 243) : new Color(76, 175, 80));
        
        resultPanel.setVisible(false);
        continueBtn.setVisible(false);
        
        SiegeItem item = gameState.getCurrentItem();
        if (item != null) {
            physics.startSimulation(item, 400, 150);
            startAnimation();
        }
    }
    
    private void startAnimation() {
        if (animTimer != null) animTimer.stop();
        animTimer = new Timer(16, e -> {
            physics.update();
            simPanel.repaint();
            if (physics.isSettled()) {
                animTimer.stop();
                showResult();
            }
        });
        animTimer.start();
    }
    
    private void showResult() {
        SiegeItem item = gameState.getCurrentItem();
        boolean sank = item.sinks();
        boolean correct = (predictedSink == sank);
        
        gameState.updatePower(correct);
        if (correct && gameState.getSelectedTerritory() != null) {
            gameState.conquerTerritory(gameState.getSelectedTerritory().getId());
        }
        
        if (correct) {
            resultIcon.setText("✓");
            resultIcon.setForeground(new Color(76, 175, 80));
            resultTitle.setText("CORRECT!");
            resultTitle.setForeground(new Color(76, 175, 80));
            resultMsg.setText(sank ? "It sank! Territory conquered!" : "It floated! Loot secured!");
        } else {
            resultIcon.setText("✗");
            resultIcon.setForeground(new Color(244, 67, 54));
            resultTitle.setText("INCORRECT");
            resultTitle.setForeground(new Color(244, 67, 54));
            resultMsg.setText(sank ? "It SANK but you said float!" : "It FLOATED but you said sink!");
        }
        
        densityInfo.setText(String.format("Density: %.1f kg/m³ | Water: 1000 kg/m³", item.calculateDensity()));
        
        resultPanel.setVisible(true);
        continueBtn.setVisible(true);
    }
    
    private void onContinue() {
        if (gameState.isVictory()) {
            System.setProperty("game.result", "victory");
            goTo(GameWindow.SCREEN_RESULT);
        } else if (gameState.isDefeat()) {
            System.setProperty("game.result", "defeat");
            goTo(GameWindow.SCREEN_RESULT);
        } else {
            goTo(GameWindow.SCREEN_MAP);
        }
    }
    
    private class SimPanel extends JPanel {
        SimPanel() { setBackground(new Color(135, 206, 235)); }
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            physics.render((Graphics2D) g, getWidth(), getHeight());
        }
    }
}

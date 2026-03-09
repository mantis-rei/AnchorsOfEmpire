/**
 * ========================================
 * CLASSIFICATION SCREEN - Core Puzzle!
 * ========================================
 * 
 * Players calculate D = M / V
 * Then predict: SINK or FLOAT?
 */

package ui;

import javax.swing.*;
import java.awt.*;
import core.*;

public class ClassificationScreen extends ScreenPanel {
    
    private JLabel itemName, massLabel, volumeLabel, feedbackLabel;
    private JTextField densityInput;
    
    public ClassificationScreen(GameState gameState, GameWindow gameWindow) {
        super(gameState, gameWindow);
        setName(GameWindow.SCREEN_CLASSIFY);
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        
        // Header
        JPanel header = createTransparentPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        JLabel title = createTitle("⚖ Classification");
        title.setAlignmentX(CENTER_ALIGNMENT);
        header.add(title);
        add(header, BorderLayout.NORTH);
        
        // Center: Item + Calculation
        JPanel center = createTransparentPanel();
        center.setLayout(new GridLayout(1, 2, 30, 0));
        center.add(createItemPanel());
        center.add(createCalcPanel());
        add(center, BorderLayout.CENTER);
        
        // Prediction buttons
        add(createPredictionPanel(), BorderLayout.SOUTH);
    }
    
    private JPanel createItemPanel() {
        JPanel p = createStyledPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        itemName = new JLabel("---", SwingConstants.CENTER);
        itemName.setFont(HEADING_FONT);
        itemName.setForeground(GOLD_COLOR);
        itemName.setAlignmentX(CENTER_ALIGNMENT);
        p.add(itemName);
        
        p.add(Box.createRigidArea(new Dimension(0, 20)));
        
        JLabel accIcon = new JLabel("📊", SwingConstants.CENTER);
        accIcon.setFont(new Font("Serif", Font.PLAIN, 50));
        accIcon.setAlignmentX(CENTER_ALIGNMENT);
        p.add(accIcon);
        
        p.add(Box.createRigidArea(new Dimension(0, 20)));
        
        JLabel dataTitle = new JLabel("Measurements", SwingConstants.CENTER);
        dataTitle.setFont(BODY_FONT);
        dataTitle.setForeground(GOLD_COLOR);
        dataTitle.setAlignmentX(CENTER_ALIGNMENT);
        p.add(dataTitle);
        
        massLabel = new JLabel("Mass: --- kg", SwingConstants.CENTER);
        massLabel.setFont(new Font("Monospaced", Font.BOLD, 16));
        massLabel.setForeground(new Color(76, 175, 80));
        massLabel.setAlignmentX(CENTER_ALIGNMENT);
        p.add(massLabel);
        
        volumeLabel = new JLabel("Volume: --- m³", SwingConstants.CENTER);
        volumeLabel.setFont(new Font("Monospaced", Font.BOLD, 16));
        volumeLabel.setForeground(new Color(76, 175, 80));
        volumeLabel.setAlignmentX(CENTER_ALIGNMENT);
        p.add(volumeLabel);
        
        return p;
    }
    
    private JPanel createCalcPanel() {
        JPanel p = createStyledPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        p.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JLabel calcTitle = new JLabel("Calculate Density", SwingConstants.CENTER);
        calcTitle.setFont(HEADING_FONT);
        calcTitle.setForeground(GOLD_COLOR);
        calcTitle.setAlignmentX(CENTER_ALIGNMENT);
        p.add(calcTitle);
        
        p.add(Box.createRigidArea(new Dimension(0, 15)));
        
        JLabel formula = new JLabel("D = M ÷ V", SwingConstants.CENTER);
        formula.setFont(new Font("Monospaced", Font.BOLD, 28));
        formula.setForeground(new Color(76, 175, 80));
        formula.setAlignmentX(CENTER_ALIGNMENT);
        p.add(formula);
        
        p.add(Box.createRigidArea(new Dimension(0, 20)));
        
        JPanel inputRow = createTransparentPanel();
        densityInput = new JTextField(10);
        densityInput.setFont(new Font("Monospaced", Font.BOLD, 18));
        densityInput.setHorizontalAlignment(JTextField.CENTER);
        inputRow.add(densityInput);
        inputRow.add(new JLabel("kg/m³"));
        p.add(inputRow);
        
        feedbackLabel = new JLabel(" ", SwingConstants.CENTER);
        feedbackLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
        feedbackLabel.setAlignmentX(CENTER_ALIGNMENT);
        p.add(feedbackLabel);
        
        p.add(Box.createRigidArea(new Dimension(0, 15)));
        
        JButton hintBtn = new JButton("🧠 Ask The Knower");
        hintBtn.setAlignmentX(CENTER_ALIGNMENT);
        hintBtn.addActionListener(e -> showHint());
        p.add(hintBtn);
        
        densityInput.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent e) {
                checkDensity();
            }
        });
        
        return p;
    }
    
    private JPanel createPredictionPanel() {
        JPanel p = createTransparentPanel();
        p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        
        JLabel predTitle = new JLabel("Your Prediction", SwingConstants.CENTER);
        predTitle.setFont(HEADING_FONT);
        predTitle.setForeground(GOLD_COLOR);
        predTitle.setAlignmentX(CENTER_ALIGNMENT);
        p.add(predTitle);
        
        JPanel btns = createTransparentPanel();
        btns.setLayout(new FlowLayout(FlowLayout.CENTER, 50, 10));
        
        JButton sinkBtn = new JButton("<html><center>⚓<br>SINK</center></html>");
        sinkBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        sinkBtn.setPreferredSize(new Dimension(120, 80));
        sinkBtn.setBackground(new Color(21, 101, 192));
        sinkBtn.setForeground(Color.WHITE);
        sinkBtn.addActionListener(e -> predict(true));
        btns.add(sinkBtn);
        
        JButton floatBtn = new JButton("<html><center>📦<br>FLOAT</center></html>");
        floatBtn.setFont(new Font("SansSerif", Font.BOLD, 14));
        floatBtn.setPreferredSize(new Dimension(120, 80));
        floatBtn.setBackground(new Color(46, 125, 50));
        floatBtn.setForeground(Color.WHITE);
        floatBtn.addActionListener(e -> predict(false));
        btns.add(floatBtn);
        
        p.add(btns);
        return p;
    }
    
    @Override
    public void onShow() {
        super.onShow();
        SiegeItem item = gameState.getCurrentItem();
        if (item != null) {
            itemName.setText(item.getName());
            massLabel.setText("Mass: " + item.getMass() + " kg");
            volumeLabel.setText("Volume: " + item.getVolume() + " m³");
        }
        densityInput.setText("");
        feedbackLabel.setText(" ");
    }
    
    private void checkDensity() {
        SiegeItem item = gameState.getCurrentItem();
        if (item == null) return;
        try {
            double user = Double.parseDouble(densityInput.getText());
            double actual = item.calculateDensity();
            if (Math.abs(user - actual) <= actual * 0.1) {
                feedbackLabel.setText("✓ Correct!");
                feedbackLabel.setForeground(new Color(76, 175, 80));
            } else {
                feedbackLabel.setText("✗ Check your math");
                feedbackLabel.setForeground(new Color(244, 67, 54));
            }
        } catch (Exception e) {
            feedbackLabel.setText(" ");
        }
    }
    
    private void showHint() {
        JOptionPane.showMessageDialog(this,
            "D = M / V\nWater = 1000 kg/m³\nD > 1000 → SINKS\nD < 1000 → FLOATS",
            "🧠 The Knower", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void predict(boolean sink) {
        System.setProperty("game.prediction", sink ? "sink" : "float");
        goTo(GameWindow.SCREEN_HARBOR);
    }
}

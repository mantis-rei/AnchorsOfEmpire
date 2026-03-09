/**
 * ========================================
 * INTEL SCREEN - Spy Report
 * ========================================
 */

package ui;

import javax.swing.*;
import java.awt.*;
import core.*;

public class IntelScreen extends ScreenPanel {
    
    private JLabel territoryLabel;
    private JTextArea messageArea;
    private JButton proceedBtn;
    
    public IntelScreen(GameState gameState, GameWindow gameWindow) {
        super(gameState, gameWindow);
        setName(GameWindow.SCREEN_INTEL);
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));
        
        // Header
        JPanel header = createTransparentPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));
        JLabel title = createTitle("🕵 Intelligence Report");
        title.setAlignmentX(CENTER_ALIGNMENT);
        header.add(title);
        territoryLabel = createText("Raiding: ---");
        territoryLabel.setAlignmentX(CENTER_ALIGNMENT);
        header.add(territoryLabel);
        add(header, BorderLayout.NORTH);
        
        // Message scroll
        JPanel scroll = new JPanel(new BorderLayout());
        scroll.setBackground(new Color(212, 197, 169));
        scroll.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(139, 119, 101), 3),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)));
        
        messageArea = new JTextArea("Decrypting...");
        messageArea.setFont(new Font("Serif", Font.PLAIN, 16));
        messageArea.setForeground(new Color(44, 24, 16));
        messageArea.setBackground(new Color(212, 197, 169));
        messageArea.setLineWrap(true);
        messageArea.setWrapStyleWord(true);
        messageArea.setEditable(false);
        scroll.add(messageArea, BorderLayout.CENTER);
        add(scroll, BorderLayout.CENTER);
        
        // Button
        JPanel footer = createTransparentPanel();
        proceedBtn = createButton("📊 Proceed to Classification");
        proceedBtn.setEnabled(false);
        proceedBtn.addActionListener(e -> goTo(GameWindow.SCREEN_CLASSIFY));
        footer.add(proceedBtn);
        add(footer, BorderLayout.SOUTH);
    }
    
    @Override
    public void onShow() {
        super.onShow();
        Territory t = gameState.getSelectedTerritory();
        if (t != null) territoryLabel.setText("Raiding: " + t.getName());
        
        proceedBtn.setEnabled(false);
        messageArea.setText("Decrypting message...");
        
        Timer timer = new Timer(2000, e -> {
            showMessage();
            proceedBtn.setEnabled(true);
        });
        timer.setRepeats(false);
        timer.start();
    }
    
    private void showMessage() {
        SiegeItem item = gameState.getCurrentItem();
        if (item == null) return;
        String msg = "\"General, our scouts have returned...\"\n\n" +
                    getDescription(item) +
                    "\n\n\"Classify this item wisely.\"";
        messageArea.setText(msg);
    }
    
    private String getDescription(SiegeItem item) {
        switch (item.getName()) {
            case "Wooden Chest": return "A weathered oak chest. Modest weight for its size.";
            case "Iron Cannonball": return "A solid iron sphere. Small but remarkably heavy.";
            case "Bronze Statue": return "A bronze idol. Dense and formidable.";
            case "Cork Barrel": return "A sealed barrel. Surprisingly light.";
            case "Gold Shield": return "A gold-plated shield. Small but incredibly dense.";
            case "Hollow Log": return "A hollowed trunk. More air than wood.";
            case "Stone Anchor": return "A massive stone anchor. The weight of mountains.";
            case "Oil Amphora": return "A vessel of olive oil. Lighter than expected.";
            case "Lead Ingot": return "Pure lead. One of the heaviest metals.";
            case "Pine Raft": return "A pine wood raft. Built to ride waves.";
            case "Mercury Flask": return "Liquid mercury. Dense as lead.";
            case "Pumice Stone": return "Volcanic rock. Defies its stony nature.";
            default: return "Analyze carefully.";
        }
    }
}

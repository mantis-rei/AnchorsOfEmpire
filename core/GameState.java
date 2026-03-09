/**
 * ========================================
 * GAME STATE - The Brain of the Game
 * ========================================
 * 
 * Stores ALL game data:
 * - Faction choice
 * - Power levels
 * - Territories
 * - Current progress
 */

package core;

import java.util.ArrayList;
import java.util.List;

public class GameState {
    
    // Faction
    private Empire chosenEmpire;
    
    // Power
    private int playerPower = 50;
    private int enemyPower = 50;
    public static final int MAX_POWER = 100;
    
    // Territories
    private List<Territory> territories;
    
    // Current session
    private SiegeItem currentItem;
    private Territory selectedTerritory;
    private int correctPredictions = 0;
    private int wrongPredictions = 0;
    
    public GameState() {
        territories = new ArrayList<>();
        territories.add(new Territory(1, "Shore of Carthage", 1));
        territories.add(new Territory(2, "Bay of Alexandria", 2));
        territories.add(new Territory(3, "Port of Syracuse", 3));
        territories.add(new Territory(4, "Harbor of Constantinople", 4));
        territories.add(new Territory(5, "Strait of Gibraltar", 5));
        territories.add(new Territory(6, "Isle of Rhodes", 6));
    }
    
    // ============================================
    // FACTION METHODS
    // ============================================
    
    public void setEmpire(Empire empire) {
        this.chosenEmpire = empire;
    }
    
    public Empire getEmpire() {
        return chosenEmpire;
    }
    
    // ============================================
    // POWER METHODS
    // ============================================
    
    public int getPlayerPower() { return playerPower; }
    public int getEnemyPower() { return enemyPower; }
    
    /**
     * Update power after prediction
     * @param isCorrect true if prediction was correct
     */
    public void updatePower(boolean isCorrect) {
        if (isCorrect) {
            playerPower = Math.min(MAX_POWER, playerPower + 10);
            correctPredictions++;
        } else {
            playerPower = Math.max(0, playerPower - 5);
            enemyPower = Math.min(MAX_POWER, enemyPower + 5);
            wrongPredictions++;
        }
    }
    
    // ============================================
    // TERRITORY METHODS
    // ============================================
    
    public List<Territory> getTerritories() { return territories; }
    
    public void conquerTerritory(int id) {
        for (Territory t : territories) {
            if (t.getId() == id) {
                t.setConquered(true);
                break;
            }
        }
    }
    
    public int getConqueredCount() {
        int count = 0;
        for (Territory t : territories) {
            if (t.isConquered()) count++;
        }
        return count;
    }
    
    // ============================================
    // GAME STATE CHECKS
    // ============================================
    
    public boolean isVictory() {
        return getConqueredCount() == territories.size();
    }
    
    public boolean isDefeat() {
        return playerPower <= 0;
    }
    
    // ============================================
    // CURRENT SESSION
    // ============================================
    
    public SiegeItem getCurrentItem() { return currentItem; }
    public void setCurrentItem(SiegeItem item) { this.currentItem = item; }
    
    public Territory getSelectedTerritory() { return selectedTerritory; }
    public void setSelectedTerritory(Territory t) { this.selectedTerritory = t; }
    
    public int getCorrectPredictions() { return correctPredictions; }
    public int getWrongPredictions() { return wrongPredictions; }
    
    // ============================================
    // RESET
    // ============================================
    
    public void reset() {
        chosenEmpire = null;
        playerPower = 50;
        enemyPower = 50;
        correctPredictions = 0;
        wrongPredictions = 0;
        currentItem = null;
        selectedTerritory = null;
        for (Territory t : territories) {
            t.setConquered(false);
        }
    }
}

/**
 * ========================================
 * TERRITORY - A region on the map
 * ========================================
 */

package core;

public class Territory {
    private int id;
    private String name;
    private int difficulty;
    private boolean conquered;
    
    public Territory(int id, String name, int difficulty) {
        this.id = id;
        this.name = name;
        this.difficulty = difficulty;
        this.conquered = false;
    }
    
    public int getId() { return id; }
    public String getName() { return name; }
    public int getDifficulty() { return difficulty; }
    public boolean isConquered() { return conquered; }
    public void setConquered(boolean c) { this.conquered = c; }
}

/**
 * ========================================
 * SIEGE ITEM - The Physics Object
 * ========================================
 * 
 * ╔══════════════════════════════════════════╗
 * ║  CORE PHYSICS FORMULA:                  ║
 * ║                                          ║
 * ║  Density = Mass ÷ Volume                ║
 * ║           D = M / V                     ║
 * ║                                          ║
 * ║  Water Density = 1000 kg/m³             ║
 * ║                                          ║
 * ║  If D > 1000 → SINKS                    ║
 * ║  If D < 1000 → FLOATS                   ║
 * ╚══════════════════════════════════════════╝
 */

package core;

import java.awt.Color;

public class SiegeItem {
    
    /** Water density constant: 1000 kg/m³ */
    public static final double WATER_DENSITY = 1000.0;
    
    private String name;
    private double mass;        // kg
    private double volume;      // m³
    private String description;
    private Color color;
    private String shape;       // "rectangle", "circle", "triangle"
    
    public SiegeItem(String name, double mass, double volume, 
                     String description, Color color, String shape) {
        this.name = name;
        this.mass = mass;
        this.volume = volume;
        this.description = description;
        this.color = color;
        this.shape = shape;
    }
    
    // ============================================
    // KEY PHYSICS METHODS
    // ============================================
    
    /**
     * Calculate density: D = M / V
     * This is Archimedes' principle!
     */
    public double calculateDensity() {
        return mass / volume;
    }
    
    /**
     * Does this item sink?
     * Rule: Density > 1000 kg/m³ → SINKS
     */
    public boolean sinks() {
        return calculateDensity() > WATER_DENSITY;
    }
    
    public String getClassification() {
        return sinks() ? "ANCHOR WEAPON" : "LOOT";
    }
    
    // Getters
    public String getName() { return name; }
    public double getMass() { return mass; }
    public double getVolume() { return volume; }
    public String getDescription() { return description; }
    public Color getColor() { return color; }
    public String getShape() { return shape; }
    
    // ============================================
    // PRE-DEFINED ITEMS BY DIFFICULTY
    // ============================================
    
    public static SiegeItem getRandomItem(int difficulty) {
        SiegeItem[][] items = {
            // Level 1 - Easy
            {
                new SiegeItem("Wooden Chest", 50, 0.1,
                    "A weathered oak chest", new Color(139, 69, 19), "rectangle"),
                new SiegeItem("Iron Cannonball", 25, 0.003,
                    "A solid iron sphere", new Color(74, 74, 74), "circle")
            },
            // Level 2
            {
                new SiegeItem("Bronze Statue", 80, 0.01,
                    "A bronze idol", new Color(205, 127, 50), "rectangle"),
                new SiegeItem("Cork Barrel", 30, 0.15,
                    "A sealed barrel", new Color(222, 184, 135), "rectangle")
            },
            // Level 3
            {
                new SiegeItem("Gold Shield", 45, 0.003,
                    "A ceremonial gold shield", new Color(255, 215, 0), "circle"),
                new SiegeItem("Hollow Log", 20, 0.08,
                    "A hollowed tree trunk", new Color(74, 55, 40), "rectangle")
            },
            // Level 4
            {
                new SiegeItem("Stone Anchor", 150, 0.05,
                    "A massive stone anchor", new Color(105, 105, 105), "triangle"),
                new SiegeItem("Oil Amphora", 25, 0.035,
                    "A clay vessel with oil", new Color(196, 164, 132), "rectangle")
            },
            // Level 5
            {
                new SiegeItem("Lead Ingot", 100, 0.009,
                    "A bar of pure lead", new Color(92, 92, 92), "rectangle"),
                new SiegeItem("Pine Raft", 40, 0.12,
                    "A small pine raft", new Color(222, 184, 135), "rectangle")
            },
            // Level 6
            {
                new SiegeItem("Mercury Flask", 120, 0.009,
                    "Liquid mercury container", new Color(192, 192, 192), "circle"),
                new SiegeItem("Pumice Stone", 5, 0.01,
                    "Volcanic rock", new Color(220, 220, 220), "circle")
            }
        };
        
        int level = Math.max(1, Math.min(6, difficulty)) - 1;
        int idx = (int)(Math.random() * items[level].length);
        return items[level][idx];
    }
}

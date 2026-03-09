/**
 * ========================================
 * EMPIRE - Faction Definitions
 * ========================================
 * 
 * Two playable factions:
 * - Almohad Dynasty (Green/Gold) - Better hints
 * - Pax Romana (Red/White) - More power
 */

package core;

import java.awt.Color;

public class Empire {
    
    private String name;
    private String philosophy;
    private Color primaryColor;
    private Color secondaryColor;
    private Color backgroundColor;
    private String bonusType;
    private double bonusValue;
    
    // Character names
    private String commanderName;
    private String spyName;
    private String accountantName;
    private String knowerName;
    
    // Image paths (relative to Assets/Images/)
    private String commanderImage;
    private String spyImage;
    private String accountantImage;
    private String knowerImage;
    private String emblemImage;
    private String homeInteriorImage;
    private String homeExteriorImage;
    private String shipsImage;
    
    public Empire(String name, String philosophy,
                  Color primary, Color secondary, Color background,
                  String bonusType, double bonusValue) {
        this.name = name;
        this.philosophy = philosophy;
        this.primaryColor = primary;
        this.secondaryColor = secondary;
        this.backgroundColor = background;
        this.bonusType = bonusType;
        this.bonusValue = bonusValue;
    }
    
    // Getters
    public String getName() { return name; }
    public String getPhilosophy() { return philosophy; }
    public Color getPrimaryColor() { return primaryColor; }
    public Color getSecondaryColor() { return secondaryColor; }
    public Color getBackgroundColor() { return backgroundColor; }
    public String getBonusType() { return bonusType; }
    public double getBonusValue() { return bonusValue; }
    
    public String getCommanderName() { return commanderName; }
    public String getSpyName() { return spyName; }
    public String getAccountantName() { return accountantName; }
    public String getKnowerName() { return knowerName; }
    
    public String getCommanderImage() { return commanderImage; }
    public String getSpyImage() { return spyImage; }
    public String getAccountantImage() { return accountantImage; }
    public String getKnowerImage() { return knowerImage; }
    public String getEmblemImage() { return emblemImage; }
    
    public void setCharacters(String commander, String spy, 
                              String accountant, String knower) {
        this.commanderName = commander;
        this.spyName = spy;
        this.accountantName = accountant;
        this.knowerName = knower;
    }
    
    public void setImages(String commander, String spy,
                         String accountant, String knower, String emblem) {
        this.commanderImage = "Assets/Images/" + commander;
        this.spyImage = "Assets/Images/" + spy;
        this.accountantImage = "Assets/Images/" + accountant;
        this.knowerImage = "Assets/Images/" + knower;
        this.emblemImage = "Assets/Images/" + emblem;
    }
    
    // ============================================
    // FACTORY METHODS
    // ============================================
    
    public static Empire createAlmohad() {
        Empire e = new Empire(
            "Almohad Dynasty",
            "Knowledge through geometry. Victory through wisdom.",
            new Color(27, 94, 32),    // Deep Green
            new Color(255, 215, 0),   // Gold
            new Color(13, 40, 24),    // Dark Green
            "hints", 1.5
        );
        e.setCharacters("General Al-Mansur", "Shadow of the Maghreb",
                       "Ibn al-Banna", "The Scholar of Fez");
        e.setImages("AlmCommander.png", "AlmSpy.png", 
                   "AlmScholar.png", "AlmKnowler.png", "AlmCaliphate.png");
        return e;
    }
    
    public static Empire createRomana() {
        Empire e = new Empire(
            "Pax Romana",
            "Strength through discipline. Empire through order.",
            new Color(183, 28, 28),   // Deep Red
            new Color(250, 250, 250), // Marble White
            new Color(26, 10, 10),    // Dark Red
            "power", 1.25
        );
        e.setCharacters("Legatus Maximus", "The Frumentarius",
                       "Quaestor Marcus", "Archimedes' Heir");
        e.setImages("RomaCommander.png", "RomaSpy.png",
                   "RomaQuestor.png", "RomaKnowler.png", "RomaEmblem.png");
        return e;
    }
}

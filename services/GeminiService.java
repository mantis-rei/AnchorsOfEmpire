/**
 * ========================================
 * GEMINI SERVICE - AI Integration
 * ========================================
 * 
 * 🔑 API KEY is read from environment variable!
 * 
 * Set it in Replit Secrets or system environment:
 *   GEMINI_API_KEY=your_key_here
 */

package services;

import core.SiegeItem;

public class GeminiService {
    
    // ╔══════════════════════════════════════╗
    // ║  🔑 API KEY FROM ENVIRONMENT        ║
    // ╚══════════════════════════════════════╝
    
    /**
     * Get API key from environment variable
     * In Replit: Add to "Secrets" tab
     * Locally: Set GEMINI_API_KEY environment variable
     */
    private static String getApiKey() {
        return System.getenv("GEMINI_API_KEY");
    }
    
    public static boolean isConfigured() {
        String key = getApiKey();
        return key != null && !key.isEmpty();
    }
    
    public static String getHint(SiegeItem item) {
        if (!isConfigured()) return getFallbackHint(item);
        // API call would go here
        return getFallbackHint(item);
    }
    
    private static String getFallbackHint(SiegeItem item) {
        double ratio = item.calculateDensity() / 1000;
        if (ratio > 2) return "So dense, it seeks the ocean floor.";
        if (ratio > 1.2) return "Heavy burden for the waters.";
        if (ratio > 1) return "Scales tip toward the depths.";
        if (ratio > 0.8) return "Light companion for the waves.";
        return "Lightness defies the deep.";
    }
    
    public static String getFormula() {
        return "D = M / V\nWater = 1000 kg/m³\nD > 1000 → SINKS\nD < 1000 → FLOATS";
    }
}

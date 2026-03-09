/**
 * ========================================
 * PHYSICS ENGINE - Buoyancy Simulation
 * ========================================
 * 
 * Simulates:
 * - Gravity pulling objects down
 * - Buoyancy force in water
 * - Splash particles on impact
 */

package core;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class PhysicsEngine {
    
    // Physics constants
    public static final double GRAVITY = 0.5;
    public static final double WATER_DENSITY = 1000.0;
    public static final double DRAG = 0.05;
    public static final double BUOYANCY = 0.8;
    
    // Simulation state
    private SiegeItem item;
    private double itemX, itemY;
    private double velocityY;
    private boolean inWater, settled;
    private int waterLevel;
    private double waveTime = 0;
    
    // Particles
    private List<Particle> particles = new ArrayList<>();
    
    public void startSimulation(SiegeItem item, int startX, int waterY) {
        this.item = item;
        this.itemX = startX;
        this.itemY = 50;
        this.velocityY = 0;
        this.inWater = false;
        this.settled = false;
        this.waterLevel = waterY;
        this.particles.clear();
    }
    
    public void update() {
        if (settled || item == null) return;
        
        int size = 50;
        double itemBottom = itemY + size / 2;
        double waveOffset = Math.sin(itemX * 0.02 + waveTime) * 5;
        double waterSurface = waterLevel + waveOffset;
        
        // First water contact
        if (!inWater && itemBottom > waterSurface) {
            inWater = true;
            createSplash();
        }
        
        if (inWater) {
            double submerged = Math.min(1.0, Math.max(0, (itemBottom - waterSurface) / size));
            double buoyancy = submerged * BUOYANCY * (WATER_DENSITY / item.calculateDensity() - 1);
            
            velocityY += GRAVITY;
            velocityY -= buoyancy;
            velocityY *= (1 - DRAG * submerged);
            
            if (Math.abs(velocityY) < 0.1) {
                if (item.sinks()) {
                    if (itemY >= 350) {
                        velocityY = 0;
                        itemY = 350;
                        settled = true;
                    }
                } else {
                    velocityY *= 0.9;
                    if (Math.abs(velocityY) < 0.05) settled = true;
                }
            }
        } else {
            velocityY += GRAVITY;
        }
        
        velocityY = Math.min(velocityY, 8);
        itemY += velocityY;
        waveTime += 0.05;
        updateParticles();
    }
    
    private void createSplash() {
        for (int i = 0; i < 20; i++) {
            double angle = -Math.PI/2 + (Math.random() - 0.5) * Math.PI * 0.8;
            double speed = 3 + Math.random() * 5;
            particles.add(new Particle(itemX, waterLevel,
                Math.cos(angle) * speed, Math.sin(angle) * speed));
        }
    }
    
    private void updateParticles() {
        for (int i = particles.size() - 1; i >= 0; i--) {
            Particle p = particles.get(i);
            p.update();
            if (p.alpha <= 0) particles.remove(i);
        }
    }
    
    public void render(Graphics2D g, int width, int height) {
        // Sky
        g.setColor(new Color(135, 206, 235));
        g.fillRect(0, 0, width, waterLevel);
        
        // Dock
        g.setColor(new Color(139, 69, 19));
        g.fillRect(0, waterLevel - 30, 80, height);
        
        // Water
        drawWater(g, width, height);
        
        // Item
        if (item != null) drawItem(g);
        
        // Particles
        for (Particle p : particles) p.render(g);
    }
    
    private void drawWater(Graphics2D g, int width, int height) {
        GradientPaint gradient = new GradientPaint(
            0, waterLevel, new Color(30, 144, 255, 200),
            0, height, new Color(0, 50, 100));
        g.setPaint(gradient);
        
        int[] xPts = new int[width/5 + 3];
        int[] yPts = new int[width/5 + 3];
        int idx = 0;
        
        for (int x = 0; x <= width; x += 5) {
            double wy = waterLevel + Math.sin(x * 0.02 + waveTime) * 5;
            xPts[idx] = x;
            yPts[idx] = (int) wy;
            idx++;
        }
        xPts[idx] = width; yPts[idx] = height; idx++;
        xPts[idx] = 0; yPts[idx] = height; idx++;
        
        g.fillPolygon(xPts, yPts, idx);
    }
    
    private void drawItem(Graphics2D g) {
        int size = 50;
        int x = (int) itemX, y = (int) itemY;
        
        g.setColor(item.getColor());
        switch (item.getShape()) {
            case "circle":
                g.fillOval(x - size/2, y - size/2, size, size);
                g.setColor(Color.BLACK);
                g.drawOval(x - size/2, y - size/2, size, size);
                break;
            case "triangle":
                int[] tx = {x, x + size/2, x - size/2};
                int[] ty = {y - size/2, y + size/2, y + size/2};
                g.fillPolygon(tx, ty, 3);
                g.setColor(Color.BLACK);
                g.drawPolygon(tx, ty, 3);
                break;
            default:
                g.fillRect(x - size/2, y - size/2, size, size);
                g.setColor(Color.BLACK);
                g.drawRect(x - size/2, y - size/2, size, size);
        }
    }
    
    public boolean isSettled() { return settled; }
    public boolean didSink() { return item != null && item.sinks(); }
    
    // Inner class: Particle
    private class Particle {
        double x, y, vx, vy, alpha = 1.0;
        int size = 3 + (int)(Math.random() * 4);
        
        Particle(double x, double y, double vx, double vy) {
            this.x = x; this.y = y; this.vx = vx; this.vy = vy;
        }
        
        void update() {
            vy += 0.3; x += vx; y += vy; alpha -= 0.02;
        }
        
        void render(Graphics2D g) {
            g.setColor(new Color(100, 180, 255, (int)(alpha * 255)));
            g.fillOval((int)x - size/2, (int)y - size/2, size, size);
        }
    }
}

package entities.enemies;

import entities.Enemy;
import java.awt.*;

public class FourthType extends Enemy {
    private double speed;
    private long spawnTime;
    private int initialWidth = 85;
    private int currentWidth;
    private long lastGrowthTime;

    public FourthType(int x, int y, long duration, double speed) {
        super(x, y, duration, speed);
        this.speed = speed;
        this.spawnTime = System.currentTimeMillis();
        this.lastGrowthTime = System.currentTimeMillis();
        this.currentWidth = initialWidth;
    }

    @Override
    protected Color getColor() {
        return Color.decode("#3B82F6");
    }

    @Override
    protected int getWidth() {
        return currentWidth;
    }

    @Override
    public int getHeight() {
        return getWidth();
    }

    @Override
    public Rectangle getBounds() {
        return new Rectangle(getX(), getY(), getWidth(), getHeight());
    }

    @Override
    public void update(double delta) {
        if (isVisible()) {
            long currentTime = System.currentTimeMillis();
            if (currentTime - lastGrowthTime >= 1000) {
                int growthAmount = 12;
                currentWidth += growthAmount;
                setX(getX() - growthAmount / 2);
                setY(getY() - growthAmount / 2);
                lastGrowthTime = currentTime;
            }
            if (currentWidth > 200) {
                currentWidth = 200;
            }
        }
        updateVisibility();
    }
}
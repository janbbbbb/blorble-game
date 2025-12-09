package entities.enemies;

import entities.Enemy;
import game.GamePanel;
import java.awt.*;

public class FirstType extends Enemy {
    private double speed;
    private GamePanel gamePanel;

    public FirstType(int x, int y, long duration, double speed, GamePanel gamePanel) {
        super(x, y, duration, speed);
        this.speed = speed;
        this.gamePanel = gamePanel;
    }

    @Override
    protected Color getColor() {
        return Color.decode("#FF6347");
    }

    @Override
    protected int getWidth() {
        return 40;
    }

    @Override
    public Rectangle getBounds() {
        return new Rectangle(getX(),getY(),getWidth(),getHeight());
    }

    @Override
    public void update(double delta) {
        if (isVisible()) {
            int playerX = gamePanel.getPlayerBounds().x + gamePanel.getPlayerBounds().width / 2;
            int playerY = gamePanel.getPlayerBounds().y + gamePanel.getPlayerBounds().height / 2;
            int enemyX = getX() + getWidth() / 2;
            int enemyY = getY() + getHeight() / 2;

            double angle = Math.atan2(playerY - enemyY, playerX - enemyX);
            double dx = Math.cos(angle) * speed * delta;
            double dy = Math.sin(angle) * speed * delta;

            setX((int) (getX() + dx));
            setY((int) (getY() + dy));
        }
        updateVisibility();
    }
}
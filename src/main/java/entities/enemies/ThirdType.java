package entities.enemies;

import entities.Enemy;
import entities.Player;
import java.awt.*;

public class ThirdType extends Enemy {
    private double speed;

    public ThirdType(int x, int y, long duration, double speed) {
        super(x, y, duration, speed);
        this.speed = speed;
    }

    @Override
    protected Color getColor() {
        return Color.decode("#FF8C00");
    }

    @Override
    protected int getWidth() {
        return 25;
    }

    @Override
    public Rectangle getBounds() {
        return new Rectangle(getX(), getY(), getWidth(), getHeight());
    }

    @Override
    public void update(double delta) {
        if (isVisible()) {
            setX((int) (getX() + speed * delta));
        }
        updateVisibility();
    }

    public void thirdTypeCollision(Player player, long slowDownDuration) { //kolizja z trzecim typem
        player.slowDown(slowDownDuration);
        disappear();
    }
}


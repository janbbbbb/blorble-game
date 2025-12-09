package entities.enemies;

import entities.Enemy;
import entities.Player;
import java.awt.*;

public class FifthType extends Enemy {
    private double speed;

    public FifthType(int x, int y, long duration, double speed) {
        super(x, y, duration, speed);
        this.speed = speed;
    }

    @Override
    protected Color getColor() {
        return Color.decode("#FF1493");
    }

    @Override
    protected int getWidth() {
        return 35;
    }

    @Override
    public Rectangle getBounds() {
        return new Rectangle(getX(), getY(), getWidth(), getHeight());
    }

    @Override
    public void update(double delta) {
        updateVisibility();
    }

    public void fifthTypeCollision(Player player, long enlargementDuration) { //kolizja z piątym typem
        player.enlarge(enlargementDuration);
        disappear();
    }
}


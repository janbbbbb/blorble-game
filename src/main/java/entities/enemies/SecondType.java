package entities.enemies;

import entities.Enemy;
import java.awt.*;

public class SecondType extends Enemy {
    private double speed;
    private double angle; //aktualny kąt
    private int centerX; //x środka okręgu
    private int centerY; //y śrdoka okręgu
    private int radius; //promień okręgu

    public SecondType(int x, int y, long duration, double speed) {
        super(x, y, duration, speed);
        this.speed = speed;
        this.angle = 0;
        this.centerX = x;
        this.centerY = y;
        this.radius = 60; //promień okręgu (tor ruchu)
    }

    @Override
    protected Color getColor() {
        return Color.decode("#B8860B");
    }

    @Override
    protected int getWidth() {
        return 70;
    }

    @Override
    public Rectangle getBounds() {
        return new Rectangle(getX(), getY(), getWidth(), getHeight());
    }

    @Override
    public void update(double delta) {
        if (isVisible()) {
            angle += speed * delta; //zwiększanie kąta

            //oblicznie nowej pozycji na okręgu
            int newX = (int) (centerX + radius * Math.cos(angle));
            int newY = (int) (centerY + radius * Math.sin(angle));

            setX(newX);
            setY(newY);
        }
        updateVisibility();
    }
}
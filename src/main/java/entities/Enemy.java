package entities;

import java.awt.*;

public abstract class Enemy extends Entity implements Drawable {
    private boolean isVisible;
    private long duration;
    private double speed;
    private long spawnTime;
    private float opacity;
    private long disappearStartTime;
    private boolean shouldDisappear = false;

    public Enemy(int x, int y,  long duration, double speed) {
        super(x, y);
        this.isVisible = false;
        this.duration = duration;
        this.speed = speed;
        this.spawnTime = System.currentTimeMillis();
        this.opacity = 0f;
        this.disappearStartTime = 0;
    }

    @Override
    public void draw(Graphics g) {
        if (isVisible) { //rysowanie tylko jeśli przeciwnik jest widoczny
            Graphics2D g2d = (Graphics2D) g;
            g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, opacity)); //ustawianie przezroczystości przeciwnika

            g2d.setColor(getColor());
            g2d.fillRect(getX(), getY(), getWidth(), getHeight());

            g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f)); //przywrócenie pełnej przezroczystości przeciwnika
        }
    }

    protected abstract Color getColor();

    protected abstract int getWidth();

    protected int getHeight(){
        return getWidth();
    }

    public boolean isVisible() {
        return isVisible;
    }

    public float getOpacity() {
        return opacity;
    }

    public void updateVisibility() { //sprawdzanie czy przeciwnik powinien być widoczny
        long currentTime = System.currentTimeMillis();
        long timeSinceSpawn = currentTime - spawnTime;

        if (!shouldDisappear) {
            isVisible = true;
            if (timeSinceSpawn < 1000) { //początkowa przezroczystość
                opacity = 0.25f;
            } else {
                opacity = 1.0f;
            }
            if (timeSinceSpawn >= duration) {
                disappear();
            }
        } else {
            if(System.currentTimeMillis() - disappearStartTime >= 1000){ //końcowa przezroczystość
                isVisible = false;
            }
        }
    }

    public void disappear() { //znikanie przeciwnika
        if (!shouldDisappear) {
            shouldDisappear = true;
            disappearStartTime = System.currentTimeMillis();
            opacity = 0.5f;
        }
    }

    public void update(double delta) { //aktualizowanie pozycji i widoczności
        if (isVisible) {
            setX((int) (getX() + speed * delta));
            updateVisibility();
        }
    }

    public abstract Rectangle getBounds();
}
package entities;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;
public class Player extends Entity implements Drawable {
    private int initialWidth = 60;
    private int initialHeight = 60;
    private int width = initialWidth;
    private int height = initialHeight;
    private String name;
    private Color color = Color.decode("#00FF00");
    private Color initialColor = Color.decode("#00FF00");
    private int initialSpeed = 10;
    private int speed = initialSpeed;
    private boolean isSlowed = false;
    private long slowEndTime = 0;

    private int enlargementRate = 20;
    private List<Enlargement> enlargements = new ArrayList<>();

    public enum Direction { //5 opcji
        NONE, UP, DOWN, LEFT, RIGHT
    }

    private Direction currentDirection = Direction.NONE; //domyślny kierunek

    //domyślne naciśnięcia przycisków
    private boolean leftPressed = false;
    private boolean rightPressed = false;
    private boolean upPressed = false;
    private boolean downPressed = false;

    public Player(int x, int y, String name) {
        super(x, y);
        this.width = initialWidth;
        this.height = initialHeight;
        this.name = name;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public Direction getCurrentDirection() {
        return currentDirection;
    }

    //ruch gracza (który przycisk naciśnięty)
    public void keyPressed(int key) {
        Direction newDirection = Direction.NONE;
        if (key == KeyEvent.VK_W) {
            upPressed = true;
            downPressed = false;
            newDirection = Direction.UP;
        } else if (key == KeyEvent.VK_S) {
            downPressed = true;
            upPressed = false;
            newDirection = Direction.DOWN;
        } else if (key == KeyEvent.VK_A) {
            leftPressed = true;
            rightPressed = false;
            newDirection = Direction.LEFT;
        } else if (key == KeyEvent.VK_D) {
            rightPressed = true;
            leftPressed = false;
            newDirection = Direction.RIGHT;
        }

        if (newDirection != Direction.NONE) {
            currentDirection = newDirection;
        }
    }

    //ruch gracza (który przycisk puszczony)
    public void keyReleased(int key) {
        if (key == KeyEvent.VK_W) {
            upPressed = false;
        } else if (key == KeyEvent.VK_S) {
            downPressed = false;
        } else if (key == KeyEvent.VK_A) {
            leftPressed = false;
        } else if (key == KeyEvent.VK_D) {
            rightPressed = false;
        }

        if (!upPressed && !downPressed && !leftPressed && !rightPressed) {
            currentDirection = Direction.NONE;
        }
    }

    public void update(int panelWidth, int panelHeight) {
        //sprawdzanie czy spowolnienie minęło
        long currentTime = System.currentTimeMillis();
        if (isSlowed && currentTime > slowEndTime) {
            isSlowed = false;
            speed = initialSpeed; //przywrócenie początkowej prędkości
            color = initialColor; //przywrócenie początkowego koloru
        }

        //sprawdzanie powiększeń gracza
        List<Enlargement> toRemove = new ArrayList<>();
        for (Enlargement enlargement : enlargements) {
            if (currentTime > enlargement.endTime) {
                toRemove.add(enlargement);
            }
        }
        enlargements.removeAll(toRemove);

        //powiększanie gracza
        width = initialWidth; //początkowe wartości rozmiaru
        height = initialHeight;
        for (Enlargement enlargement : enlargements) {
            width += enlargementRate;
            height += enlargementRate;
        }

        //ruch na podstawie prędkości
        if (leftPressed) {
            setX((int) (getX() - speed));
        }
        if (rightPressed) {
            setX((int) (getX() + speed));
        }
        if (upPressed) {
            setY((int) (getY() - speed));
        }
        if (downPressed) {
            setY((int) (getY() + speed));
        }

        //zatrzymanie gracza na granicach ekranu
        if (getX() < 0) {
            setX(0);
        }
        if (getX() + width > panelWidth) {
            setX(panelWidth - width);
        }
        if (getY() < 0) {
            setY(0);
        }
        if (getY() + height > panelHeight) {
            setY(panelHeight - height);
        }
    }

    @Override
    public void draw(Graphics g) { //rysowanie gracza
        g.setColor(color);
        g.fillRect(getX(), getY(), width, height);
    }

    public Rectangle getBounds() {
        return new Rectangle(getX(), getY(), width, height);
    }

    public void slowDown(long duration) { //spowalnianie gracza
        isSlowed = true;
        speed = 5;
        slowEndTime = System.currentTimeMillis() + duration;
        color = Color.CYAN;
    }

    public void enlarge(long duration) { //powiększanie gracza
        enlargements.add(new Enlargement(System.currentTimeMillis() + duration, enlargementRate));
    }

    //wewnętrzna klasa do przechowywania informacji o powiekszeniach gracza (koniec powiększenia, ilość powiększeń)
    private static class Enlargement {
        long endTime;
        int amount;

        public Enlargement(long endTime, int amount) {
            this.endTime = endTime;
            this.amount = amount;
        }
    }

    //resetowanie gracza
    public void resetPlayer() {
        // Ustawienie flag na false w Player
        upPressed = false;
        downPressed = false;
        leftPressed = false;
        rightPressed = false;
        isSlowed = false;
        speed = initialSpeed;
        currentDirection = Direction.NONE;
        color = initialColor;
        enlargements.clear();
        height = initialHeight;
        width = initialWidth;
    }
}
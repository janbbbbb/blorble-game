package game;

import entities.Drawable;
import entities.Enemy;
import entities.Player;
import points.PointCounter;

import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.List;
import java.util.ArrayList;

public class GamePanel extends JPanel {
    private Player player;
    private boolean isPosInitialized = false;
    private List<Enemy> enemies;
    private String stopwatchText;
    private PointCounter pointCounter;
    private Timer timer;
    private Game game;

    public GamePanel(Player player, List<Enemy> enemies,Timer timer, PointCounter pointCounter, Game game) {
        this.player = player;
        this.enemies = enemies;
        this.timer = timer;
        this.pointCounter = pointCounter;
        this.game = game;

        setLayout(null); //wyłączenie domyślenego rozmieszczenia komponentów
        setFocusable(true); //umożliwienie interakcji
        setBackground(Color.decode("#333333"));

        addKeyListener(new KeyAdapter() { //odbieranie naciśnięć klawiatury
            @Override
            public void keyPressed(KeyEvent e) {
                player.keyPressed(e.getKeyCode());
            }

            @Override
            public void keyReleased(KeyEvent e) {
                player.keyReleased(e.getKeyCode());
            }
        });
    }

    public void setNewPointCounter(PointCounter pointCounter) {
        this.pointCounter = pointCounter;
    }

    //ustawianie gracza na środku
    public void initializePlayerPosition() {
        player.setX((getWidth() - player.getWidth()) / 2);
        player.setY((getHeight() - player.getHeight()) / 2);
        isPosInitialized = true;
    }

    //resetowanie gracza
    public void resetPlayer() {
        initializePlayerPosition();
        // Ustawienie flag na false w Player
        player.keyReleased(KeyEvent.VK_W);
        player.keyReleased(KeyEvent.VK_S);
        player.keyReleased(KeyEvent.VK_A);
        player.keyReleased(KeyEvent.VK_D);
    }

    public Rectangle getPlayerBounds() {
        return player.getBounds();
    }

    public void setStopwatchText(String stopwatchText) {
        this.stopwatchText = stopwatchText;
    }

    //rysowanie gry
    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (!isPosInitialized) {
            initializePlayerPosition();
            isPosInitialized = true;
        }

        if(game.isDead()){
            g.setColor(Color.decode("#333333"));
            g.fillRect(0, 0, getWidth(), getHeight());
        } else {
            // Najpierw aktualizuj punkty i stoper
            pointCounter.updateScore();
            timer.updateTimer();

            player.update(getWidth(), getHeight()); // Aktualizacja pozycji gracza

            drawGame(g);
            drawStopwatch(g);
            drawScore(g);
            drawMovePoints(g);
        }
    }

    //rysowanie stopera
    private void drawStopwatch(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Time: " + timer.getStopwatchText(), 10, 25);
    }

    //rysowanie punktów za ruch
    private void drawMovePoints(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Move Score: " + pointCounter.getMovePoints().getScore(), 10, 50);
    }

    //rysowanie wszystkich punktów
    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + pointCounter.getTotalScore(), 10, 75);
    }

    private void drawGame(Graphics g) {
        //rysowanie gracza
        if (player instanceof Drawable) {
            ((Drawable) player).draw(g);
        }

        //rysowanie przeciwników
        List<Enemy> enemiesCopy = new ArrayList<>(enemies);
        for (Enemy enemy : enemiesCopy) {
            if (enemy.isVisible() && enemy instanceof Drawable) {
                ((Drawable) enemy).draw(g);
            }
        }
    }
}
package game;

import entities.Enemy;
import entities.Player;
import points.PointCounter;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Game {
    private static final int TARGET_FPS = 60;  // cel FPS
    private static final long INITIAL_ENEMY_SPAWN_INTERVAL = 1000; //początkowy interwał spawnu przeciwników (ms)
    private static final long ENEMY_SPAWN_DECREASE_INTERVAL = 5000; //czas, co który interwał spawnu się zmniejsza (ms)
    private static final long MIN_ENEMY_SPAWN_INTERVAL = 25; //minimalny interwał spawnu przeciwników (ms)

    private long enemySpawnInterval = INITIAL_ENEMY_SPAWN_INTERVAL; //aktualny interwał spawnu
    private long lastEnemySpawnTime = 0;
    private long lastIntervalDecreaseTime = 0;

    private Player player;
    private List<Enemy> enemies;
    private GameWindow gameWindow;
    private Timer timer;
    private PointCounter pointCounter;
    private Random random = new Random();

    private int fpsCount = 0;  //licznik FPS
    private long lastFpsTime = System.nanoTime();  //czas do obliczania FPS
    private boolean isDead = false;

    public Game() {
        player = new Player(0, 0, "Player1");
        enemies = new ArrayList<>();
        timer = new Timer();
        pointCounter = new PointCounter(player, timer);
        gameWindow = new GameWindow(player, enemies, timer, pointCounter, this);
        gameWindow.getGamePanel().setStopwatchText(timer.getStopwatchText());
        //wątek do poprawnej synchronizacji renderowania
        SwingUtilities.invokeLater(() -> {
            gameWindow.getGamePanel().initializePlayerPosition();});
        gameloop();
    }

    //pętla gry
    public void gameloop() {
        long lastTime = System.nanoTime();
        long timePerFrame = 1000000000 / TARGET_FPS;

        while (true) {
            long now = System.nanoTime();
            long delta = now - lastTime;

            if (delta >= timePerFrame) {
                updateGame(delta / 1000000000.0);  // delta jako czas w sekundach
                render();
                lastTime = now;

                //zliczanie FPS
                fpsCount++;
                long elapsedTime = now - lastFpsTime;
                if (elapsedTime >= 1000000000) {  //określenie jednej sekundy
                    System.out.println("FPS: " + fpsCount);  //wypisanie FPS
                    fpsCount = 0;  //reset licznika FPS
                    lastFpsTime = now;  //reset czasu
                }
            }
        }
    }

    public void updateGame(double deltaTime) {
        long currentTime = System.currentTimeMillis();

        //zmniejszanie interwału spawnu przeciwników
        decreaseSpawnInterval(currentTime);

        //spawn przeciwników
        spawnEnemies(currentTime);

        //aktualizowanie listy przeciwników
        for (Enemy enemy : enemies) {
            enemy.update(deltaTime);
        }
        //sprawdzenie kolizji
        checkCollisions();

        //aktualizowanie wyniku i stopera
        if(!isDead) {
            timer.updateTimer();
        }
        pointCounter.updateScore();
    }

    //funkcja sprawdzająca kolizje
    private void checkCollisions(){
        Rectangle playerBounds = gameWindow.getGamePanel().getPlayerBounds();
        List<Enemy> enemiesCopy = new ArrayList<>(enemies);

        if (!isDead) {
            for (Enemy enemy : enemiesCopy) { //kopia listy, aby uniknąć błędów
                    if (playerBounds.intersects(enemy.getBounds()) && enemy.getOpacity() == 1f) { //warunki do wykrycia kolizji

                        if (enemy instanceof entities.enemies.ThirdType) { //kolizja dla typu trzeciego
                            ((entities.enemies.ThirdType) enemy).thirdTypeCollision(player, 3000);
                        } else if (enemy instanceof entities.enemies.FifthType) { //kolizja dla typu piątego
                            ((entities.enemies.FifthType) enemy).fifthTypeCollision(player, 3000);
                        } else {
                            isDead = true; //warunek do wyswietlania powiadomienia
                            //uruchomienie powiadomienia w osobnym watku
                            SwingUtilities.invokeLater(() -> {
                                showGameOverDialog(); //wywołanie ekranu końcowego
                            });
                        }
                }
            }
        }
    }

    //ekran końcowy
    private void showGameOverDialog() {
        String message = "Wynik: " + pointCounter.getTotalScore();
        Object[] options = {"Zagraj ponownie", "Wyjdź"};
        int choice = JOptionPane.showOptionDialog(gameWindow.getGamePanel(),
                message,
                "Koniec Gry",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]);

        if (choice == JOptionPane.YES_OPTION) {
            restartGame(); //restartowanie gry
        } else {
            System.exit(0); //zamknięcie gry
        }
    }

    //resetowanie gry
    private void restartGame(){
        gameWindow.getGamePanel().resetPlayer();
        isDead = false;
        enemies.clear();
        timer.resetTimer();
        pointCounter.resetScore();
        pointCounter = new PointCounter(player, timer);
        gameWindow.setNewPointCounter(pointCounter);
        enemySpawnInterval = INITIAL_ENEMY_SPAWN_INTERVAL;
        player.resetPlayer();
    }

    public boolean isDead(){
        return isDead;
    }

    private void decreaseSpawnInterval(long currentTime) {
        // zmniejszanie interwału spawnu co ENEMY_SPAWN_DECREASE_INTERVAL
        if (currentTime - lastIntervalDecreaseTime >= ENEMY_SPAWN_DECREASE_INTERVAL) {
            if (enemySpawnInterval > MIN_ENEMY_SPAWN_INTERVAL) {
                enemySpawnInterval -= 75;
                System.out.println("INTERWAŁ SPAWNU: " + enemySpawnInterval + " ms");
            }
            lastIntervalDecreaseTime = currentTime; // reset czasu dla zmniejszania
        }
    }

    //tworzenie przeciwników
    private void spawnEnemies(long currentTime) {
        if (currentTime - lastEnemySpawnTime >= enemySpawnInterval) {
            int width = gameWindow.getGamePanel().getWidth();
            int height = gameWindow.getGamePanel().getHeight();

            if (width > 0 && height > 0) {
                int x = random.nextInt(width);
                int y = random.nextInt(height);

                //losowanie typu przeciwnika
                int typeRandomizer = random.nextInt(100);
                long duration;
                Enemy enemy;
                if (typeRandomizer <= 20) {
                    duration = 5000;
                    enemy = new entities.enemies.FirstType(x, y,duration,225, gameWindow.getGamePanel());
                } else if (typeRandomizer <= 40) {
                    duration = 3000;
                    enemy = new entities.enemies.SecondType(x, y,duration,3);
                } else if (typeRandomizer <= 60) {
                    duration = 4000;
                    enemy = new entities.enemies.ThirdType(x, y,duration,0);
                } else if ( typeRandomizer <= 80) {
                    duration = 9000;
                    enemy = new entities.enemies.FourthType(x, y,duration,4);
                } else {
                    duration = 6000;
                    enemy = new entities.enemies.FifthType(x, y,duration,0);
                }
                //dodanie nowego przeciwnika do listy
                enemies.add(enemy);
                lastEnemySpawnTime = currentTime; //reset czasu ostatniego spawnu
            }
        }
    }

    // odświeżanie panelu
    public void render() {
        GamePanel gamePanel = gameWindow.getGamePanel();
        gamePanel.setStopwatchText(timer.getStopwatchText());
        gamePanel.repaint();
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName()); //wygląd interfejsu
        } catch (Exception e) { //wyjątek
            e.printStackTrace();
        }
        //tworzenie gry
        new Game();
    }
}
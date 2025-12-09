package game;

import entities.Enemy;
import entities.Player;
import points.PointCounter;

import javax.swing.*;
import java.util.List;

public class GameWindow {
    private JFrame frame;
    private GamePanel gamePanel;

    public GamePanel getGamePanel() {
        return gamePanel;
    }

    //tworzenie okna
    public GameWindow(Player player, List<Enemy> enemies, Timer timer, PointCounter pointCounter, Game game) {
        frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setResizable(false);

        gamePanel = new GamePanel(player, enemies, timer, pointCounter, game);
        frame.add(gamePanel);

        frame.setVisible(true);
    }

    public void setNewPointCounter(PointCounter pointCounter) {
        gamePanel.setNewPointCounter(pointCounter);
    }
}
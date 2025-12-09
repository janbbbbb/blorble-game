package points;

import entities.Player;
import game.Timer;

public class PointCounter {
    private int totalScore;
    private Player player;
    private MovePoints movePoints;
    private Timer timer;

    public PointCounter(Player player, Timer timer) {
        this.totalScore = 0;
        this.player = player;
        this.movePoints = new MovePoints(player);
        this.timer = timer;
    }

    //aktualizowanie wyniku
    public void updateScore() {
        movePoints.update();
        totalScore = movePoints.getScore() + timer.getTotalSeconds();
    }

    public int getTotalScore() {
        return totalScore;
    }

    public MovePoints getMovePoints(){
        return movePoints;
    }

    public void resetScore() {
        movePoints.reset();
        totalScore = 0;
    }
}
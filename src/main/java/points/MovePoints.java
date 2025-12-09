package points;

import entities.Player;

public class MovePoints {
    private int score;
    private long startMoveTime;
    private Player.Direction currentDirection;
    private Player player;
    private int previousX;
    private int previousY;
    private int checkX;
    private int checkY;

    public MovePoints(Player player) {
        this.score = 0;
        this.startMoveTime = System.currentTimeMillis();
        this.currentDirection = Player.Direction.NONE;
        this.player = player;
        this.previousX = player.getX();
        this.previousY = player.getY();
        this.checkX = player.getX();
        this.checkY = player.getY();
    }
    //sprawdzanie kierunku gracza
    public void update() {
        long currentTime = System.currentTimeMillis();
        Player.Direction newDirection = player.getCurrentDirection();
        int currentX = player.getX();
        int currentY = player.getY();

        if (newDirection != currentDirection) {
            //reset stopera bez dodania punktu
            startMoveTime = currentTime;
            currentDirection = newDirection;
            previousX = currentX;
            previousY = currentY;
            checkX = currentX;
            checkY = currentY;
        } else if (newDirection != Player.Direction.NONE && currentTime - startMoveTime >= 1000) {
            if (currentX != previousX || currentY != previousY) {
                //dodanie punktu i reset stopera
                if(currentX != checkX || currentY != checkY) {
                    score++;
                    startMoveTime = currentTime;
                    previousX = currentX;
                    previousY = currentY;
                } else {
                    startMoveTime = currentTime;
                    previousX = currentX;
                    previousY = currentY;
                }

            } else {
                startMoveTime = currentTime;
            }
            checkX = currentX;
            checkY = currentY;

        //sprawdzanie pozycji pod koniec ruchu gracza
        } else if (newDirection != Player.Direction.NONE && currentTime - startMoveTime >= 800) {
            checkX = currentX;
            checkY = currentY;
        }
    }

    //resetowanie punktów za ruch i kierunków ruchu
    public void reset() {
        score = 0;
        startMoveTime = System.currentTimeMillis();
        currentDirection = Player.Direction.NONE;
        previousX = player.getX();
        previousY = player.getY();
        checkX = player.getX();
        checkY = player.getY();
    }

    public int getScore() {
        return score;
    }
}
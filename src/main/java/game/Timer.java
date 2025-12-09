package game;

public class Timer {
    private long startTime;
    private boolean isRunning = true;
    private String stopwatchText = "00:00";
    private int totalSeconds = 0;

    public Timer() {
        startTime = System.currentTimeMillis();
    }

    public void updateTimer() {
        if (isRunning) {
            long elapsedTime = System.currentTimeMillis() - startTime;
            long seconds = elapsedTime / 1000;
            totalSeconds = (int) seconds;
            long minutes = seconds / 60;
            seconds = seconds % 60;
            stopwatchText = String.format("%02d:%02d", minutes, seconds);
        }
    }

    //resetowanie stopera
    public void resetTimer() {
        startTime = System.currentTimeMillis();
        stopwatchText = "00:00";
        totalSeconds = 0;
    }

    public String getStopwatchText() {
        return stopwatchText;
    }

    public int getTotalSeconds() {
        return totalSeconds;
    }
}
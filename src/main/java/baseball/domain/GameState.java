package baseball.domain;

public enum GameState {
    RUNNING,
    EXIT;

    public boolean isRunning() {
        return this == RUNNING;
    }
}

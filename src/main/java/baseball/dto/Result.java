package baseball.dto;

public record Result(
    int strikes,
    int balls
) {
    public boolean isWin() {
        return strikes == 3;
    }
}

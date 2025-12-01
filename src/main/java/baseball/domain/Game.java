package baseball.domain;

import baseball.dto.Result;
import baseball.generator.DefaultNumberGenerator;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class Game {
    private static final int NUMBER_COUNT = 3;
    private final DefaultNumberGenerator numberGenerator;
    private List<Integer> baseballNumber;
    private GameState gameState;

    public Game(DefaultNumberGenerator numberGenerator) {
        this.numberGenerator = numberGenerator;
        start();
    }

    public void start() {
        this.baseballNumber = setUpGame();
        gameState = GameState.RUNNING;
    }

    public void end() {
        this.gameState = GameState.EXIT;
    }


    public GameState getState() {
        return this.gameState;
    }

    private List<Integer> setUpGame() {
        Set<Integer> numbers = new LinkedHashSet<>();
        while (numbers.size() < NUMBER_COUNT) {
            numbers.add(numberGenerator.generate());
        }
        return List.copyOf(numbers);
    }

    public Result getResult(List<Integer> userInput) {
        int strikes = 0;
        int balls = 0;

        for (int i = 0; i < NUMBER_COUNT; i++) {
            if (baseballNumber.get(i).equals(userInput.get(i))) {
                strikes++;
            } else if (baseballNumber.contains(userInput.get(i))) {
                balls++;
            }
        }

        return new Result(strikes, balls);
    }
}

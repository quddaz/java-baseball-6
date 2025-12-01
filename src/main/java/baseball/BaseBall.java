package baseball;

import baseball.domain.Game;
import baseball.dto.Result;
import baseball.generator.DefaultNumberGenerator;
import baseball.view.InputView;
import baseball.view.OutputView;

import java.util.List;

public class BaseBall {
    private static final int RESTART = 1;
    private static final int END = 2;

    private final InputView inputView;
    private final OutputView outputView;
    private final DefaultNumberGenerator numberGenerator;

    public BaseBall(InputView inputView, OutputView outputView, DefaultNumberGenerator numberGenerator) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.numberGenerator = numberGenerator;
    }

    public void run() {
        outputView.printStartMessage();
        Game game = new Game(numberGenerator);

        while (game.getState().isRunning()) {

            outputView.printInputNumberMessage();
            List<Integer> userInput = inputView.inputNumbers();

            Result result = game.getResult(userInput);
            outputView.printResultMessage(result);

            if (result.isWin()) {
                outputView.printGameClearMessage();
                outputView.printRestartOrEndMessage();

                int command = inputView.inputRestartOrEnd();

                if (command == RESTART) {
                    game.start();
                } else if (command == END) {
                    game.end();
                }
            }
        }
    }
}

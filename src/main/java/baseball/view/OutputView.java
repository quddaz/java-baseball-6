package baseball.view;

import baseball.dto.Result;

public class OutputView {
    public void printStartMessage() {
        System.out.println(OutputConfig.START_GAME.getMessage());
    }

    public void printInputNumberMessage() {
        System.out.print(OutputConfig.INPUT_NUMBER.getMessage());
    }

    public void printGameClearMessage() {
        System.out.println(OutputConfig.GAME_CLEAR.getMessage());
    }

    public void printRestartOrEndMessage() {
        System.out.println(OutputConfig.RESTART_OR_END.getMessage());
    }

    public void printResultMessage(Result result) {
        StringBuilder message = new StringBuilder();

        if (result.balls() > 0) {
            message.append(String.format(OutputConfig.BALL.getMessage(), result.balls()));
        }
        if (result.strikes() > 0) {
            message.append(String.format(OutputConfig.STRIKE.getMessage(), result.strikes()));
        }
        if (result.balls() == 0 && result.strikes() == 0) {
            message.append(OutputConfig.NOTHING.getMessage());
        }
        System.out.println(message.toString().trim());
    }
}

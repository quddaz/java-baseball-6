package baseball.view;

import baseball.validator.InputValidator;
import camp.nextstep.edu.missionutils.Console;

import java.util.List;

public class InputView {
    public List<Integer> inputNumbers() {

        String str = Console.readLine();
        InputValidator.validateInputNumber(str);
        return str.chars()
            .mapToObj(c -> c - '0')
            .toList();
    }

    public int inputRestartOrEnd() {
        String command = Console.readLine();
        return InputValidator.validateNumber(command);
    }
}

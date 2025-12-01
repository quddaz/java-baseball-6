package baseball.validator;

public class InputValidator {

    private InputValidator() {
    }

    public static int validateInputNumber(String input) {
        int number = validateNumber(input);
        if (number != 1 && number != 2) {
            throw new IllegalArgumentException("Input must be 1 or 2.");
        }

        return number;
    }

    private static int validateNumber(String input) {
        int number;
        try {
            number = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Input must be a valid number.");
        }
        return number;
    }

    public static void validateInputNumbers(String input) {
        validateRange(input);
        validateNumbers(input);
    }

    private static void validateRange(String input) {
        if (input.length() != 3) {
            throw new IllegalArgumentException("Input must be exactly 3 digits long.");
        }
    }

    private static void validateNumbers(String input) {
        for (char c : input.toCharArray()) {
            if (c < '1' || c > '9') {
                throw new IllegalArgumentException("Digits must be between 1 and 9.");
            }
        }
    }
}


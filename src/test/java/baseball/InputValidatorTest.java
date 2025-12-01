package baseball;

import baseball.validator.InputValidator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InputValidatorTest {


    @Test
    @DisplayName("정상 입력 반환")
    void 정상_입력() {
        // given & when
        int result1 = InputValidator.validateInputNumber("1");
        int result2 = InputValidator.validateInputNumber("2");

        // then
        assertThat(result2).isEqualTo(2);
        assertThat(result1).isEqualTo(1);
    }

    @Test
    @DisplayName("잘못된 숫자 입력: 1,2 외")
    void 잘못된_숫자_입력_0() {
        assertThatThrownBy(() -> InputValidator.validateInputNumber("120"))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Input must be 1 or 2.");
    }

    @Test
    @DisplayName("숫자가 아닌 문자열 입력")
    void 숫자가_아닌_문자열_입력() {
        assertThatThrownBy(() -> InputValidator.validateInputNumber("12a"))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Input must be a valid number.");
    }

    @Test
    @DisplayName("정상 입력: 3자리 숫자 1~9")
    void 정상_입력_123() {
        InputValidator.validateInputNumbers("123");
    }

    @Test
    @DisplayName("입력 길이 3자리 아님")
    void 입력_길이_오류() {
        assertThatThrownBy(() -> InputValidator.validateInputNumbers("12"))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Input must be exactly 3 digits long.");

        assertThatThrownBy(() -> InputValidator.validateInputNumbers("1234"))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Input must be exactly 3 digits long.");
    }

}

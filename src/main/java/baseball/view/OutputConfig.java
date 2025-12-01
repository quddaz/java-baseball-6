package baseball.view;

public enum OutputConfig {
    START_GAME("숫자 야구 게임을 시작합니다."),
    INPUT_NUMBER("숫자를 입력해주세요 : "),
    GAME_CLEAR("3개의 숫자를 모두 맞히셨습니다! 게임 종료"),
    RESTART_OR_END("게임을 새로 시작하려면 1, 종료하려면 2를 입력하세요."),
    STRIKE("%d스트라이크 "),
    BALL("%d볼 "),
    NOTHING("낫싱");

    private final String message;

    OutputConfig(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}

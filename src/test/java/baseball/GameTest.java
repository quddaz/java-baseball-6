package baseball;

import baseball.domain.Game;
import baseball.domain.GameState;
import baseball.dto.Result;
import baseball.generator.DefaultNumberGenerator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;


class GameTest {

    /**
     * 테스트용 고정 Generator: 1,2,3 순서로 반환
     */
    private final DefaultNumberGenerator generator = new DefaultNumberGenerator() {
        private final List<Integer> nums = List.of(1, 2, 3);
        private int idx = 0;

        @Override
        public int generate() {
            return nums.get(idx++);
        }
    };

    @Test
    @DisplayName("정답 입력 시 3스트라이크, 0볼")
    void 정답_입력() {
        Game game = new Game(generator);
        List<Integer> userInput = List.of(1, 2, 3);

        Result result = game.getResult(userInput);

        assertThat(result.isWin()).isTrue();
        assertThat(result.strikes()).isEqualTo(3);
        assertThat(result.balls()).isEqualTo(0);
        assertThat(game.getState()).isEqualTo(GameState.RUNNING);
    }

    @Test
    @DisplayName("전부 다른 위치 → 0S3B")
    void 전부_볼() {
        Game game = new Game(generator);
        List<Integer> userInput = List.of(3, 1, 2);

        Result result = game.getResult(userInput);

        assertThat(result.strikes()).isEqualTo(0);
        assertThat(result.balls()).isEqualTo(3);
        assertThat(result.isWin()).isFalse();
    }

    @Test
    @DisplayName("전부 틀림 → 0S0B")
    void 전부_틀림() {
        Game game = new Game(generator);
        List<Integer> userInput = List.of(4, 5, 6);

        Result result = game.getResult(userInput);

        assertThat(result.strikes()).isEqualTo(0);
        assertThat(result.balls()).isEqualTo(0);
        assertThat(result.isWin()).isFalse();
    }

    @Test
    @DisplayName("스트라이크와 볼 섞인 경우")
    void 섞인_케이스() {
        Game game = new Game(generator);
        List<Integer> userInput = List.of(1, 3, 4); // 1S, 3B

        Result result = game.getResult(userInput);

        assertThat(result.strikes()).isEqualTo(1);
        assertThat(result.balls()).isEqualTo(1);
        assertThat(result.isWin()).isFalse();
    }

    @Test
    @DisplayName("게임 종료 시 상태 EXIT")
    void 게임종료_상태() {
        Game game = new Game(generator);
        game.end();

        assertThat(game.getState()).isEqualTo(GameState.EXIT);
    }

    @Test
    @DisplayName("getResult 호출만으로 상태 변경 안됨")
    void 상태_유지_검증() {
        Game game = new Game(generator);
        game.getResult(List.of(1, 2, 3));

        assertThat(game.getState()).isEqualTo(GameState.RUNNING);
    }

}

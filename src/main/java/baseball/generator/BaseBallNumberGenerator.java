package baseball.generator;

import camp.nextstep.edu.missionutils.Randoms;

public class BaseBallNumberGenerator implements DefaultNumberGenerator {
    @Override
    public int generate() {
        return Randoms.pickNumberInRange(1, 9);
    }
}

package baseball.config;

import baseball.BaseBall;
import baseball.generator.BaseBallNumberGenerator;
import baseball.generator.DefaultNumberGenerator;
import baseball.view.InputView;
import baseball.view.OutputView;

public class AppConfig {
    private final InputView inPutView;
    private final OutputView outPutView;

    private final DefaultNumberGenerator numberGenerator;

    private final BaseBall baseBall;

    public AppConfig() {
        this.inPutView = new InputView();
        this.outPutView = new OutputView();
        this.numberGenerator = new BaseBallNumberGenerator();
        this.baseBall = new BaseBall(inPutView, outPutView, numberGenerator);
    }

    public BaseBall getBaseBall() {
        return baseBall;
    }
}

package baseball;

import baseball.config.AppConfig;

public class Application {
    public static void main(String[] args) {
        AppConfig appConfig = new AppConfig();
        appConfig.getBaseBall().run();
    }
}

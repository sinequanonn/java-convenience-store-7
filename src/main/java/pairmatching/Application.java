package pairmatching;

import pairmatching.controller.PairMatchingController;

public class Application {
    public static void main(String[] args) {
        AppConfig appConfig = new AppConfig();
        PairMatchingController pairMatchingController =
                appConfig.pairMatchingController();

        appConfig.initCrews();
        pairMatchingController.run();
    }
}

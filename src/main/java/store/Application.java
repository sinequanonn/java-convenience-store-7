package store;

import store.controller.VMController;

public class Application {
    public static void main(String[] args) {
        VMConfig vmConfig = new VMConfig();
        VMController vmController = vmConfig.vmController();

        vmController.run();
    }
}

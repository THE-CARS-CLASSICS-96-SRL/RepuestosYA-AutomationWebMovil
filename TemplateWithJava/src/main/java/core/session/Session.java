package core.session;

import core.factoryDevices.FactoryDevices;
import io.appium.java_client.AppiumDriver;


public class Session {
    // Singleton para Banco Económico (por defecto)
    private static Session defaultSession = null;

    private AppiumDriver device;

    // Constructor por defecto: Banco Económico
    public Session() {
        device = FactoryDevices.make("android").createDriver();
    }

    // Constructor personalizado: para otra app
    public Session(String appPackage, String appActivity) {
        device = FactoryDevices.make("android").createDriver(appPackage, appActivity);
    }

    // Singleton para Banco Económico
    public static Session getInstance() {
        if (defaultSession == null)
            defaultSession = new Session();
        return defaultSession;
    }

    public void closeApp() {
        device.quit();
        if (this == defaultSession) {
            defaultSession = null;
        }
    }

    public AppiumDriver getDevice() {
        return device;
    }
}

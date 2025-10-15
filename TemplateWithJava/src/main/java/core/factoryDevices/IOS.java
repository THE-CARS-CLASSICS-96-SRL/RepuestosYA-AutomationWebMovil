package core.factoryDevices;

import io.appium.java_client.AppiumDriver;

public class IOS implements IDevice{
    @Override
    public AppiumDriver createDriver() {
        return null;
    }

    @Override
    public AppiumDriver createDriver(String appPackage, String appActivity) {
        return null;
    }
}
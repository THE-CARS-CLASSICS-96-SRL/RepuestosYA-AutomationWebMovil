package core.factoryDevices;

import io.appium.java_client.AppiumDriver;

public interface IDevice {
    AppiumDriver createDriver(); // Por defecto
    AppiumDriver createDriver(String appPackage, String appActivity); // Personalizado
}
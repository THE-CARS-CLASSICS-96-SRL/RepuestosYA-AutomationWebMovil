package core.factoryDevices;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

import org.openqa.selenium.remote.DesiredCapabilities;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;

public class AndroidCloud implements IDevice{
    String userName ="";
    String accessKey ="";

    @Override
    public AppiumDriver createDriver() {
        // Llama al método principal con valores por defecto o ignora los parámetros
        return createDriver(null, null);
    }

    @Override
    public AppiumDriver createDriver(String appPackage, String appActivity) {
        DesiredCapabilities options = new DesiredCapabilities();
        options.setCapability("appium:app", "bs://67fd1f2ba65c6f15f3796498bf288acb61004554");
        options.setCapability("appium:deviceName", "Samsung Galaxy S22 Ultra");
        options.setCapability("appium:platformVersion", "12.0");
        AppiumDriver driver = null;
        try {
            driver = new AndroidDriver(new URL(String.format("https://%s:%s@hub.browserstack.com/wd/hub", userName , accessKey)), options);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
        return driver;
    }
}
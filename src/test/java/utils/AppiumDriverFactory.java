package test.java.utils;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class AppiumDriverFactory {
    
    public static AppiumDriver createDriver() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options()
                .setUdid(ConfigReader.getDeviceName())
                .setPlatformName(ConfigReader.getPlatformName())
                .setPlatformVersion(ConfigReader.getPlatformVersion())
                .setAppPackage("org.wikipedia")
                .setAppActivity("org.wikipedia.main.MainActivity")
                .setNoReset(true)
                .setAutoGrantPermissions(true);
        
        String appPath = ConfigReader.getAppPath();
        if (appPath != null && !appPath.isEmpty()) {
            options.setApp(appPath);
        }
        
        return new AndroidDriver(
                new URL(ConfigReader.getAppiumServerUrl()),
                options
        );
    }
}
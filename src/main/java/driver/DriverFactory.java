package driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DriverFactory {

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static void initDriver() {

        ChromeOptions options = new ChromeOptions();

        // CI MODE (headless safe)
        if (System.getProperty("headless") != null &&
                System.getProperty("headless").equalsIgnoreCase("true")) {

            options.addArguments("--headless=new");
            options.addArguments("--window-size=1920,1080");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
        }
        WebDriver localDriver = new ChromeDriver();
        localDriver.manage().window().maximize();

        driver.set(localDriver);
    }

    public static WebDriver getDriver() {

        return driver.get();  // no direct null handling here (keeps clean flow)
    }

    public static void quitDriver() {

        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}
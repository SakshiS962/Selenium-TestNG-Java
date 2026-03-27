package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    // Locators
    private By loginBtn = By.cssSelector("button");

    // Actions
    public void clickLogin() {
        WaitUtils.waitForClickable(loginBtn, 10).click();
    }

    public String getTitle() {
        return driver.getTitle();
    }
}
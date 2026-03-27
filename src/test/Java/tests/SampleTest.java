package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.HomePage;
import org.testng.annotations.Listeners;

@Listeners(listeners.TestListener.class)
public class SampleTest extends BaseTest {


    @Test(groups = "smoke")
    public void verifyHomePage() {
        System.out.println("TEST EXECUTING");
        HomePage home = new HomePage(driver);

        System.out.println(home.getTitle());

        home.clickLogin();
    }
}
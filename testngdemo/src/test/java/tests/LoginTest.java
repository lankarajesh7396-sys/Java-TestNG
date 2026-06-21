package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utilities.DriverFactory;

public class LoginTest extends BaseTest {

    @Test
    public void verifyLogin() {

        DriverFactory.getDriver().get("https://www.saucedemo.com");

        LoginPage loginPage = new LoginPage(DriverFactory.getDriver());
        loginPage.login("standard_user","secret_sauce");
        Assert.assertTrue(DriverFactory.getDriver()
                        .getTitle()
                        .contains("Swag Labs"));
    }

    @Test
    public void VerifyAddProducttoCart(){
        DriverFactory.getDriver().get("https://www.saucedemo.com");

        LoginPage loginPage = new LoginPage(DriverFactory.getDriver());
        loginPage.login("standard_user","secret_sauce");
        
    }
}
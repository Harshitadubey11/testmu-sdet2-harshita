package ui;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() {

        LoginPage login = new LoginPage(driver);

        login.login(
                configReader.getProperty("username"),
                configReader.getProperty("password"));

        // Validation
        Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory"),
                "Login failed");
    }


    @Test
    public void verifyProductsDisplayed() {

        LoginPage login = new LoginPage(driver);

        login.login(
                configReader.getProperty("username"),
                configReader.getProperty("password"));

        Assert.assertTrue(
                login.getProductCount() > 0,
                "Products are not displayed");
    }


    @Test
    public void verifyAddToCart() {

        LoginPage login = new LoginPage(driver);

        login.login(
                configReader.getProperty("username"),
                configReader.getProperty("password"));

        login.addItemToCart();

        Assert.assertEquals(
                login.getCartCount(),
                "1");
    }


    @Test
    public void invalidLoginTest() {

        LoginPage login = new LoginPage(driver);

        login.login(
                "wronguser",
                "wrongpassword");

        Assert.assertTrue(
                driver.getPageSource()
                .contains("Epic sadface"));
    }
    
    @Test
    public void verifyLogout() throws InterruptedException {

        LoginPage login = new LoginPage(driver);

        login.login(
                configReader.getProperty("username"),
                configReader.getProperty("password"));

        login.logout();

        Assert.assertTrue(
                driver.getCurrentUrl()
                .contains("saucedemo"));
    }

}
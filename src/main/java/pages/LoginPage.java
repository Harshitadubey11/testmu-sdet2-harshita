package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class LoginPage {

    WebDriver driver;

    // Locators
    By username = By.id("user-name");
    By password = By.id("password");
    By loginBtn = By.id("login-button");

    By products = By.className("inventory_item");

    By addToCartBtn =
            By.id("add-to-cart-sauce-labs-backpack");

    By cartBadge =
            By.className("shopping_cart_badge");

    // Constructor
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Login method
    public void login(String user,String pass) {

        driver.findElement(username)
              .sendKeys(user);

        driver.findElement(password)
              .sendKeys(pass);

        driver.findElement(loginBtn)
              .click();
    }

    // Product count validation
    public int getProductCount() {

        List<WebElement> items =
                driver.findElements(products);

        return items.size();
    }

    // Add product to cart
    public void addItemToCart() {

        driver.findElement(addToCartBtn)
              .click();
    }

    // Cart count validation
    public String getCartCount() {

        return driver.findElement(cartBadge)
                     .getText();
    }
    
    By menuBtn = By.id("react-burger-menu-btn");
    By logoutBtn = By.id("logout_sidebar_link");

    public void logout() throws InterruptedException {

        // Open menu
        driver.findElement(By.id("react-burger-menu-btn")).click();

        // Wait for menu to appear
        Thread.sleep(2000);

        // Click logout
        driver.findElement(By.id("logout_sidebar_link")).click();
    }

}
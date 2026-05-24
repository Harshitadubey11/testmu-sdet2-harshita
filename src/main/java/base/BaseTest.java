package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import config.ConfigReader;
import utils.DriverFactory;

public class BaseTest {

    public WebDriver driver;
    public ConfigReader configReader;

    @BeforeMethod
    public void setup() {

        configReader = new ConfigReader();

        driver = DriverFactory.initializeDriver(
                configReader.getProperty("browser"));

        driver.get(
                configReader.getProperty("url"));
    }

    @AfterMethod
    public void tearDown() {

        if(driver != null) {
            driver.quit();
        }
    }
}
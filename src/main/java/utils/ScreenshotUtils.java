package utils;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;

public class ScreenshotUtils {

    public static void captureScreenshot(
            WebDriver driver,
            String testName) throws IOException {

        File src =
            ((TakesScreenshot)driver)
            .getScreenshotAs(OutputType.FILE);

        File dest =
            new File("./Screenshots/"
                    + testName + ".png");

        FileUtils.copyFile(src, dest);
    }
}
package swaglabs.common;

import java.time.Duration;
import org.openqa.selenium.WebDriver;

public class ImplicitWaitUtil {
    public static void applyImplicitWait(WebDriver driver, int seconds) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
    }
}

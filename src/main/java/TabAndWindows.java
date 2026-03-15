import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class TabAndWindows {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://minicart.online/");
        driver.manage().window().maximize();
        driver.switchTo().newWindow(WindowType.TAB);// opens two tab in one window
//        driver.switchTo().newWindow(WindowType.WINDOW); // opens two website in different window
        driver.get("https://testautomationpractice.blogspot.com/");

        Thread.sleep(5000);

        driver.quit();
    }
}
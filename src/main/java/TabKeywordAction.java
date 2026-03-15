import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class TabKeywordAction {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://minicart.online/");
        driver.manage().window().maximize();

        WebElement regLink = driver.findElement(By.xpath("//a[normalize-space()='Discounted products']"));

        Actions act = new Actions(driver);

        // CTRL + Click (open in new tab)
        act.keyDown(Keys.CONTROL)
                .click(regLink)
                .keyUp(Keys.CONTROL)
                .perform();

        // Get window IDs
        Set<String> ids = driver.getWindowHandles();
        List<String> windowID = new ArrayList<>(ids);

        String homeId = windowID.get(0);
        String newTabId = windowID.get(1);

        // Switch to new tab
        driver.switchTo().window(newTabId);

        Thread.sleep(2000);

        driver.findElement(By.xpath("//input[@name='product_name']")).sendKeys("Sandals");

        Thread.sleep(2000);

        act.keyDown(Keys.ENTER).keyUp(Keys.ENTER).perform();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//input[@name='product_name']")).clear();

        Thread.sleep(2000);

        // Switch back to home tab
        driver.switchTo().window(homeId);
//
        Thread.sleep(5000);

        driver.quit();
    }
}
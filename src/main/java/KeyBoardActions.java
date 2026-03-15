import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import javax.swing.*;
import java.time.Duration;

public class KeyBoardActions {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://text-compare.com/");
        driver.manage().window().maximize();

        driver.findElement(By.xpath("//textarea[@id='inputText1']")).sendKeys("Pavan Shetty");
        Thread.sleep(2000);
        Actions act = new Actions(driver);
//        Select All (Ctrl + A)
        act.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).perform();
        Thread.sleep(2000);
//        Copy (Ctrl + C)
        act.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).perform();
        Thread.sleep(2000);
//        Move to next textarea ( Tab )
        act.keyDown(Keys.TAB).perform();
        Thread.sleep(2000);
//        Paste (Ctrl + P)
        act.keyDown(Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL).perform();

//        Thread.sleep(3000);
//        driver.quit();
    }
}

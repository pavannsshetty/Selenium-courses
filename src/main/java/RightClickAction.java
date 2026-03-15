import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import javax.swing.*;
import java.time.Duration;

public class RightClickAction {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
        driver.manage().window().maximize();
//        Right click
        WebElement rightClick = driver.findElement(By.xpath("//span[@class='context-menu-one btn btn-neutral']"));
        Actions act = new Actions(driver);
        Thread.sleep(1000);
        act.contextClick(rightClick).perform();
        Thread.sleep(2000);
        driver.findElement(By.xpath("//span[normalize-space()='Copy']")).click();
        Thread.sleep(2000);
        driver.switchTo().alert().accept();

        Thread.sleep(3000);
        driver.quit();
    }
}

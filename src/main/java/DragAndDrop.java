import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class DragAndDrop {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.globalsqa.com/demo-site/draganddrop/");
        driver.manage().window().maximize();

        // Switch to iframe
        WebElement frame = driver.findElement(By.cssSelector(".demo-frame"));
        driver.switchTo().frame(frame);

        // Locate elements
        WebElement img1 = driver.findElement(By.xpath("//img[@alt='The peaks of High Tatras']"));
        WebElement img2 = driver.findElement(By.xpath("//img[@alt='The chalet at the Green mountain lake']"));
        WebElement img3 = driver.findElement(By.xpath("//img[@alt='Planning the ascent']"));
        WebElement img4 = driver.findElement(By.xpath("//img[@alt='On top of Kozi kopka']"));
        WebElement trash = driver.findElement(By.id("trash"));



        // Drag and Drop
        Actions act = new Actions(driver);
        act.dragAndDrop(img1, trash).perform();
        act.dragAndDrop(img2,trash).perform();
        act.dragAndDrop(img3, trash).perform();
        act.dragAndDrop(img4,trash).perform();

        Thread.sleep(5000);

        driver.quit();
    }
}
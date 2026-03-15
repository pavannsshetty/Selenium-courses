import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class ZoomInAndOut {
    public static void main(String[] args) throws InterruptedException{
        WebDriver driver = new ChromeDriver();
//        ChromeDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");
//        driver.manage().window().maximize();
//        Thread.sleep(3000);
//        driver.manage().window().minimize();
//        Thread.sleep(3000);
        driver.manage().window().maximize();
        JavascriptExecutor js = (JavascriptExecutor)driver;
        js.executeScript("document.body.style.zoom='500%'");
        js.executeScript("window.scrollBy(document.body.scrollWidth,0)");
        System.out.println(js.executeScript("return window.pageXOffset;"));
//        Thread.sleep(3000);
//        driver.quit();
    }

}

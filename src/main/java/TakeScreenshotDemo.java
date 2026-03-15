import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.time.Duration;

public class TakeScreenshotDemo {
    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
//      ChromeDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com");
        driver.manage().window().maximize();

//    1)    Entire page screenshot(full page ss)
        TakesScreenshot ts = (TakesScreenshot)driver;
//        File sourceFile = ts.getScreenshotAs(OutputType.FILE);
//        File targetFile = new File(System.getProperty("user.dir")+"\\Screenshots\\fullpagess.png");
//        sourceFile.renameTo(targetFile); //copy source file to target file

//      2) taking the ss of specific portion
//        WebElement oneSection = driver.findElement(By.xpath("//table[@class='section-columns columns-2']"));
//        File sourceFile = oneSection.getScreenshotAs(OutputType.FILE);
//        File targetFile = new File(System.getProperty("user.dir")+"\\Screenshots\\specificSectionSS.png");
//        sourceFile.renameTo(targetFile); //copy source file to target file

//       3) take ths ss of webElement
        WebElement icon = driver.findElement(By.xpath("(//img[@class='wikipedia-icon'])[1]"));
        File sourceFile = icon.getScreenshotAs(OutputType.FILE);
        File targetFile = new File(System.getProperty("user.dir")+"\\Screenshots\\webElementLogoSS.png");
        sourceFile.renameTo(targetFile);
    }
}

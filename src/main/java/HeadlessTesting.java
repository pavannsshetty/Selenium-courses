import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;

public class HeadlessTesting {
    public static void main(String[] args) throws InterruptedException {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        WebDriver driver = new ChromeDriver(options);
        driver.get("https://testautomationpractice.blogspot.com/");
        String act_title = driver.getTitle();
        if(act_title.equals("Automation Testing Practice")){
            System.out.println("Test passed");
        }else{
            System.out.println("Test failed");
        }
        WebElement oneSection = driver.findElement(By.xpath("//table[@class='section-columns columns-2']"));
        File sourceFile = oneSection.getScreenshotAs(OutputType.FILE);
        File targetFile = new File(System.getProperty("user.dir")+"\\Screenshots\\specificSectionSSs.png");
        sourceFile.renameTo(targetFile); //copy source file to target file
        Thread.sleep(2000);
        driver.quit();
    }
}

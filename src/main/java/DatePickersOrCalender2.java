import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class DatePickersOrCalender2{

    public static void main (String[] args) throws InterruptedException{
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

//        input DOB
        String requiredDate = "4";
        String requiredMonth = "April";
        String requiredYear = "2023";

        driver.switchTo().frame(0);

//        Thread.sleep(5000);
//        driver.quit();
    }
}

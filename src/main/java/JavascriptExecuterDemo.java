import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class JavascriptExecuterDemo {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
//        ChromeDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();
        WebElement inputBox = driver.findElement(By.xpath("//input[@id='name'"));
        JavascriptExecutor js = (JavascriptExecutor)driver;

//        Passing the text into inputBox - alternate of sendKeys()
        js.executeScript("argument[0].setAttribute('value','Pavan'",inputBox);

//        Clicking on button - alternate of click()
        WebElement radioButton = driver.findElement(By.xpath("//input[@id='male"));
        js.executeScript("argument[0].click()",radioButton);

    }

}

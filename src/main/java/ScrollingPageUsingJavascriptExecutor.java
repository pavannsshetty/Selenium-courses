import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class ScrollingPageUsingJavascriptExecutor {
    public static void main(String[] args) throws InterruptedException{
        WebDriver driver = new ChromeDriver();
//        ChromeDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://testautomationpractice.blogspot.com/");
        driver.manage().window().maximize();

//      1)  Scroll down page by pixel number
        JavascriptExecutor js = (JavascriptExecutor)driver;
//        js.executeScript("window.scrollBy(0,1000)","");
//        System.out.println(js.executeScript("return window.pageYOffset;"));

//      2)  scroll the page till the element is visible
//        WebElement ele = driver.findElement(By.xpath("//h2[normalize-space()='Drag and Drop']"));
//        js.executeScript("arguments[0].scrollIntoView();",ele);
//        System.out.println(js.executeScript("return window.pageYOffset;"));

//        3) Scroll till end
        js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
        System.out.println(js.executeScript("return window.pageYOffset;"));

//        4) Go back to scrolling up to initial position
        Thread.sleep(2000);
        js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
        Thread.sleep(3000);
        driver.quit();
    }

}

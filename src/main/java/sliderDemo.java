import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

public class sliderDemo {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.jqueryscript.net/demo/Price-Range-Slider-jQuery-UI/");
        driver.manage().window().maximize();

        Actions act = new Actions(driver);
        WebElement minRange = driver.findElement(By.xpath("//div[@class='price-range-block']//span[1]"));
        System.out.println("Location default of min slider: "+minRange.getLocation());
        act.dragAndDropBy(minRange,100,0).perform();
        System.out.println("Location of min after slider: "+minRange.getLocation());
        System.out.println();
        WebElement maxRange = driver.findElement(By.xpath("//span[2]"));
        System.out.println("Location default of max slider: "+maxRange.getLocation());
        act.dragAndDropBy(maxRange,-100,0).perform();
        System.out.println("Location of max after slider: "+maxRange.getLocation());

//        driver.quit();
    }
}
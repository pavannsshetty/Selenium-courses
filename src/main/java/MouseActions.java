import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import javax.swing.*;
import java.time.Duration;

public class MouseActions {
    public static void main(String[] args) throws InterruptedException {

//        Mouse hover
//        right click
//        double click
//        drag and drop

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.amazon.in/?&tag=googhydrabk1-21&ref=pd_sl_5szpgfto9i_e&adgrpid=155259813593&hvpone=&hvptwo=&hvadid=674893540034&hvpos=&hvnetw=g&hvrand=10507134870974877073&hvqmt=e&hvdev=c&hvdvcmdl=&hvlocint=&hvlocphy=9061994&hvtargid=kwd-64107830&hydadcr=14452_2316413&gad_source=1");
        driver.manage().window().maximize();
        WebElement account = driver.findElement(By.xpath("//span[normalize-space()='Account & Lists']"));
        WebElement your_orders = driver.findElement(By.xpath("//span[normalize-space()='Your Orders']"));
        Actions act = new Actions(driver);
//        Mouse hover
//        act.moveToElement(account).moveToElement(your_orders).click().build().perform(); or
        act.moveToElement(account).moveToElement(your_orders).click().perform(); // also works without .build()



//        driver.quit();
    }
}

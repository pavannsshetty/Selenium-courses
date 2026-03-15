import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class DatePickersOrCalender {
//    Selecting future date
    static void selectFutureDate(WebDriver driver, String month, String year,String date){
        while(true){
            String currentMonth =  driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText(); //current month
//            System.out.println("CurrentMonth: "+currentMonth);
            String currentYear =  driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText(); //current year
//            System.out.println("CurrentMonth: "+currentYear);
            if(currentMonth.equals(month) && currentYear.equals(year)){
                break;
            }
            driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click(); //next button

            List<WebElement> allDates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
            for(WebElement dt : allDates){
                if(dt.getText().equals(date)){
                    dt.click();
                    break;
                }
            }
        }
    }

//        Selecting past date
    static void selectPastDate(WebDriver driver, String month, String year,String date){
        while(true){
            String currentMonth =  driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText(); //current month
//            System.out.println("CurrentMonth: "+currentMonth);
            String currentYear =  driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText(); //current year
//            System.out.println("CurrentMonth: "+currentYear);
            if(currentMonth.equals(month) && currentYear.equals(year)){
                break;
            }
            driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click(); //previous button

            List<WebElement> allDates = driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
            for(WebElement dt : allDates){
                if(dt.getText().equals(date)){
                    dt.click();
                    break;
                }
            }
        }
    }
    public static void main (String[] args) throws InterruptedException{
        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://jqueryui.com/datepicker/");
        driver.manage().window().maximize();

//        Switch to frame
        driver.switchTo().frame(0);
//        Method 1: Using sendKeys()
//        driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("03/11/2026"); //mm/dd/yyyy

//       Method 2: Using data picker
        String year = "2026";
        String month = "August";
        String date = "15";
        driver.findElement(By.xpath("//input[@id='datepicker']")).click();
        selectFutureDate(driver,month,year,date);
//        selectPastDate(driver,month,year,date);

        
//        Thread.sleep(5000);
//        driver.quit();
    }
}

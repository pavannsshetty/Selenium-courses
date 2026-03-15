import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class UploadFiles {
    public static void main(String[] args) throws InterruptedException{
        WebDriver driver = new ChromeDriver();
//      ChromeDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");

//        Single file upload , File name=PavanShettyNNM24MC097.pdf

//        driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys("C:\\Users\\Pavan Kumar Shetty\\Downloads\\PavanShettyNNM24MC097.pdf");
//
//        if(driver.findElement(By.xpath("//ul[@id='fileList']//li")).getText().equals("PavanShettyNNM24MC097.pdf")){
//            System.out.println("Uploaded file is correct.");
//        }else{
//            System.out.println("Uploaded file is incorrect.");
//        }

        //  Multiple file upload ,

        String file1="C:\\Users\\Pavan Kumar Shetty\\Downloads\\PavanShettyNNM24MC097.pdf";
        String file2="C:\\Users\\Pavan Kumar Shetty\\Downloads\\Informatics Intern JD.pdf";
        driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys(file1+"\n"+file2);


        int numOfFileUploaded = driver.findElements(By.xpath("//ul[@id='fileList']//li")).size();
        if(numOfFileUploaded==2){
            System.out.println("All files are uploaded correctly");
        }else{
            System.out.println("File are correctly not uploaded");
        }









//        Thread.sleep(3000);
//        driver.quit();
    }
}

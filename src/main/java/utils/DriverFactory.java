package utils;
 
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
 
public class DriverFactory {
 
    public static WebDriver driver;
    
    @BeforeClass
    public void setup() throws InterruptedException {
    	
        //driver = new ChromeDriver();
    	
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }
 
    @AfterClass
    public  void quitDriver() {
        driver.quit();
    }
}
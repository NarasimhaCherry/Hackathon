package pages;
 
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
 
public class HotelsPage {
 
    WebDriver driver;
 
    public HotelsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
    @FindBy(xpath = "//a[text()='Hotels']")
    WebElement hotelClick;
 
    @FindBy(xpath = "//button[@data-automation='checkin']")
    WebElement datePicker;
 
    @FindBy(xpath = "(//button[@type='button' and @aria-label='Filters'])[1]")
    WebElement sortDropdown;
    
    @FindBy(xpath="//button[@aria-label='Filters']")
    WebElement filter;
    
    @FindBy(xpath="//div[@role=\"menu\"]/label[contains(normalize-space(),'Travellers’ Choice Best of the Best')]")
    WebElement bestOfBest;
 
    @FindBy(xpath = "//input[@id='amenity.9176']")
    WebElement wifiFilter;
    
    @FindBy(xpath = "//span[normalize-space()='Apply']")
    //driver.findElement(By.xpath("//span[normalize-space()='Apply']")).click();
    WebElement applyButton;
 
    @FindBy(xpath = "//div[@class=\"oobXg\"]/li")
    List<WebElement> hotels;
    
    @FindBy(xpath="//button[@aria-label='10 May 2026']")
    WebElement firstdate;
    
    @FindBy(xpath="//button[@aria-label='15 May 2026']")
    WebElement seconddate;
    
    @FindBy(xpath="//span[text()='Search']")
    WebElement search;
 
    public void selectDates() throws InterruptedException {
    	hotelClick.click();
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	wait.until(ExpectedConditions.elementToBeClickable(datePicker));
    	
    	Thread.sleep(3000);
    	System.out.println("Date picker click");
        
        JavascriptExecutor js = (JavascriptExecutor) driver;
        
        System.out.println("Date picking");
        Thread.sleep(5000);
        
		WebElement month=driver.findElement(By.xpath("//div[@class='CNFtj']/table"));
        List<WebElement> dates=month.findElements(By.xpath("//tbody/tr/td[not(@data-hidden=\"true\")]"));
        for(WebElement date:dates) {
        	if(date.isEnabled()) {
        		date.click();
        		System.out.println("Checkin selected");
        		
        		int i=dates.indexOf(date);
        		i=i+4;
        		if(i<dates.size()) {
        			dates.get(i).click();
        			break;
        		}
        	}
        	
        }
        System.out.println("Date selected");
        

        WebElement searchBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Search']")));
        searchBtn.click();
    }
    
    public void clickFilterBtn() {
    	filter.click();
    }
    
    public void clickBoB() {
    	bestOfBest.click();
    }
    
    public void applyWifiFilter() {
        wifiFilter.click();
    }
    
    public void clickApply() {
    	applyButton.click();
    }
 
 
    public void getTop3Hotels() {
 
        List<Map<String, String>> hotelData = new ArrayList<>();
 
        for (int i = 0; i < 3; i++) {
 
            String name = hotels.get(i).findElement(By.tagName("h3")).getText();
            String price = hotels.get(i).getText(); // refine xpath
 
            Map<String, String> data = new HashMap<>();
            data.put("Name", name);
            data.put("Price", price);
 
            hotelData.add(data);
        }
 
        System.out.println("Top 3 Hotels:");
        for (Map<String, String> h : hotelData) {
            System.out.println(h);
        }
    }
}
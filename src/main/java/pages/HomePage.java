package pages;
 
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.*;
 
public class HomePage {
 
    WebDriver driver;
 
    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
 
    @FindBy(xpath = "//input[@type='search']")
    WebElement searchBox;
 
    @FindBy(xpath = "//span[text()='Search']")
    WebElement searchBtn;
 
    public void searchLocation() {
    	searchBox.click();
        searchBox.sendKeys("Nairobi");
        searchBox.sendKeys(Keys.ENTER);;
    }
}
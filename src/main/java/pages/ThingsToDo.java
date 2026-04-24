package pages;
 
import org.openqa.selenium.*;
import org.openqa.selenium.support.*;
import java.util.List;
 
public class ThingsToDo {
 
    WebDriver driver;
 
    public ThingsToDo(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
    @FindBy(partialLinkText="Things to Do")
    WebElement thingsToDoClick;
 
    @FindBy(xpath="//div[normalize-space()='Safaris']/following::div[@class=\"MzIVE isCYo\"]//ul")
    WebElement safariListBox;
    
 
    public void applySafariFilter() {
    	thingsToDoClick.click();
    }
 
    public void printThingsToDo() {
    	List<WebElement> safariList=safariListBox.findElements(By.xpath("//div[@data-automation=\"productsShelfProductCardTitle\"]"));
    	for(int i=0;i<9;i++) {
			String title= safariList.get(i).getText();
			System.out.println(title);
		}
    }
}
 
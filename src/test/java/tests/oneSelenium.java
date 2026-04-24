package tests;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class oneSelenium {
	public static void main(String[] args) throws InterruptedException {
//		EdgeOptions options = new EdgeOptions();
//		options.addArguments("--start-maximized");

		WebDriver driver = new EdgeDriver();
		driver.get("https://www.tripadvisor.in/");
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//div[@class=\"biGQs _P AWdfh\"]")).click();
		driver.findElement(By.xpath("//input[@role=\"searchbox\"]")).sendKeys("Nairobi");
		driver.findElement(By.xpath("//input[@role=\"searchbox\"]")).sendKeys(Keys.ENTER);
		
		Thread.sleep(3000);
		
		driver.findElement(By.partialLinkText("Things to Do")).click();
		Thread.sleep(10000);
		
		WebElement safariListBox=driver.findElement(By.xpath("//div[normalize-space()='Safaris']/following::div[@class=\"MzIVE isCYo\"]//ul"));
		List<WebElement> safariList=safariListBox.findElements(By.xpath("//div[@data-automation=\"productsShelfProductCardTitle\"]"));
		
		for(int i=0;i<9;i++) {
			String title= safariList.get(i).getText();
			System.out.println(title);
		}
		
//		RestaurantPage restaurant = new RestaurantPage(driver);
//        restaurant.applyAwardFilter();
//        restaurant.printRestaurants();
        
	}

}

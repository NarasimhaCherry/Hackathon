package tests;
 
import org.testng.annotations.Test;

import pages.HomePage;
import pages.HotelsPage;
import pages.ThingsToDo;
import utils.DriverFactory;
 
public class TripCostTest extends DriverFactory{
 
//    WebDriver driver;
    HomePage home;
    HotelsPage hotels;
    ThingsToDo thingsToDo;
 
 
    @Test
    public void completeTripFlow() throws InterruptedException {
 
        // Search Nairobi
    	driver.get("https://www.tripadvisor.in/");
        home = new HomePage(driver);
        Thread.sleep(3000);
        home.searchLocation();
        Thread.sleep(3000);
 
        // Hotels
        hotels = new HotelsPage(driver);
        Thread.sleep(3000);
        hotels.selectDates();
        Thread.sleep(3000);
        hotels.clickFilterBtn();
//        hotels.clickBoB();
        hotels.applyWifiFilter();
        hotels.clickApply();
//        Thread.sleep(3000);
        hotels.getTop3Hotels();
        Thread.sleep(3000);
 
        // Navigate to Things to Do
        
 
        thingsToDo = new ThingsToDo(driver);
        
        thingsToDo.applySafariFilter();
        Thread.sleep(10000);
        thingsToDo.printThingsToDo();
        driver.navigate().back();
    }
 }
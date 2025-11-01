package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
	

	WebDriver driver;

    // Constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    // Locator for all images
    public static By allImages = By.tagName("img");

    // Locator for all links
    public static By allLinks = By.tagName("a");
    
    public static By searchbox = By.xpath("(//input[@placeholder='Search for items/categories'])[1]");


    // Method to get the search box placeholder
    public String getSearchBoxPlaceholder() {
        return driver.findElement(searchbox).getAttribute("placeholder");
    }

    // Method to get page title
    public String getPageTitle() {
        return driver.getTitle();
    }

    // Method to get current URL
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
    
    
    

}

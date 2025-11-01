package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
	
	WebDriver driver;

    // Constructor
    public CartPage(WebDriver driver) {
        this.driver = driver;
    }
	
	public static String searchbox() {
	String search = "(//input[@placeholder='Search for items/categories'])[1]";
	return search;
	
	}
	
	public static String AddToCart() {
		String addtocart = "//button[text()='Add to cart']";
		return addtocart;
	}

    private static By Message = By.id("notistack-snackbar"); 

    public String getMessage() {
        return driver.findElement(Message).getText();
    }

    public static String Dropdown() {
		String dropdown = "//select[@id='uncontrolled-native']";
		return dropdown;
	}
    
}

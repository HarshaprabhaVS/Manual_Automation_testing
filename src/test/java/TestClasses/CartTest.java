package TestClasses;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import Pages.CartPage;
import Utilities.DriverInitialization;

public class CartTest extends DriverInitialization {

	@Test(priority = 7, dependsOnMethods = "TestClasses.LoginTest.verifyLoginPage")
	public void AddtoCart() throws InterruptedException {

		CartPage cartPage = new CartPage(driver); 

		driver.findElement(By.xpath(CartPage.searchbox())).sendKeys("YONEX");
		Thread.sleep(3000);
		driver.findElement(By.xpath(CartPage.AddToCart())).click();
		System.out.println("product added to cart");

		Thread.sleep(3000); 

		driver.findElement(By.xpath(CartPage.AddToCart())).click();
		String expectedMsg = "Item already in cart. Use the cart sidebar to update quantity or remove item.";
		String actualMsg = cartPage.getMessage().trim();
		System.out.println("message: " + actualMsg);
		Assert.assertEquals(actualMsg, expectedMsg, "Validation failed: incorrect cart message.");
		
		Thread.sleep(3000); 
		driver.findElement(By.xpath(CartPage.searchbox())).clear();
		driver.findElement(By.xpath(CartPage.searchbox())).sendKeys("ROADSTER");
		
		Thread.sleep(3000);
		WebElement dropdown = driver.findElement(By.xpath(CartPage.Dropdown()));
        Select select = new Select(dropdown);
        select.selectByVisibleText("8");
        Thread.sleep(3000); 
        driver.findElement(By.xpath(CartPage.AddToCart())).click();

		

	}
}




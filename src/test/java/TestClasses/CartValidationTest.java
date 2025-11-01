package TestClasses;


import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import Pages.CartValidationPage;
import Utilities.DriverInitialization;

public class CartValidationTest extends DriverInitialization {


	@Test(priority = 8, dependsOnMethods = "TestClasses.CartTest.AddtoCart")
	public void cartitems() throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0, -500);");
		
		WebElement yonexItem = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(CartValidationPage.yonexCart())));
		wait.until(ExpectedConditions.visibilityOf(yonexItem));

		boolean a = yonexItem.isDisplayed();
		System.out.println("Yonex displayed: " + a);
		Assert.assertTrue(a, "Yonex racquet is NOT displayed!");

		WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
		Thread.sleep(3000);
		WebElement shoeItem = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(CartValidationPage.shoeCart())));
		boolean b= shoeItem.isDisplayed();
		System.out.println("Shoe displayed: " + b);
		Assert.assertTrue(b, "Shoe is NOT displayed!");

		Thread.sleep(3000);
		driver.findElement(By.xpath(CartValidationPage.Checkout())).click();

		String expectedTitle = "QKart";
		String actualTitle = driver.getTitle();
		System.out.println("Actual Page Title: " +actualTitle);
		Assert.assertEquals(actualTitle, expectedTitle, "Page title does not match!");

		driver.findElement(By.xpath(CartValidationPage.AddNewAddress())).click();

		driver.findElement(By.xpath(CartValidationPage.enterText())).sendKeys("20/47, abc street, Chennai");

		driver.findElement(By.xpath(CartValidationPage.AddButton())).click();

		WebElement displayedAddress = driver.findElement(By.xpath("//div[@class='address-item not-selected MuiBox-root css-0']"));
		//String expectedAddress = "20/47, abc street, Chennai";
		if(displayedAddress.isDisplayed())
		{
			String address = displayedAddress.getText();
			System.out.println(address);
		}

		driver.findElement(By.xpath(CartValidationPage.Delete())).click();

	}
	@AfterMethod(alwaysRun=true)
	public void closeBrowser()
	{
		driver.quit();
	}
}

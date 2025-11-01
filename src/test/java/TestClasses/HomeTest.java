package TestClasses;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import Pages.HomePage;
import Utilities.DriverInitialization;


public class HomeTest extends DriverInitialization {


	@Test(priority = 2, dependsOnMethods = "TestClasses.LoginDisplayTest.loginApplication")
	public void verifyImageandLinks() throws InterruptedException {

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		Thread.sleep(3000);
		int images = driver.findElements(HomePage.allImages).size();
		int links = driver.findElements(HomePage.allLinks).size();

		System.out.println("Images: " + images);
		System.out.println("Links: " + links);

		Assert.assertTrue(images > 0, "No images found");
		Assert.assertTrue(links > 0, "No links found");

	}
	
	 @Test(priority = 3, dependsOnMethods = "verifyImageandLinks")
	    public void verifySearchBoxPlaceholder() {
	        String placeholder = new HomePage(driver).getSearchBoxPlaceholder();
	        Assert.assertEquals(placeholder, "Search for items/categories", "Placeholder text does not match.");
	        System.out.println("Verified placeholder: " + placeholder);
	    }

	    @Test(priority = 4, dependsOnMethods = "verifyImageandLinks")
	    public void verifyPageTitle() {
	        String title = new HomePage(driver).getPageTitle();
	        Assert.assertEquals(title, "QKart", "Page title is incorrect.");
	        System.out.println("Verified title: " + title);
	    }

	    @Test(priority = 5, dependsOnMethods = "verifyImageandLinks")
	    public void verifyUrlContainsHttps() {
	        String url = new HomePage(driver).getCurrentUrl();
	        Assert.assertTrue(url.contains("https"), "URL does not contain 'https'");
	        System.out.println("Verified URL contains https: " + url);
	    }
}

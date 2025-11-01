package TestClasses;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import Pages.LoginDisplayPage;
import Pages.LoginPage;
import Utilities.DriverInitialization;

public class LoginTest extends DriverInitialization {



	@Test(priority = 6, dependsOnMethods = "TestClasses.HomeTest.verifyUrlContainsHttps", retryAnalyzer=Utilities.RetryExecution.class)
	public void verifyLoginPage() throws InterruptedException {
	driver.findElement(By.xpath(LoginPage.clickLogin())).click();
	driver.findElement(By.xpath(LoginPage.enterUserID())).sendKeys("am12345");
	driver.findElement(By.xpath(LoginPage.enterPassword())).sendKeys("am@12345");
	driver.findElement(By.xpath(LoginPage.enterLoginBtn())).click();

	Thread.sleep(2000);  

    boolean isLogoutVisible = driver.findElement(By.xpath(LoginPage.clickLogout())).isDisplayed();
    Assert.assertTrue(isLogoutVisible, "Logout link is not visible. Login may have failed.");
    System.out.println("Login successful: Logout link is visible.");
	}
}

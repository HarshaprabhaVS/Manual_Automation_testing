package TestClasses;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Pages.LoginDisplayPage;
import Utilities.DriverInitialization;

public class LoginDisplayTest {
	
	
	//static FetchDataFromExcel ex1 = new FetchDataFromExcel();
	static WebDriver driver = DriverInitialization.getDriver();
	
	
	@BeforeMethod(alwaysRun=true)
	public void openBrowser()
	{
		
		driver.manage().window().maximize();
	}
	
	@Test(priority = 1)
	public static void loginApplication() throws IOException 
	{
		boolean isLoginVisible = driver.findElement(By.xpath(LoginDisplayPage.clickLogin())).isDisplayed();
        Assert.assertTrue(isLoginVisible, "Login not displayed");
        System.out.println("Login displayed");

        boolean isRegisterVisible = driver.findElement(By.xpath(LoginDisplayPage.clickRegister())).isDisplayed();
        Assert.assertTrue(isRegisterVisible, "Register not displayed");
        System.out.println("Register displayed");

        boolean isSearchVisible = driver.findElement(By.xpath(LoginDisplayPage.searchBox())).isDisplayed();
        Assert.assertTrue(isSearchVisible, "Searchbox not displayed");
        System.out.println("Searchbox displayed");
        
				
	}
	
//	@AfterMethod(alwaysRun=true)
//	public void closeBrowser()
//	{
//		driver.quit();
//	}
}

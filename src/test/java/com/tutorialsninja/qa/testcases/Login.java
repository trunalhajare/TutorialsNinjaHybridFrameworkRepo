package com.tutorialsninja.qa.testcases;

import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import com.fasterxml.jackson.databind.deser.Deserializers.Base;
import com.tutorialsninja.qa.pages.HomePage;
import com.tutorialsninja.qa.pages.LoginPage;
import com.tutorialsninja.qa.utils.Utilities;

public class Login extends Base  {
	
	public WebDriver driver;
	public Properties prop;
	public Properties dataprop;
	
	Login(){
		
		super();
	}
	
	@BeforeMethod
	public void SetUp() {

	    initializeBrowserAndOpenApplicationURL(prop.getProperty("browser"));
	    HomePage homepage= new HomePage(driver);
	    homepage.clickonMyAccount();
	    homepage.selectLoginOption();
	}
	

	private void initializeBrowserAndOpenApplicationURL(String string) {
		// TODO Auto-generated method stub
		
	}

	@AfterMethod
	public void teadDown()
	{
	driver.quit();
	}
	
	@Test(priority=1)
	public void verifyLoginWithValidCredentials() throws InterruptedException {
		
		LoginPage loginpage= new LoginPage(driver);
		loginpage.enterEmailAddress(prop.getProperty("validEmail"));
		loginpage.enterPassword(prop.getProperty("validPassword"));
		loginpage.clickonLoginButton();

		Assert.assertTrue(driver.findElement(By.linkText("Edit your account information")).isDisplayed(), "Edit Information option is not Displayed in your page");
	}
	
	
	
	@Test(priority=2)
	public void verifyLoginWithInvalidCredentials() throws InterruptedException {

		LoginPage loginpage= new LoginPage(driver);
		loginpage.enterEmailAddress(Utilities.generateEmailWithTimeStamp());
		loginpage.enterPassword(dataprop.getProperty("invalidPassword"));
		Thread.sleep(2000);
		loginpage.clickonLoginButton();
		
		String ActualMessage=driver.findElement(By.xpath("//div[contains(@class,'alert-dismissible')]")).getText();
		String expectedMessage=dataprop.getProperty("EmailPasswordNoMatchWarning");
	    Assert.assertTrue(ActualMessage.contains(expectedMessage),"Expected Warning message is not displayed!!!");
		
	}
	
	@Test(priority=3)
	public void LoginWithInvalidEmailAndValidPassword() throws InterruptedException {

		LoginPage loginpage= new LoginPage(driver);
		loginpage.enterEmailAddress(Utilities.generateEmailWithTimeStamp());
        loginpage.enterPassword(prop.getProperty("validPassword"));
		Thread.sleep(2000);
		loginpage.clickonLoginButton();
		
		String Actual=driver.findElement(By.xpath("//div[@class='alert alert-danger alert-dismissible']")).getText();
		String expected=dataprop.getProperty("EmailPasswordNoMatch");
		Assert.assertTrue(Actual.contains("Warning: No match for E-Mail Address and/or Password."));
		}
	

}

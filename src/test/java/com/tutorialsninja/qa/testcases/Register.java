package com.tutorialsninja.qa.testcases;

import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import com.fasterxml.jackson.databind.deser.Deserializers.Base;
import com.tutorialsninja.qa.pages.HomePage;
import com.tutorialsninja.qa.pages.RegisterPage;
import com.tutorialsninja.qa.utils.Utilities;

public class Register extends Base {
	
	public Register() {
		super();
	}
	
	public WebDriver driver;
	 public Properties prop;
	 public Properties dataprop;
	 
	
	@BeforeMethod
	public void SetUp() {
		
	    initializeBrowserAndOpenApplicationURL(prop.getProperty("browser"));
	    HomePage homepage= new HomePage(driver);
	    homepage.clickonMyAccount();
		homepage.selectRegisterOption();
	}
	
	
	private WebDriver initializeBrowserAndOpenApplicationURL(String string) {
		return null;
	}

	@AfterMethod
	public void TearDown() {
		driver.quit();
	}

	@Test(priority=1)
	public void verifyRegisteringAnAccountWithMandatoryFields() {
		
		RegisterPage registerpage= new RegisterPage(driver);
		registerpage.enterFirstName(dataprop.getProperty("firstname"));
		registerpage.enterLastName(dataprop.getProperty("lastname"));
		registerpage.enterEmail(dataprop.getProperty("email"));
		registerpage.enterTelephone(dataprop.getProperty("telephone"));
		registerpage.enterPassword(prop.getProperty("validPassword"));
		registerpage.enterConfirmPassword(prop.getProperty("validPassword"));
		registerpage.selectPrivacyPolicy();
		registerpage.clickonContinueButton();
		//driver.findElement(By.xpath("//input[@name='agree']")).click();
		//driver.findElement(By.xpath("//input[@value='Continue']")).click();
		
		String SuccesHeading=driver.findElement(By.xpath("//h1[normalize-space()='Your Account Has Been Created!']")).getText();
		Assert.assertEquals(SuccesHeading,dataprop.getProperty("accountSuccesfullyCreatedHeading"), "Account is not Created!");

	}
	
	@Test(priority=2)
	public void RegisteringWithAleradyRegisteredAccount() {
		
		RegisterPage registerpage= new RegisterPage(driver);
		registerpage.enterFirstName(dataprop.getProperty("firstname"));
		registerpage.enterLastName(dataprop.getProperty("lastname"));
		registerpage.enterEmail(dataprop.getProperty("email"));
		registerpage.enterTelephone(dataprop.getProperty("telephone"));
		registerpage.enterPassword(prop.getProperty("validPassword"));
		registerpage.enterConfirmPassword(prop.getProperty("validPassword"));
		registerpage.selectPrivacyPolicy();
		registerpage.clickonContinueButton();
		
		String ActualMessage=driver.findElement(By.xpath("//div[@class='alert alert-danger alert-dismissible']")).getText();
		String ExpectedMessage=dataprop.getProperty("emailAddressalreadyregisteredwarning");
		Assert.assertTrue(ActualMessage.contains(ExpectedMessage),"Your Account is not already registered");
		
		}
	
	@Test(priority=3)
	public void verifyRegisteringAnAccountWithoutFillingAnyDetails() {
		
		driver.findElement(By.xpath("//input[@value='Continue']")).click();
		
		String privacypolicyMessage=driver.findElement(By.xpath("//div[@class='alert alert-danger alert-dismissible']")).getText();
		Assert.assertTrue(privacypolicyMessage.contains(dataprop.getProperty("privacypolicywarning")));
		
	    String FirstNameMessage=driver.findElement(By.xpath("//div[contains(text(),'First Name must be between 1 and 32 characters!')]")).getText();
		Assert.assertTrue(FirstNameMessage.contains(dataprop.getProperty("firstnamewarning")));
		
		String LastNameMessage=driver.findElement(By.xpath("//div[contains(text(),'Last Name must be between 1 and 32 characters!')]")).getText();
		Assert.assertTrue(LastNameMessage.contains(dataprop.getProperty("lastnamewarning")));
		
		String EmailMessage=driver.findElement(By.xpath("//div[contains(text(),'E-Mail Address does not appear to be valid!')]")).getText();
		Assert.assertEquals(EmailMessage, dataprop.getProperty("emailaddresswarning"));
		
		String telephoneMessage=driver.findElement(By.xpath("//div[contains(text(),'Telephone must be between 3 and 32 characters!')]")).getText();
		Assert.assertEquals(telephoneMessage, dataprop.getProperty("telephonewarning"));
		
		String PasswordMessage=driver.findElement(By.xpath("//div[contains(text(),'Password must be between 4 and 20 characters!')]")).getText();
		Assert.assertEquals(PasswordMessage, dataprop.getProperty("passwordwarning"));

		}
	
}

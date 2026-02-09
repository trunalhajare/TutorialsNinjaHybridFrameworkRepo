package com.tutorialsninja.qa.testcases;

import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import com.fasterxml.jackson.databind.deser.Deserializers.Base;
import com.tutorialsninja.qa.pages.HomePage;

public class Search extends Base{
	
	
	public Search() {
		super();
	}
	
     public WebDriver driver;
      public Properties prop;
      public Properties dataprop;
      
	
      @BeforeMethod
      public void SetUp() {
		
    	  initializeBrowserAndOpenApplicationURL(prop.getProperty("browser"));
	   }
	
      private void initializeBrowserAndOpenApplicationURL(String property) {
    	  
	}

	@AfterMethod
      public void TearDown() {
  		driver.quit();
     	}
      
      @Test(priority=1)
      public void verifySearchWithValidProduct() {
    	  
    	  HomePage homepage= new HomePage(driver);
    	  homepage.enterProductName(dataprop.getProperty("validproduct"));
    	  homepage.clickonsearchButton();
    	 
    	 Assert.assertTrue(driver.findElement(By.linkText("HP LP3065")).isDisplayed());
      }
      
      @Test(priority=2)
      public void SearchWithInvalidProduct() {

    	  HomePage homepage= new HomePage(driver);
    	  homepage.enterProductName(dataprop.getProperty("invalidproduct"));
    	  homepage.clickonsearchButton();
    	 
    	  String actualsearchMessage=driver.findElement(By.xpath("//div[@id='content']/h2/following-sibling::p")).getText();
    	  Assert.assertEquals(actualsearchMessage, dataprop.getProperty("inavlidproductwarningmessage"));
      }
      
      
      
      
}

package com.tutorialsninja.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	
	WebDriver driver;
	
	//Objects
	@FindBy(xpath="//span[text()='My Account']")
	private WebElement myAccountDropMenu;
	
	@FindBy(xpath="(//a[normalize-space()='Login'])[1]")
	private WebElement loginOption;
	
	@FindBy(xpath="(//a[normalize-space()='Register'])[1]")
	private WebElement registerOption;
	
	@FindBy(xpath="//input[@placeholder='Search']")
	private WebElement searchBoxField;
	
	@FindBy(xpath="//button[@class='btn btn-default btn-lg']")
	private WebElement searchButton;
	
	public HomePage(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	//Actions
	public void clickonMyAccount() {
		myAccountDropMenu.click();
	}
	
	public void selectLoginOption() {
		loginOption.click();
	}
	
	public void selectRegisterOption() {
		registerOption.click();
	}
	
	public void enterProductName(String productText) {
		searchBoxField.sendKeys(productText);;
	}
	
	public void clickonsearchButton() {
		searchButton.click();
	}
	

}

package com.tutorialsninja.qa.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {
	
	WebDriver driver;
	
	//Objects
	@FindBy(id="input-firstname")
  	private WebElement firstNameField;
	
	@FindBy(id="input-lastname")
	private	WebElement lastNameField;
	
	@FindBy(id="input-email")
	private WebElement emailField;
	
	@FindBy(id="input-telephone")
	private	WebElement telephoneField;
	
	@FindBy(id="input-password")
	private	WebElement passwordField;
	
	@FindBy(id="input-password")
	private	WebElement passwordconfirmField;

	@FindBy(xpath="//input[@name='agree']")
	private	WebElement privacypolicyField;
	
	@FindBy(xpath="//input[@value='Continue']")
	private	WebElement continueButton;
	
	
	public RegisterPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	
	//Actions
	public void enterFirstName(String firstNameText) {
		firstNameField.sendKeys(firstNameText);
	}
	
	public void enterLastName(String lastNameText) {
		lastNameField.sendKeys(lastNameText);
	}
	
	public void enterEmail(String emailText) {
		emailField.sendKeys(emailText);
	}
	
	public void enterTelephone(String telephoneText) {
		telephoneField.sendKeys(telephoneText);
	}
   
	public void enterPassword(String passwordText) {
		passwordField.sendKeys(passwordText);
	}
	
	public void enterConfirmPassword(String confirmpasswordText) {
		passwordconfirmField.sendKeys(confirmpasswordText);
	}
	
	public void selectPrivacyPolicy() {
		privacypolicyField.click();
	}
	
	public void clickonContinueButton() {
		continueButton.click();
	}
	
}

package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {
	    
			public LoginPage(WebDriver driver) {
				super(driver);
			}
			
			@FindBy(name="username")
			public WebElement userName;
			
			@FindBy(name="password")
			public WebElement passWord;
			
			
			@FindBy(xpath="//h5[normalize-space()='Login']")
			public WebElement login_text;
			
			@FindBy(xpath="//button[@type='submit']")
			public WebElement login;
			
			
			public void login(String strusername,String strpassword) {
				userName.sendKeys(strusername);
				passWord.sendKeys(strpassword);
				login.click();
				
			}
	
			public String getLoginTitle() {
				return login_text.getText();	
			}		
}
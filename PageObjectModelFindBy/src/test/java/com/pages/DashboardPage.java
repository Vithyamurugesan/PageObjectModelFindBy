package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DashboardPage extends BasePage {
	
	
	public DashboardPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//h6[normalize-space()='Dashboard']")
	public WebElement dashboardPageTitle;

	//Get the user name of the home page
	public String getHomePageText() {
		return dashboardPageTitle.getText();
	}
}

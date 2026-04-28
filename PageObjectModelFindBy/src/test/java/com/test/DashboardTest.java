package com.test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.pages.DashboardPage;
import com.pages.LoginPage;


public class DashboardTest extends BaseTest{
  @Test
  public void  dashboardTest () {
	  objLogin=new LoginPage(driver);
	  objLogin.login("Admin","admin123");

	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h6[text()='Dashboard']")));

	objDashboardPage = new DashboardPage(driver);
	String dashboardPageTitle = objDashboardPage.getHomePageText();

	Assert.assertTrue(dashboardPageTitle.contains("Dashboard"));
	 
  }
}
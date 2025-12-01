package utils;

import java.io.IOException;

import org.openqa.selenium.WebDriver;

import pageObjects.PageObjectManager;

public class TestContextSetUp {
	
	public WebDriver driver ;
	public String landingPageProductName;
	public String offersPageProductName;	
	public PageObjectManager pageObjectManager;
	public GenericUtils genericUtils;
	public TestBase testBase;
	public TestContextSetUp() throws IOException {
		
		testBase = new TestBase();
		pageObjectManager = new PageObjectManager(testBase.WebDriverManager());
		
		genericUtils = new GenericUtils(testBase.WebDriverManager());
		
	}
	public WebDriver getDriver() {
		return driver;
	}
	public void setDriver(WebDriver driver) {
		this.driver = driver;
	}
	public String getLandingPageProductName() {
		return landingPageProductName;
	}
	public void setLandingPageProductName(String landingPageProductName) {
		this.landingPageProductName = landingPageProductName;
	}
	
	public String getOffersPageProductName() {
		return offersPageProductName;
	}
	public void setOffersPageProductName(String offersPageProductName) {
		this.offersPageProductName = offersPageProductName;
	}
	
	

}

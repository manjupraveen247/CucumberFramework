package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OffersPage {
	
	WebDriver driver;
	private By search = By.xpath("//input[@type='search']");
	private By productName = By.cssSelector("tr td:nth-child(1)");
			
	public OffersPage(WebDriver driver) {
		this.driver = driver;
	}
	
	public void search(String item) {
		driver.findElement(search).sendKeys(item);
	}
	
	public String getProductName() {
		return driver.findElement(productName).getText();
	}
	

}

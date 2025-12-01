package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LandingPage {
	
	WebDriver driver;
	By search = By.xpath("//input[@type='search']");
	By productName = By.xpath("//h4[@class='product-name']");
	By topDeals = By.xpath("//a[text()='Top Deals']");
	By incrementProduct = By.xpath("//a[@class='increment']");
	By addToCart = By.xpath("//button[text()='ADD TO CART']");
	
	public LandingPage(WebDriver driver) {
		this.driver = driver;
	}

	public void searchItem(String name) {
		driver.findElement(search).sendKeys(name);
	}
	
	public String  getProductName() {
		return driver.findElement(By.xpath("//h4[@class='product-name']")).getText();
	}

	public void selectTopDeals() {
		driver.findElement(topDeals).click();
	}
	
	public String getTitleLandingPage() {
		
		return driver.getTitle();
	}
	
	public void incrementItem(int quantity) {
		
		for ( int i = 0; i < quantity ; i++) {
		driver.findElement(incrementProduct).click();
		}
	}
	
	public void addItemToCart() {
		driver.findElement(addToCart).click();
	}
	
	
}

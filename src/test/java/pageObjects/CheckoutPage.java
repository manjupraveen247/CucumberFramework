package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {
	public WebDriver driver;
	
	
	
	public CheckoutPage(WebDriver driver) {		
		this.driver = driver;
	}
	

	By cartBag = By.xpath("//img[@alt='Cart']");
	By checkOutButton = By.xpath("//button[text()='PROCEED TO CHECKOUT']");
	By promoButton = By.xpath("//button[@class='promoBtn']");
	By placeOrderButton = By.xpath("//button[text()='Place Order']");
	

	public void checkoutItems() {
		driver.findElement(cartBag).click();
		driver.findElement(checkOutButton).click();
	}
	
	public boolean verifyPromoButton() {
		return driver.findElement(promoButton).isDisplayed();
	}
	
	public boolean verifyPlaceOrder() {
		
		return driver.findElement(placeOrderButton).isDisplayed();
	}
	
}

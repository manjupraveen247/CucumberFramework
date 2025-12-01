package stepDefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.CheckoutPage;
import utils.TestContextSetUp;

public class CheckoutPageStepDefinition {
	public WebDriver driver ;
	String landingPageProductName;
	String offerPageProductName;
	TestContextSetUp testContextSetUp;
	public CheckoutPage checkoutPage;
	
	
	
	public CheckoutPageStepDefinition(TestContextSetUp testContextSetUp) {
		this.testContextSetUp = testContextSetUp;
		this.checkoutPage = testContextSetUp.pageObjectManager.getCheckoutPage();
		
	}
	
	@Then("Validate user has ability to enter promo code and place the order")
	public void validate_user_has_ability_to_enter_promo_code_and_place_the_order() {
		
		Assert.assertTrue(checkoutPage.verifyPromoButton());
		Assert.assertTrue(checkoutPage.verifyPlaceOrder());
	}
	
	
	
	@Then("^User proceeds to checkout and validate the (.+) items in checkout page$")
	public void user_proceeds_to_checkout_and_validate_the_tom_items_in_checkout_page(String name) throws InterruptedException {
	   checkoutPage.checkoutItems();
	   Thread.sleep(2000);
	   //Assignmane to do
	   //Assertion to extract name from screen and compare with this namestring.
	}
	
	
	

	
	
}

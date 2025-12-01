package stepDefinitions;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pageObjects.LandingPage;
import utils.TestContextSetUp;

public class LandingPageStepDefinition {
	public WebDriver driver ;
	String landingPageProductName;
	String offerPageProductName;
	TestContextSetUp testContextSetUp;
	LandingPage landingPage;
	
	
	public LandingPageStepDefinition(TestContextSetUp testContextSetUp) {
		this.testContextSetUp = testContextSetUp;
		 this.landingPage = testContextSetUp.pageObjectManager.getLandingPage();	
		
	}
	@Given("User is on Green Kart landing page")
	public void user_is_on_green_kart_landing_page() {
		Assert.assertTrue(landingPage.getTitleLandingPage().contains("GreenKart)"));
	}
	@When("^User searched with short name (.+) and extracted actual name of product$")
	public void user_searched_with_short_name_and_extracted_actual_name_of_product(String item) {
		
			
		landingPage.searchItem(item);
		
		testContextSetUp.landingPageProductName = landingPage.getProductName().split("-")[0].trim();
	    System.out.println("Product on landing page :::::"+testContextSetUp.landingPageProductName);
	   
	}
	
	@When("Added {string} items of the selected product to the cart")
	public void added_items_of_the_selected_product_to_the_cart(String quantity) {
	   landingPage.incrementItem(Integer.parseInt(quantity));
	   landingPage.addItemToCart();
	}
	

	
	
}

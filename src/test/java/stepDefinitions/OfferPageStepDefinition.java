package stepDefinitions;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import io.cucumber.java.en.Then;
import pageObjects.LandingPage;
import pageObjects.OffersPage;
import pageObjects.PageObjectManager;
import utils.TestContextSetUp;

public class OfferPageStepDefinition {
	public WebDriver driver;
	String landingPageProductName;
	String offerPageProductName;
	TestContextSetUp testContextSetUp;

	public OfferPageStepDefinition(TestContextSetUp testContextSetUp) {
		this.testContextSetUp = testContextSetUp;

	}

	@Then("^User goes and search for same short name (.+) in offers page$")
	public void user_goes_and_search_for_same_short_name_in_offers_page(String item) throws InterruptedException {
		

		testContextSetUp.pageObjectManager.getLandingPage().selectTopDeals();

		testContextSetUp.genericUtils.switchWindowToChild(testContextSetUp, item);
	}

	@Then("Validate product name in offers page matches with landing page")
	public void validate_product_name_in_offers_page_matches_with_landing_page() {
		Assert.assertEquals(testContextSetUp.landingPageProductName, offerPageProductName);
	}
}

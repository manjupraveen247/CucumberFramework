package utils;

import java.util.Set;

import org.openqa.selenium.WebDriver;

public class GenericUtils {
	
	public WebDriver driver;
	
	
	public GenericUtils(WebDriver driver) {
		
		this.driver = driver;
	}


	public void switchWindowToChild( TestContextSetUp testContextSetUp, String item) throws InterruptedException {
		
		String parentId = driver.getWindowHandle();
		Set<String> childIds = driver.getWindowHandles();
		childIds.remove(parentId);
		for (String childId : childIds) {
			driver.switchTo().window(childId);

			testContextSetUp.pageObjectManager.getOffersPage().search(item);

			Thread.sleep(2000);
			
			String offerPageProductName = testContextSetUp.pageObjectManager.getOffersPage().getProductName();
			testContextSetUp.setOffersPageProductName(offerPageProductName);
			Thread.sleep(5000);
			testContextSetUp.driver.close();
		}
		driver.switchTo().window(parentId);
	}

}

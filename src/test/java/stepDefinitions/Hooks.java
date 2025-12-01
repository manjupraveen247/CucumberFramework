package stepDefinitions;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.reporter.FileUtil;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import utils.TestContextSetUp;

public class Hooks {
	
	TestContextSetUp testContextSetUp;
	public Hooks(TestContextSetUp testContextSetUp) {
		this.testContextSetUp = testContextSetUp;
	}

	@After
	public void AfterScenario() throws IOException {
		testContextSetUp.testBase.WebDriverManager().quit();
		//driver.quit();
	}
	
	@AfterStep
	public void addScreenshot(Scenario scenario) throws IOException {
		WebDriver driver = testContextSetUp.testBase.WebDriverManager();
		if ( scenario.isFailed()) {
		System.out.println("I am here *****");
		byte[] fileContent = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
		
		scenario.attach(fileContent, "image/png", "Failed Step Screenshot");
		
		}
	}

}

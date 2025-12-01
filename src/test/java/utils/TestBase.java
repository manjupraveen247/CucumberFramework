package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class TestBase {

	public WebDriver driver;
	
	public WebDriver WebDriverManager() throws IOException {
		FileInputStream fis = new FileInputStream("./src/test/resources/global.properites");
		Properties props = new Properties();
		props.load(fis);
		String url = props.getProperty("URL");
		String browser_properties = props.getProperty("BROWSER");
		String browser_maven = System.getProperty("browser");
		String browser = (browser_maven != null) ? browser_maven : browser_properties;
		if ( driver ==null) {
			if ( browser.equals("Chrome")) {
		driver = new ChromeDriver();
		} else {
			driver = new FirefoxDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(url);
		
		}
		return driver;
	}
	
}

package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import core.DriverFactory;
import utilities.ConfigReader;

public class BaseTest {

	protected WebDriver driver;

	public BaseTest() {

	}

	@BeforeMethod
	public void setUp() {
		String browserString = ConfigReader.getBrowser();
		boolean headless = ConfigReader.isHeadless();
		DriverFactory.initDriver(browserString, headless);
		driver = DriverFactory.getDriver();
		driver.get(ConfigReader.getBaseUrl());
		driver.manage().window().maximize();

	}

	@AfterMethod
	public void tearDown() {
		DriverFactory.quitDriver();
	}
}

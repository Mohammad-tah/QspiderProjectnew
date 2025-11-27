package basetestclass;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import Browsermanager.BrowserFactory;
import pageobjects.LoginPage;

public class BaseTest {
	private WebDriver driver;
	protected LoginPage lp;
	@BeforeClass
	public void configApplication() {
		BrowserFactory factory = new BrowserFactory();
		driver = factory.initBrowser("chrome", "https://demoapps.qspiders.com/ui/login?scenario=1");
		lp = new LoginPage(driver);
	}
	@AfterClass
	public void terminateApplication() {
		driver.quit();
	}
}

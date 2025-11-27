package Browsermanager;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;

public class BrowserFactory {
	private WebDriver driver;
	
	public WebDriver initBrowser(String browserName, String enterTestUrl) {
		if(browserName.equals("chrome"))
		{
			driver = new ChromeDriver();
		}
		else if (browserName.equals("firefox"))
		{
			driver = new FirefoxDriver();
		}
		else if (browserName.equals("edge"))
		{
			driver = new EdgeDriver();
		}
		else if (browserName.equals("ie"))
		{
			driver = new InternetExplorerDriver();
		}
		else {
			System.out.println("===Invalid BrowserName===");
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		if (enterTestUrl != null && !enterTestUrl.isEmpty()) {
			driver.get(enterTestUrl);
			System.out.println("Navigating to URL: " + enterTestUrl);
		}
		else {
			System.out.println("===Invalid URL ===");
		}
		System.out.println(enterTestUrl);
		return driver;
	}

}

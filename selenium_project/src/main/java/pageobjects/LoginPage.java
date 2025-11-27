package pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
	//Declaration-locators
	private final By usn =By.id("email");
	private final By psw =By.id("password");
	private final By login =By.xpath("//button[.='Login']");
	private final By dontHaveAcc =By.xpath("//p[contains(text(), \"Don't have an account ?\")]");
	private final By registerNow =By.xpath("(//a[@href='/ui'])[1]");
	
	
	//Intitialization
	public LoginPage(WebDriver driver) {
		super(driver);
	}
	
	//utilization
	public void doLogin(String userName, String password)
	{
		driver.findElement(usn).sendKeys(userName);
		driver.findElement(psw).sendKeys(password);
		driver.findElement(login).click();
	}
	public boolean checkdontHaveAcc() {
		return driver.findElement(dontHaveAcc).isDisplayed();
	}
	
	public boolean checkregisterNow() {
		return driver.findElement(registerNow).isDisplayed();
	}
}

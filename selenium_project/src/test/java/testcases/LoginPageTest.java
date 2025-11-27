package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import basetestclass.BaseTest;

public class LoginPageTest extends BaseTest {
	@Test
	public void accessLogin()
	{
		lp.doLogin("admin@gmail.com", "admin@123");
	}
	
	@Test
	public void verifyRegisterNow() {
		Assert.assertTrue(lp.checkregisterNow());
	}
	
	@Test
	public void verifyDontHaveAccount() {
		Assert.assertTrue(lp.checkdontHaveAcc());
	}
}

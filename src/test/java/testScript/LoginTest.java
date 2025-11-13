package testScript;

import org.testng.annotations.Test;
import org.testng.Assert;

import base.BaseClass;
import pageObjectRepo.HomePage;

public class LoginTest extends BaseClass {

	@Test(description = "Verify user is logged in")
	public void testLogin() {
		logInfo("Verifying home page is displayed after login.");
		HomePage homePage = new HomePage(driver);
		Assert.assertTrue(homePage.isHomeDisplayed(), "Home page is not displayed after login.");
	}
}

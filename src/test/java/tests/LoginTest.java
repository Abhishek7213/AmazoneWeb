package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;

public class LoginTest extends BaseTest{
	
	@Test
	public void checkLogo()
	{
		HomePage lp=new HomePage(driver);
		Assert.assertTrue(lp.isLogoDisplayed());
	}

}

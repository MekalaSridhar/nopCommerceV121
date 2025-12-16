package testCases;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import testBase.BaseClass;

public class TC_003_LoginDDT extends BaseClass{
	
	WebDriver driver;
	@Test
	public void verifyLogin()
	{
		HomePage hp=new HomePage(driver);
		hp.clickLogin();
		
		
	}

}

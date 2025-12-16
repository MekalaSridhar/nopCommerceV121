package testCases;

import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.RegistrationPage;
import testBase.BaseClass;

public class TC1_New_user_Registration extends BaseClass {
	
	
	@Test
	public void Registraion() throws InterruptedException
	{
		
		HomePage hp=new HomePage(driver);
		hp.click_register_btn();
		Thread.sleep(20);
		RegistrationPage rp= new RegistrationPage(driver);
		
		rp.setFirstName(randomString());
		
		rp.setLastName(randomString());
		
		rp.setEmail(email_format());
		
		rp.setCompanyName("Fisherman");
		
		String psw=password();
		rp.setPassword(psw);
		
		rp.setconformPassword(psw);
		
		rp.clickRegister();
	
		
	}

}

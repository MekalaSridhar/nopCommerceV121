package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegistrationPage extends BasePage {
	
	public RegistrationPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//input[@id='gender-male']")
	WebElement chb;
	
	@FindBy(xpath="//input[@name='FirstName']")
	WebElement txt_firstname;
	
	@FindBy(xpath="//input[@name='LastName']")
	WebElement txt_lastname;
	
	@FindBy(xpath="//input[@name='Email']")
	WebElement txt_email;
	
	@FindBy(xpath="//input[@name='Company']")
	WebElement txt_companyname;
	
	@FindBy(xpath="//input[@name='Password']")
	WebElement txt_password;
	
	@FindBy(xpath="//input[@name='ConfirmPassword']")
	WebElement xtx_cnfpassword;
	
	@FindBy(xpath="//button[@name='register-button']")
	WebElement btn_register;
	
	@FindBy(xpath="//div[text()='Your registration completed']")
	WebElement cnfMessage;
	
	public String getMessage()
	{
		try 
		{
		 return cnfMessage.getText();
		}
		catch(Exception e)
		{
			return (e.getMessage());
		}
	}
	
	public void clickCheckBox()
	{
		chb.click();
	}
	
	public void setFirstName(String firstname)
	{
		txt_firstname.sendKeys(firstname);
	}
	
	public void setLastName(String lastname)
	{
		txt_lastname.sendKeys(lastname);
	}
	
	public void setEmail(String email)
	{
		txt_email.sendKeys(email);
	}
	
	public void setCompanyName(String cmpname)
	{
		txt_companyname.sendKeys(cmpname);
	}
	
	public void setPassword(String password)
	{
		txt_password.sendKeys(password);
	}
	
	public void setconformPassword(String password)
	{
		xtx_cnfpassword.sendKeys(password);
	}
	
	public void clickRegister()
	{
		btn_register.click();
	}
}

package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {
	
	
	public HomePage(WebDriver driver)
	{
		super(driver);	
	}
	
	
	@FindBy(xpath="//a[@href='/register?returnUrl=%2F']")
	WebElement btn_register;

	public void click_register_btn()
	{
		btn_register.click();
	}
	
	@FindBy(xpath="//a[@href='/login?returnUrl=%2F']")
	WebElement link_login;
	
	public void clickLogin()
	{
		link_login.click();
	}

}

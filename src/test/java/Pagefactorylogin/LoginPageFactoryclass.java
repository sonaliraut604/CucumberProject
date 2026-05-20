package Pagefactorylogin;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPageFactoryclass {
	WebDriver driver;

	public LoginPageFactoryclass(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name="username")
	WebElement txt_user;
	
	@FindBy(name="password")
	WebElement txt_pass;
	
	@FindBy(xpath="//*[text()=' Login ']")
	WebElement btnclick;
	
	
	
	public void pagfacuser(String txtuser)
	{
		txt_user.sendKeys(txtuser);
	}
	
	public void pagpass(String txtpassword)
	{
		txt_pass.sendKeys(txtpassword);
	}
	
	public void buttonclick()
	{
		btnclick.click();
	}
	
	
}




















package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage_POM {

	WebDriver driver;
	
	By useername_login=By.name("username");
	
	By password_login=By.name("password");
	
	By click=By.xpath("//*[text()=' Login ']");
	
	
	public LoginPage_POM(WebDriver driver)
	{
		this.driver=driver;
	}
	
	
	public void enterusername(String usernamelogin)
	{
		driver.findElement(useername_login).sendKeys(usernamelogin);
	}
	
	public void enterpassword(String passwordlogin)
	{
		driver.findElement(password_login).sendKeys(passwordlogin);
	}
	
	public void clicklogin()
	{
		driver.findElement(click).click();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}

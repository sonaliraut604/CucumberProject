package StepsDefinationsFile;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginDemoSteps {
	
	WebDriver driver=null;
	
	@Before(order=1)
	public void browsersetup()
	{
		 driver=new ChromeDriver();
		 driver.manage().timeouts().pageLoadTimeout(20,TimeUnit.SECONDS);
		 driver.manage().window().maximize();	 
		
	}
	
	@Before(order=0)
	public void setup2()
	{
		System.out.println("i am in");
	}
	
	@After
	public void teardown()
	{
		driver.close();
	}
	
	@After
	public void teardown2()
	{
		driver.close();
	}
	
	@Given("browser is open")
	public void browser_is_open() {
		
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//		driver.manage().timeouts().pageLoadTimeout(40,TimeUnit.SECONDS);
		
		driver.manage().window().maximize();

	}

	@And("user is on login page")
	public void user_is_on_login_page() throws InterruptedException {
		
		 driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		 
		 Thread.sleep(2000);

	}

	@When("user enters (.*) and (.*)")
	public void user_enters_username_and_password(String usernames,String passwords) throws InterruptedException {

		driver.findElement(By.name("username")).sendKeys(usernames);
		 driver.findElement(By.name("password")).sendKeys(passwords);
		 
		 Thread.sleep(2000);
	}

	@When("user clicks on login button")
	public void user_clicks_on_login_button() {
       
		driver.findElement(By.xpath("//*[text()=' Login ']")).click();
	}

	@Then("user is navigated to the home page")
	public void user_is_navigated_to_the_home_page() {
		
		boolean booleant=driver.getPageSource().contains("//h6[normalize-space()='Dashboard']");
		System.out.println(booleant);

	}





}

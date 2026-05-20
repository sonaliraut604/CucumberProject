package StepsDefinationsFile;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import Pagefactorylogin.LoginPageFactoryclass;
import Pages.LoginPage_POM;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginDemoSteps_Pagefactory {
	WebDriver driver=null;
	LoginPageFactoryclass pf;
	
	
	
	@Given("browser is open")
	public void browser_is_open() {
		System.out.println("i am inside the pom class");
		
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
		
		 pf=new LoginPageFactoryclass(driver);
		pf.pagfacuser(passwords);
		pf.pagfacuser(passwords);
	 
		 Thread.sleep(2000);
	}

	@When("user clicks on login button")
	public void user_clicks_on_login_button() {
		
	pf.buttonclick();
       
	}

	@Then("user is navigated to the home page")
	public void user_is_navigated_to_the_home_page() {
		
		boolean booleant=driver.getPageSource().contains("//h6[normalize-space()='Dashboard']");
		System.out.println(booleant);

	}





}

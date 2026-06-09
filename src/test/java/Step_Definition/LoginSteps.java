package Step_Definition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class LoginSteps {
	WebDriver driver;
	@Given("User launches zero web application")
	public void user_launches_zero_web_application() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("Application launched");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("http://zero.webappsecurity.com/login.html");
	    
	}

	@And("user enters  username")
	public void user_enters_username() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("Username entered");
		driver.findElement(By.id("user_login")).sendKeys("username");
	    
	}

	@And("user enters password")
	public void user_enters_password() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("password Entered");
		driver.findElement(By.id("user_password")).sendKeys("password");
	    
	}

	@And("user clicks on sign in button")
	public void user_clicks_on_sign_in_button() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("Sign in Clicked");
		driver.findElement(By.name("submit")).click();
	    
	}

	@Then("user should be logged in successfully")
	public void user_should_be_logged_in_successfully() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("Login Successful");
	    
	}
}

package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Pages {
	WebDriver driver;
By user = (By.id("user_login"));
By pass = (By.id("user_password"));
By submitbtn = By.name("submit");


	public Pages (WebDriver driver) {
		this.driver = driver;
	}
	

}


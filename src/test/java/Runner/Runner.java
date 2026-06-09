package Runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
	@CucumberOptions(
	features = "src/test/resources/Login.feature",
	glue= {"Step_Definition"},
	plugin = {
			"pretty",
			"html:target/cucumber-reports.html",
			"json:target/cucumber.json"
	},
	monochrome = true,
	publish = true
	)
	
	public class Runner{
	
}

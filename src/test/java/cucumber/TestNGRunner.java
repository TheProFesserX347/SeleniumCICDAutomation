package cucumber;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/test/java/cucumber", glue = "cucumberStepDefinition", monochrome = true, plugin = {
		"pretty", "html:target/cucumber-reports/cucumber.html",
		"json:target/cucumber-reports/cucumber.json" }, tags = "@Negative_Run")
public class TestNGRunner extends AbstractTestNGCucumberTests {
	
	//Cucumber Run via CICD Automation

}
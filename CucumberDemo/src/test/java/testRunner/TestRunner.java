package testRunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		
		//features = {".//feature/"},
		//features = {"@target/rerun.txt"}, // to re-run failed test cases
		features = {".//feature/loginWithExcel.feature"},
		glue = "stepDefinition",
		plugin = {"pretty", "html:reports/myreport.html", "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:","rerun:target/rerun.txt"}, // Both cucumber-junit and cucumber-extent
		publish = true,// To publish the cucumber report,
		tags = "@smoke"
		

		)

public class TestRunner {
	
	
	



}

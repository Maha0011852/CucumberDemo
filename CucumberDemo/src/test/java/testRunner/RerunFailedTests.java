package testRunner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions( features = "@target/rerun.txt",
glue = "stepDefinition",
plugin = {"pretty", "html:target/rerun-report.html"} )

public class RerunFailedTests {

}

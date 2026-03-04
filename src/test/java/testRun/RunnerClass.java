package testRun;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
	features = {"./Feature/ecomm.feature"},
	glue = {"stepDefinitions"},
	dryRun=false,
	monochrome=true,
	//tags="@smoke",
	plugin= {"pretty","html:target/Reports/sample-report.html"}
	
)

public class RunnerClass {

}

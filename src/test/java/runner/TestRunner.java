package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
	features="src/test/resources/features",
	glue="stepdefinition",
	plugin={"pretty","html:target/orange.html"},
	tags="@Smoke"
	)
public class TestRunner extends AbstractTestNGCucumberTests{

}

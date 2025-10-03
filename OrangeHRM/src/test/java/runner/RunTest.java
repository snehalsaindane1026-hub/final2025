package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions
(
		
		features="src/test/resources/Business_Logic",
		glue="mapping", 
		tags="@SmokeTest",
		plugin={"progress" ,"html:target/cucumber-reports.html","json:target/cucumber.json" ,"io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"},monochrome=true
)

public class RunTest extends AbstractTestNGCucumberTests
{

	
	
	
	
}

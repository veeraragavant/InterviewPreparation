package Runner;



import org.junit.runner.RunWith;




@RunWith(io.cucumber.junit.Cucumber.class)
@io.cucumber.junit.CucumberOptions(features = "src/test/java/Feature", glue = "StepDefinition", dryRun = false, tags = "@TC-01")



public class testrunner{

	
	
}

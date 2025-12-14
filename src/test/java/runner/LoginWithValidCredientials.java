package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/test/java/features/AddToBagMultipleProducts.feature",
					glue = {"pages","com.swaglabs.hooks"},
					dryRun = false,
					plugin = {
							 "pretty",
							 "html:cucumber-report/result.html",
							 "rerun:cucumber-report/failed-scenari.txt"
					 },
					 publish = true //html report generated and saved in cucumber.io domain
					// tags= "@e2e or @smoke"
					 )

public class LoginWithValidCredientials extends AbstractTestNGCucumberTests{
	

}

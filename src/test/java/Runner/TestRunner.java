package Runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/resources/Features",
        glue = {"stepDefinitions"},  // Make sure Hooks class is in the same package
        dryRun = false,tags = "@DB",
        monochrome = true,stepNotifications = true,
        plugin = {
                "pretty", // Print Gherkin steps in console
                "html:target/cucumber-reports/cucumber.html", // Cucumber HTML Report
                "json:target/cucumber-reports/cucumber.json", // Cucumber JSON Report
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        }
)
public class TestRunner {
}

package testRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions
(
        features = "src/test/java/feature",
        dryRun = false,
        glue = {"stepDefinitions","hooks","pages"},
        snippets = CucumberOptions.SnippetType.CAMELCASE,
        monochrome = true,
        plugin = {
                "pretty",
                "html:target/cucumber-reports/cucumber.html",
                "json:target/cucumber-reports/cucumber.json",
                "junit:target/cucumber-reports/cucumber.xml",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        }
)

public class Runner extends AbstractTestNGCucumberTests
{

}

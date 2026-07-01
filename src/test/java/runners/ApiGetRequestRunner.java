package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import listeners.TestListener;

@Listeners(TestListener.class)
@CucumberOptions(
    features = "src/test/resources/feature/API.feature",
    glue = {"steps", "Hooks"},
    tags = "@get or @api or @Smoke",
    plugin = {
        "pretty",
        "html:target/cucumber-reports.html",
        "json:target/cucumber-reports.json",
        "junit:target/cucumber-reports.xml"
    },
    monochrome = false,
    publish = false,
    dryRun = false
)
public class ApiGetRequestRunner extends AbstractTestNGCucumberTests {

    @DataProvider(parallel = true)
    @Override
    public Object[][] scenarios() {
        return super.scenarios();
    }
}

